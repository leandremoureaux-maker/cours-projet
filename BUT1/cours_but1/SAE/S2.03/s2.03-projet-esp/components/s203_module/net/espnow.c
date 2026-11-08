/**
 * @file espnow.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief ESPNOW interface for ESP32 MAC ad-hoc - source
 * @version 0.1
 * @date 2024-06-17
 * 
 * @copyright Copyright (c) 2024 INZU, IRISA, Université Bretagne Sud, France.
 * 
 */

// Module includes
#include "net/espnow.h"
#include "net/mac.h"
#include "nvs_flash.h"
#include "utils/err.h"

// External includes
#include "esp_wifi.h"
#include "esp_now.h"

// C includes
#include <string.h>
#include <sys/unistd.h>

#include "log/log.h"
#define LOG_LEVEL                       LOG_LEVEL_INFO
#define LOG_NAME                        "ESP-NOW"
#define LOG_NAME_COMPACT                "ESP-N"
#define CONFIG_ESPNOW_CHANNEL 1

/*----------------------------------------------------------------------------
    Macro Definition
 ----------------------------------------------------------------------------*/

#ifdef CONFIG_ESPNOW_QUEUE_SIZE
#define ESPNOW_QUEUE_SIZE                       CONFIG_ESPNOW_QUEUE_SIZE
#else
#define ESPNOW_QUEUE_SIZE                       6
#endif

#ifdef CONFIG_ESPNOW_MAX_DELAY
#define ESPNOW_MAX_DELAY                        CONFIG_ESPNOW_MAX_DELAY
#else
#define ESPNOW_MAX_DELAY                        512
#endif

/*----------------------------------------------------------------------------
    Variables Definition
 ----------------------------------------------------------------------------*/

/**
 * @brief Initiaised flag
 *
 * true: ESP-NOW has been initialised
 * false: ESP-NOW hasn't been initialised
 */
static bool s_initialised = false;

/**
 * @brief Sent packet callback function
 */
static void (* s_espnow_send_cb)(const linkaddr_t*, const link_status_t) = NULL;

/**
 * @brief Received packet callback function
 */
static void (* s_espnow_recv_cb)(const link_recv_info_t*, const uint8_t*,  const size_t) = NULL;

/**
 * @brief The espnow event queue
 */
static QueueHandle_t s_espnow_queue = NULL;

/*----------------------------------------------------------------------------
    Structure Declaration
 ----------------------------------------------------------------------------*/

/**
 * @brief ESP-NOW event ID
 *
 * ID values for esp-now events. Enum is used to determine which
 * event has been raised by the network layer.
 */
typedef enum espnow_event_id {
    ESPNOW_SEND_CB,
    ESPNOW_RECV_CB,
} espnow_event_id_t;

/**
 * @brief ESP-NOW send information
 * 
 * Structure containing the information relative to data transmission which is 
 * passed to the main task queue, to be raised to the main application through
 * the netstack send callback, if specified.
 * This structure contains :
 *  - the destination MAC address
 *  - the status of the transmission
 */
typedef struct espnow_event_send_info {
    linkaddr_t dst;
    link_status_t status;
} espnow_event_send_info_t;

/**
 * @brief ESP-NOW recv information
 *
 * Structure containing the information relative to data received which is passed
 * to the main task queue, to be raised to the main application through the
 * netstack recv callback, if specified.
 * This structure contains :
 *  - the size of the data received
 *  - a pointer to the data itself
 *  - a pointer to link related information from the ESP-NOW driver and PHY layer
 */
typedef struct espnow_event_recv_info {
    uint8_t len;
    uint8_t* data;
    link_recv_info_t* info;
}   espnow_event_recv_info_t;

/**
 * @brief ESP-NOW event information
 * 
 * Union containing event information, either refering to a data transmission,
 * or to data received. This structure is raised to the main event task, from
 * the ESP-NOW driver callbacks, this allowing parsing outside the main driver
 * thread context.
 */
typedef union espnow_event_info {
    espnow_event_send_info_t send;
    espnow_event_recv_info_t recv;
} espnow_event_info_t;

/**
 * @brief ESP-NOW event data
 * 
 * Structure refering an event raised from sending or receiving information over
 * the ESP-NOW driver, through the low level callbacks. 
 */
typedef struct espnow_event {
    espnow_event_id_t id;
    espnow_event_info_t info;
} espnow_event_t;

/**
 * @brief ESP-NOW transmission information
 * 
 * Structure containing the information passed by the application to be sent
 * using the ESP-NOW driver and PHY layer.
 */
typedef struct espnow_send_param {
    linkaddr_t* dst;
    uint8_t len;
    uint8_t* data;
} espnow_send_param_t;

// TODO: see if necessary
typedef struct espnow_data {

} espnow_data_t;

/*----------------------------------------------------------------------------
    Class functions Definition
 ----------------------------------------------------------------------------*/

/**
 * @brief ESP-NOW send callback
 * 
 * @param tx_info pointer to transmission information structure
 * @param status status of the sent packet
 *
 * Controller function for the send callback. The provided information is
 * converted then passed to the main event task to analyse and raise to the
 * application, if needed.
 */
static void espnow_send_callback(const esp_now_send_info_t* tx_info, esp_now_send_status_t status)
{
    espnow_event_t* evt = (espnow_event_t*) malloc(sizeof(espnow_event_t));
    if(evt == NULL)
    {
        return;
    }
    if (tx_info == NULL)
    {
        free(evt);
        return;
    }

    evt->id = ESPNOW_SEND_CB;

    espnow_event_send_info_t* send = &evt->info.send;
    new_linkaddr_copy(&send->dst, tx_info->des_addr);
    send->status = (tx_info->tx_status == WIFI_SEND_SUCCESS ? SEND_SUCCESS : SEND_FAIL);

    if(xQueueSend(s_espnow_queue, evt, ESPNOW_MAX_DELAY) != pdTRUE)
    {
        LOG_WARN("Send event queue fail\n");
        free(evt);
    }
}

/**
 * @brief ESP-NOW receiving callback
 * 
 * @param recv_info pointer to ESP-NOW received packet information
 * @param data pointer to packet payload
 * @param data_len length of the payload
 *W
 * Controller function for the receive callback. The provided information is
 * converted then passed to the main event task to analyse and raise to the
 * application, if needed.
 * It is recommended to set an application callback to received messages,
 * otherwise no messages will be analysed.
 */
static void espnow_recv_callback(const esp_now_recv_info_t* recv_info, const uint8_t* data, int len)
{
    espnow_event_t* evt = (espnow_event_t*) malloc(sizeof(espnow_event_t));
    if(evt == NULL)
    {
        LOG_ERR("Cannot create espnow event structure\n")
        return;
    }
    if (recv_info == NULL ||
        recv_info->src_addr == NULL ||
        recv_info->des_addr == NULL ||
        data == NULL ||
        len <= 0)
    {
        LOG_WARN("Empty packet received\n")
        free(evt);
        return;
    }

    evt->id = ESPNOW_RECV_CB;
    
    espnow_event_recv_info_t* recv = &evt->info.recv;
    recv->data = (uint8_t*) malloc(len * sizeof(uint8_t));
    if(recv->data == NULL)
    {
        LOG_ERR("Cannot create data structure for thread queue\n")
        free(evt);
        return;
    }
    memcpy(recv->data, data, len);
    recv->len = len;
    recv->info = (link_recv_info_t*) malloc(sizeof(link_recv_info_t));
    if(recv->info == NULL)
    {
        LOG_ERR("Cannot create info structure for thread queue\n")
        free(recv->data);
        free(evt);
        return;
    }
    new_linkaddr_copy(&recv->info->src, recv_info->src_addr);
    new_linkaddr_copy(&recv->info->dest, recv_info->des_addr);
    recv->info->stats = (net_pkt_rx_ctrl_t*) malloc(sizeof(net_pkt_rx_ctrl_t));
    if(recv->info->stats == NULL)
    {
        LOG_WARN("Cannot populate received packet network statistics");
    }
    else
    {
        recv->info->stats->rssi = recv_info->rx_ctrl->rssi;
        recv->info->stats->rate = recv_info->rx_ctrl->rate;
        recv->info->stats->sig_mode = recv_info->rx_ctrl->sig_mode;
        recv->info->stats->mcs = recv_info->rx_ctrl->mcs;
        recv->info->stats->cwb = recv_info->rx_ctrl->cwb;
        recv->info->stats->smoothing = recv_info->rx_ctrl->smoothing;
        recv->info->stats->not_sounding = recv_info->rx_ctrl->not_sounding;
        recv->info->stats->aggregation = recv_info->rx_ctrl->aggregation;
        recv->info->stats->stbc = recv_info->rx_ctrl->stbc;
        recv->info->stats->fec_coding = recv_info->rx_ctrl->fec_coding;
        recv->info->stats->sgi = recv_info->rx_ctrl->sgi;
        recv->info->stats->noise_floor = recv_info->rx_ctrl->noise_floor;
        recv->info->stats->ampdu_cnt = recv_info->rx_ctrl->ampdu_cnt;
        recv->info->stats->channel = recv_info->rx_ctrl->channel;
        recv->info->stats->secondary_channel = recv_info->rx_ctrl->secondary_channel;
        recv->info->stats->timestamp = recv_info->rx_ctrl->timestamp;
        recv->info->stats->ant = recv_info->rx_ctrl->ant;
        recv->info->stats->sig_len = recv_info->rx_ctrl->sig_len;
        recv->info->stats->rx_state = recv_info->rx_ctrl->rx_state;
    }

    if(xQueueSend(s_espnow_queue, evt, ESPNOW_MAX_DELAY) != pdTRUE)
    {
        LOG_WARN("Recv event queue fail");
        if(recv->info->stats != NULL)
            free(recv->info->stats);
        free(recv->info);
        free(recv->data);
        free(evt);
    }
}

/**
 * @brief Create a peer
 * 
 * @param addr link address of a neighbour to add
 * @return esp_now_peer_info_t* pointer to peer info, cann be null if error occured
 *
 * Create a new peer to be added as neighbour to whome data can be transmitted.
 */
static esp_now_peer_info_t* create_peer(const linkaddr_t* addr)
{
    esp_now_peer_info_t* peer;
    if((peer = (esp_now_peer_info_t*) malloc(sizeof(esp_now_peer_info_t))) == NULL)
        return NULL;
    memset(peer, 0, sizeof(esp_now_peer_info_t));
    memcpy(peer->peer_addr, addr->u8, LINKADDR_SIZE);
    peer->channel = CONFIG_ESPNOW_CHANNEL;
    peer->ifidx = ESPNOW_WIFI_IF;
    peer->encrypt = false;
    return peer;
}

/**
 * @brief The main task
 * 
 * @param pvParameter pointer to parameters needed by the task
 *
 * The main task function, responsable for reacting to send and receiv events.
 * These events are triggered by the ESP-NOW callbacks, allowing the data to
 * analysed and prepared to be raised to the main function callbacks, provided
 * by this netstack.
 */
static void espnow_task(void* pvParameter)
{
    espnow_event_t evt;

    vTaskDelay(5000/portTICK_PERIOD_MS);
    LOG_INFO("Main task running\n");

    while (xQueueReceive(s_espnow_queue, &evt, portMAX_DELAY) == pdTRUE)
    {
        switch(evt.id)
        {

            case ESPNOW_SEND_CB:
                espnow_event_send_info_t* send_info = &evt.info.send;
                
                LOG_DBG("Message sent to MAC\n");
                
                if(s_espnow_send_cb != NULL)
                    s_espnow_send_cb(&send_info->dst, send_info->status);
                break;

            case ESPNOW_RECV_CB:
                espnow_event_recv_info_t* recv_info = &evt.info.recv;

                LOG_DBG("Message received from MAC\n");

                if(s_espnow_recv_cb != NULL)
                    s_espnow_recv_cb(recv_info->info, recv_info->data, recv_info->len);
                free(recv_info->data);
                if(recv_info->info->stats != NULL)
                    free(recv_info->info->stats);
                free(recv_info->info);
                break;

            default:
                LOG_ERR("Unknown event type '%d' received\n", evt.id);
                break;
        }
        vTaskDelay(10 / portTICK_PERIOD_MS);
    }
}

/*----------------------------------------------------------------------------
    Driver Functions Definition
 ----------------------------------------------------------------------------*/

/**
 * @brief Initialise the ESP-NOW module
 * 
 * @return
 *          - SUCCESS: succeeded
 *          - FAILURE: ESP-NOW or network interface cannot be initialised
 *          - RUNNING: ESP-NOW is already initialised
 *
 * Initialise the device network interface as well as the ESP-NOW module. Also
 * initialises the broadcast address, the default address for all communications.
 */
status_t espnow_init(void)
{
    if(s_initialised)
        return RUNNING;

    esp_err_t ret = ESP_OK;

    // Initialize NVS
    LOG_INFO("Initialising network flash\n");
    ret = nvs_flash_init();
    if (ret == ESP_ERR_NVS_NO_FREE_PAGES || ret == ESP_ERR_NVS_NEW_VERSION_FOUND) {
        ESP_ERROR_CHECK( nvs_flash_erase() );
        ret = nvs_flash_init();
    }
    GOTO_ON_ESP_ERROR(ret, end, "NVS Flash init failure\n");

    LOG_INFO("Initialising network interface\n");
    // Wifi
    GOTO_ON_ESP_ERROR(esp_netif_init(), end, "Network interface init failure\n");
    GOTO_ON_ESP_ERROR(esp_event_loop_create_default(), end, "Could not create esp event loop\n");
    wifi_init_config_t cfg = WIFI_INIT_CONFIG_DEFAULT();
    GOTO_ON_ESP_ERROR(esp_wifi_init(&cfg), end, "WiFi interface init failure\n");
    GOTO_ON_ESP_ERROR(esp_wifi_set_storage(WIFI_STORAGE_RAM), end, "WiFi storage init failure\n");
    GOTO_ON_ESP_ERROR(esp_wifi_set_mode(ESPNOW_WIFI_MODE), end, "WiFi mode failure\n");
    GOTO_ON_ESP_ERROR(esp_wifi_start(), end, "WiFi startup failure\n");
    GOTO_ON_ESP_ERROR(esp_wifi_set_channel(CONFIG_ESPNOW_CHANNEL, WIFI_SECOND_CHAN_NONE), end, "WiFi channel failure\n");
#if CONFIG_ESPNOW_ENABLE_LONG_RANGE
    GOTO_ON_ESP_ERROR(esp_wifi_set_protocol(ESPNOW_WIFI_IF, WIFI_PROTOCOL_11B|WIFI_PROTOCOL_11G|WIFI_PROTOCOL_11N|WIFI_PROTOCOL_LR), end, "WiFi protocol initialisation failure\n");
#endif

    s_espnow_queue = xQueueCreate(ESPNOW_QUEUE_SIZE, sizeof(espnow_event_t));
    if (s_espnow_queue == NULL)
    {
        LOG_ERR("Create queue fail\n");
        goto end;
    }

    uint32_t espnow_version;
    esp_now_get_version(&espnow_version);
    LOG_INFO("Initialising ESP-NOW v%"PRIu32"\n", espnow_version);
    // ESP-NOW
    GOTO_ON_ESP_ERROR(esp_now_init(), end, "ESP-NOW init failure\n");
    GOTO_ON_ESP_ERROR(esp_now_register_send_cb(espnow_send_callback), end, "ESP-NOW send callback failure\n");
    GOTO_ON_ESP_ERROR(esp_now_register_recv_cb(espnow_recv_callback), end, "ESP-NOW receive callback failure\n");
#if CONFIG_ESPNOW_ENABLE_POWER_SAVE
    GOTO_ON_ESP_ERROR(esp_now_set_wake_window(CONFIG_ESPNOW_WAKE_WINDOW), end, "ESP-NOW wake window failure\n");
    GOTO_ON_ESP_ERROR(esp_wifi_connectionless_module_set_wake_interval(CONFIG_ESPNOW_WAKE_INTERVAL), err, "ESP-NOW wake interval failure\n");
#endif

    // Add broadcast peer
    esp_now_peer_info_t* peer = create_peer(&linkaddr_broadcast);
    if (peer == NULL)
    {
        LOG_ERR("Error creating peer information\n");
        return FAILURE;
    }
    GOTO_ON_ESP_ERROR(esp_now_add_peer(peer), end_peer, "ESP-NOW broadcast init failure\n");

    xTaskCreate(espnow_task, "ESP-Now Main Task", 2048, NULL, 4, NULL);
    s_initialised = true;

    end_peer:
    free(peer);
    end:
    return (ret == ESP_OK ? SUCCESS : FAILURE);
}

/**
 * @brief Shutdown the mac layer
 * 
 * @return
 *          - SUCCESS: succeeded
 *          - RUNNING: ESP-NOW is not initialised
 *
 * Shuts down the ESP-NOW protocol and 
 */
status_t espnow_deinit(void)
{
    if(!s_initialised)
        return RUNNING;

    LOG_INFO("Shutting down ESP-NOW\n");

    // Task and queue
    vQueueDelete(s_espnow_queue);
    s_espnow_queue = NULL;

    // ESP-NOW
    esp_now_peer_num_t num;
    esp_now_peer_info_t* peer = NULL;
    esp_now_del_peer(linkaddr_broadcast.u8);
    esp_now_get_peer_num(&num);
    for (uint8_t i = 0; i < num.total_num; i++)
    {
        esp_now_fetch_peer(true, peer);
        esp_now_del_peer(peer->peer_addr);
        free(peer);
    }
    esp_now_deinit();

    //Wifi
    //TODO: add the wifi, if needed

    s_initialised = false;
    return SUCCESS;
}

/**
 * @brief Send packet to destination
 * 
 * @param dest the link address of the destination
 * @param data the buffer containing the data
 * @param len the size of the buffer
 * @return 
 *          - TX_OK: succeeded
 *          - TX_ERROR: invalid arguments or sending failure
 *
 * Transmits a packet using the ESP-NOW protocol to the requested destination.
 */
transmit_status_t espnow_sendto(const linkaddr_t* dest, const uint8_t* data, size_t len)
{
    if(s_initialised == false || dest == NULL || data == NULL || len == 0 || len >= ESP_NOW_MAX_DATA_LEN)
        return TX_ERROR;

    if (!(linkaddr_cmp(dest, &linkaddr_broadcast)) && !esp_now_is_peer_exist(dest->u8))
    {
        LOG_INFO("Destination ");
        LOG_LLADDR_INFO_(dest);
        LOG_INFO_(" unknown, adding to neighbours\n");
        esp_now_peer_info_t* peer = create_peer(dest);
        if(peer == NULL)
        {
            LOG_ERR("Could not create new peer, cannot send message\n");
            return TX_ERROR;
        }
        if(esp_now_add_peer(peer) != ESP_OK)
        {
            LOG_ERR("Error adding new peer, cannot send message\n");
            free(peer);
            return TX_ERROR;
        }
        free(peer);
    }

    if(esp_now_send(dest->u8, data, len) != ESP_OK)
    {
        LOG_ERR("Error sending data to ");
        LOG_LLADDR_ERR_(dest);
        LOG_EMPTY_ERR();
        return TX_ERROR;
    }
    return TX_OK;
}

/**
 * @brief Broadcast packet to all neighbouring nodes
 * 
 * @param data the buffer containing the data
 * @param len the size of the buffer
 * @return 
 *          - TX_OK: succeeded
 *          - TX_ERROR: invalid arguments or sending failure
 *
 * Transmits a packet to the broadcast address, here FF:FF:FF:FF:FF:FF. Uses the
 * @ref espnow_sendto "espnow_sendto" function.
 */
transmit_status_t espnow_broadcast(const uint8_t* data, size_t len)
{
    if(s_initialised == false || data == NULL || len == 0 || len >= ESP_NOW_MAX_DATA_LEN)
        return TX_ERROR;

    return espnow_sendto(&linkaddr_broadcast, data, len);
}

/**
 * @brief Set the ESP-NOW receive callback function
 * 
 * @param callback the callback function on frame reception
 * @return
 *          - SUCCESS: succeeded
 *          - FAILURE: invalid callback provided
 *          - RUNNING: succeeded but a previous function was overriden
 *
 * Set the callback function to be executed on every frame received. The function
 * takes a pointer to the data contained in the MAC frame, as well as the size of
 * the buffer. It als takes a pointer to an link layer info box, contianing various
 * information, such as the source and destination link addresses, but also network
 * statistics and info, such as RSSI, channel, data rate, reception timestamp, etc.
 */
status_t set_espnow_recv_callback(void (* callback)(const link_recv_info_t*, const uint8_t*, const size_t))
{
    if(callback == NULL)
        return FAILURE;

    status_t code = s_espnow_recv_cb != NULL ? RUNNING : SUCCESS;
    s_espnow_recv_cb = callback;

    return code;
}

/**
 * @brief Set the ESP-NOW send callback function
 * 
 * @param callback the callback function on frame transmission
 * @return
 *          - SUCCESS: succeeded
 *          - FAILURE: invalid callback provided
 *          - RUNNING: succeeded but a previous function was overriden
 *
 * Set the callback function to be executed on every frame sent. The function
 * takes a pointer to the layer 2 address of the destination, as well as the
 * status of the link between both parties.
 */
status_t set_espnow_send_callback(void (* callback)(const linkaddr_t*, const link_status_t))
{
    if(callback == NULL)
        return FAILURE;

    status_t code = s_espnow_send_cb != NULL ? RUNNING : SUCCESS;
    s_espnow_send_cb = callback;

    return code;
}

/*----------------------------------------------------------------------------
    Driver Definition
 ----------------------------------------------------------------------------*/

/**
 * @brief ESP-NOW mac driver
 */
const struct mac_driver espnow_driver = {
    "ESP-NOW",
    espnow_init,
    espnow_deinit,
    espnow_broadcast,
    espnow_sendto,
    set_espnow_recv_callback,
    set_espnow_send_callback
};
