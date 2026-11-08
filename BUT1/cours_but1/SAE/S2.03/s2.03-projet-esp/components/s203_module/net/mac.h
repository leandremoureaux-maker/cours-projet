/**
 * @file mac.h
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief MAC interface
 * @version 0.1
 * @date 2024-06-16
 * 
 * @copyright Copyright (c) 2024 INZU, IRISA, Université Bretagne Sud, France.
 *
 * 
 */

// Driver includes
#include "utils/types.h"
#include "net/linkaddr.h"

// C includes
#include <stdint.h>

#ifndef MAC_H_
#define MAC_H_

#define MAC_CONF_WITH_ESPNOW 1

#ifdef CONFIG_MAC_DRIVER
    #define NETSTACK_MAC                                    CONFIG_MAC_DRIVER
#else
    #if MAC_CONF_WITH_ESPNOW
        #define NETSTACK_MAC                                espnow_driver
    #elif MAC_CONF_WITH_ESPNOW_LINUX
        #define NETSTACK_MAC                                espnow_linux_driver
    #else
        #error Unknown MAC configuration
    #endif
#endif

/**
 * @brief Network packet statistics
 * 
 * Network statistics extracted from RX packet radio metadata header, where
 * available.
 */
typedef struct {
    /**
     * @brief Received Signal Strength Indicator (RSSI) of packet, in dBm
     */
    int rssi;

    /**
     * @brief PHY encoding of the apcket
     *
     * Only valid for non HT(11bg) packet
     */
    uint16_t rate;

    /**
     * @brief Protocol of received packet
     * 
     * 0: non HT (11bg) packet
     * 1: HT (11n) packet
     * 3 VHT (11ac) packet
     */
    uint16_t sig_mode;

    /**
     * @brief Modulation Coding Scheme
     * 
     * If it is an HT (11n) packet, this shows the modulation, ranging from 9 to
     * 70 (MSC0 - MSC76)
     */
    uint16_t mcs;

    /**
     * @brief Channel Bandwidth of the packet
     * 
     * 0: 20MHz
     * 1: 40MHz
     */
    uint16_t cwb;

    /**
     * @brief Indicates of smoothing is recommended
     * 
     * 1: smoothing is recommended
     * 0: only per-carrier indipendant (unsmoothed) channel estimate is recommended
     */
    uint16_t smoothing;
    
    /**
     * @brief Indicates if the PPDU is a sounding PPDU
     * 
     * 0: souding PPDU
     * 1: PPDU is not a sounding PPDU.
     * Souding PPDU is used for channel estimation by the requested receiver
     */
    uint16_t not_sounding;

    /**
     * @brief Aggregation
     * 
     * 0: MPDU packet
     * 1: AMPDU packet
     */
    uint16_t aggregation;

    /**
     * @brief Space Time Block Code (STBC)
     *
     * 0: No STBC packet
     * 1: STBC packet 
     */
    uint16_t stbc;

    /**
     * @brief Forward Error Correction (FEC)
     *
     * 0: No correction
     * 1: LDPC 11n packet 
     */
    uint16_t fec_coding;

    /**
     * @brief Short Guide Iterval (SGI)
     * 
     * 0: Long GI
     * 1: Short GI
     */
    uint16_t sgi;

    /**
     * @brief RF module noise floor, in dBm
     */
    int noise_floor;

    /**
     * @brief Number of subframes aggregated in AMPDU
     */
    uint16_t ampdu_cnt;

    /**
     * @brief Primary channel where the packet was received
     */
    uint16_t channel;

    /**
     * @brief Secondary chanel where the packet was received
     *
     * 0: None
     * 1: Above
     * 2: Below 
     */
    uint16_t secondary_channel;

    /**
     * @brief Local time where the packet was received, in microseconds
     *
     * Precise only if model sleep or light sleep is not enabled 
     */
    uint16_t timestamp;

    /**
     * @brief Antenna number where the packet was received
     *
     * 0: WiFi antenna 0
     * 1: WiFi antenna 1
     */
    uint16_t ant;

    /**
     * @brief Length of packet including Frame Check Sequence (FCS)
     */
    uint16_t sig_len;

    /**
     * @brief State of the packet
     * 
     * 0: No errors
     * >0: Errors
     */
    uint16_t rx_state;
} net_pkt_rx_ctrl_t;

/**
 * @brief Information from received packet header
 * 
 * Basic information containing the source and destination layer 2 addresses, as
 * well as network statistics from the RX radio metadata header.
 */
typedef struct {
    /**
     * @brief Source layer 2 address
     */
    linkaddr_t src;

    /**
     * @brief Destination layer 2 address
     */
    linkaddr_t dest;

    /**
     * @brief Network radio metadata statistics @see net_pkt_rx_ctrl_t
     *
     * Can be NULL if no statistics provided
     */
    net_pkt_rx_ctrl_t* stats;
} link_recv_info_t;

/**
 * @brief Link layer transmit status
 *
 * The status of the current transmission on the link layer.
 * Provided confirmation of transmission as well as potential arrival where ACKs
 * are used.
 */
typedef enum : uint8_t {
    /**
     * @brief Transmission was successful and confirmed (ACK), where applicable
     */
    TX_OK,

    /**
     * @brief The packet was transmitted, but arrival was not confirmed
     */
    TX_NOACK,

    /**
     * @brief Transmission failed
     */
    TX_ERROR
} transmit_status_t;

/**
 * @brief Link sending status
 * 
 * The status of the sent packet from the callback function
 */
typedef enum : uint8_t {
    /**
     * @brief The data was sent successfully
     */
    SEND_SUCCESS,

    /**
     * @brief The data wasn't sent successfully
     */
    SEND_FAIL
} link_status_t;

/**
 * @brief The layer 2 driver
 *
 * The mac driver containing all common functions for all possible mac layers
 * accross all possible platforms and protocols.
 */
struct mac_driver {

    /**
     * @brief The name of the driver
     */
    char* name;

    /**
     * @brief Initialise the mac layer
     * @return
     *          - SUCCESS: succeeded
     *          - FAILURE: ESP-NOW or network interface cannot be initialised
     *          - RUNNING: ESP-NOW is already initialised
     */
    status_t (* init)(void);

    /**
     * @brief Shutsdown the mac layer
     * @return
     *          - SUCCESS: succeeded
     *          - RUNNING: ESP-NOW is not initialised
     */
    status_t (* deinit)(void);

    /**
     * @brief Send message to broadcast layer 2 address
     * @param data pointer to data buffer
     * @param len length of data bufffer
     * @return 
     *          - TX_OK: succeeded
     *          - TX_ERROR: invalid arguments or sending failure
     *
     * Send data to all devices on the shared medium using the broadcast address
     * (i.e. FF:FF:FF:FF:FF:FF for layer 2 mac).
     * Utilises @ref sendto "sendto" to send the data @see sendto.
     * @note the contents of data can change after function call
     */
    transmit_status_t (* broadcast)(const uint8_t*, const size_t);

    /**
     * @brief Send message to specific device
     * @param dest link address of the receiving device
     * @param data pointer to data buffer
     * @param len length of data buffer
     * @return 
     *          - TX_OK: succeeded
     *          - TX_ERROR: invalid arguments or sending failure
     *
     * Adds the data buffer to the payload of the layer 2 frame. The provided
     * destination address is set in the layer 2 header.
     * @note the contents of data can change after function call
     */
    transmit_status_t (* sendto)(const linkaddr_t*, const uint8_t*, const size_t);

    /**
     * @brief Set callback on packet receipt
     * @param callback callback function
     * @return
     *          - SUCCESS: succeeded
     *          - FAILURE: invalid callback provided
     *          - RUNNING: succeeded but a previous function was overriden
     * 
     * Set the function to be called upon receiving a layer 2 packet. The payload
     * as well as relative packet information, such as source and destination
     * addresses with network information (RSSI, timestamp, channel, rate, etc.)
     * @see link_recv_info_t .rssi
     * The @ref data "data" buffer is volatile and must be copied out of input
     * buffer before function closure to avoid packet loss.
     */
    status_t (* set_link_rcv_callback)(void (*callback)(const link_recv_info_t*, const uint8_t*, const size_t));

    /**
     * @brief Set callback on packet sent
     * @param callback callback function
     * @return
     *          - SUCCESS: succeeded
     *          - FAILURE: invalid callback provided
     *          - RUNNING: succeeded but a previous function was overriden
     * 
     * Set the function to be called when a packet has been sent by the device.
     * The mac address of the destination as well as the status of the link are
     * returned.
     */
    status_t (* set_link_send_callback)(void (* callback)(const linkaddr_t*, const link_status_t));
};

extern const struct mac_driver NETSTACK_MAC;
#endif