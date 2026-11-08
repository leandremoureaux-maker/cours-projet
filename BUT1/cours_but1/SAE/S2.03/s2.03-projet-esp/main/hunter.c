/**
 * @file hunter.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Main hunter file
 * @version 0.1
 * @date 2026-04-30
 * 
 * @copyright Copyright (c) 2024 INZU, IRISA, Université Bretagne Sud, France.
 * 
 */
 /**
 * @file hunter.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Main hunter file
 */
 
// Main includes
#include "hunter.h"

// Local component includes
#include <net/mac.h>
#include <graphics/graphics.h>
#include "utils/types.h"

// Component includes
#include <string.h>
#include <unistd.h>

// Logger
#include "log/log.h"
#define LOG_LEVEL                   LOG_LEVEL_INFO
#define LOG_NAME                    "S203-Hunter"
#define LOG_NAME_COMPACT            "Huntr"


// password array
static char password_final[15] = {0};

// enum of recieved message type
typedef enum {
    MSG_DISCOVER = 0x00,
    MSG_SENSOR = 0x01,
    MSG_TARGET = 0x02,
    MSG_AUTH_REQ = 0x03,
    MSG_AUTH_SUCCESS = 0x04,
    MSG_AUTH_FAIL = 0x05
} msg_type_e;

// Generic type structure
typedef struct {
    uint8_t type;
} msg_type_t;

// Message's structure of the sent message
typedef struct {
    uint8_t type; 
    uint8_t id;   
} msg_discover_t;

// Message's structure of the responce/recieved message
typedef struct {
    uint8_t type;       
    uint8_t id;         
    char mdp[2];         
    float latitude;        
    float longitude;      
    uint8_t tel_type;   
    uint16_t tel_data;  
    uint8_t vide;
} __attribute__((packed)) msg_sensor_t;

// Authentication message structure
typedef struct {
    uint8_t type;       
    uint8_t id;         
    char mdp[14];
} __attribute__((packed)) msg_auth_req_t;

// Success message structure
typedef struct {
    uint8_t type;       
    uint8_t id;
    uint8_t longueur;  
    char message_secret[64];
} __attribute__((packed)) msg_auth_success_t;

// Fail message structure
typedef struct {
    uint8_t type;       
    uint8_t id;         
} __attribute__((packed)) msg_auth_fail_t;

// Recieved message's array if the password is correct/autentication successful (MSF_AUTH_SUCCESS recieved)
static char mess[64] = {0};

//Hunting function
static void on_received(const link_recv_info_t* info, const uint8_t* data, const size_t len) {

    const msg_type_t* msg = (const msg_type_t*) data;

    switch(msg->type) {
        
        // Behaviour if our esp device recieved a message
        case MSG_SENSOR: {
            const msg_sensor_t* sensor = (const msg_sensor_t*) data;
            
            LOG_INFO("Message recu, type=0x%02X len=%d\n", msg->type, (int)len);
            LOG_INFO("Capteur cache %d trouve ! MAC: %02X:%02X:%02X:%02X:%02X:%02X\n",
                    sensor->id,
                    info->src.u8[0], info->src.u8[1], info->src.u8[2],
                    info->src.u8[3], info->src.u8[4], info->src.u8[5]);
                
            char lettre1 = sensor->mdp[0];
            char lettre2 = sensor->mdp[1];
            
            LOG_INFO("-> bout de mot de passe trouve : %c%c\n", lettre1, lettre2); 
            

            int offset = (sensor->id - 2) * 2;
            if (offset >= 0 && offset < 14) {
                password_final[offset]     = lettre1;
                password_final[offset + 1] = lettre2;
                graphics_update_password(offset,     password_final[offset]);
                graphics_update_password(offset + 1, password_final[offset + 1]);
            }

            LOG_INFO("-> GPS : Lat: %.6f | Lon: %.6f\n", sensor->latitude, sensor->longitude);

            const char* tel_type_str;
            char tel_value_str[32];

            //Changes the programm's behaviour according to the type of telemetry recieved 
            switch (sensor->tel_type) {
                //Temperature 
                case 0x00:
                    tel_type_str = "Temperature";
                    snprintf(tel_value_str, sizeof(tel_value_str), "%.1f C", (int16_t)sensor->tel_data / 10.0f); 
                    break;
                //Humidity
                case 0x01:
                    tel_type_str = "Humidite";
                    snprintf(tel_value_str, sizeof(tel_value_str), "%.1f %%", sensor->tel_data / 2.0f);
                    break;
                //Brightness
                case 0x02:
                    tel_type_str = "Luminosite";
                    snprintf(tel_value_str, sizeof(tel_value_str), "%d lux", (int16_t)sensor->tel_data);
                    break;
                //Movement
                case 0x03:
                    tel_type_str = "Mouvement";
                    snprintf(tel_value_str, sizeof(tel_value_str), "%s", sensor->tel_data ? "Detecte" : "Aucun");
                    break;
                //Pressure
                case 0x04:
                    tel_type_str = "Pression";
                    snprintf(tel_value_str, sizeof(tel_value_str), "%.1f hPa", sensor->tel_data / 10.0f);
                    break;
                //Tension
                case 0x05:
                    tel_type_str = "Tension";
                    snprintf(tel_value_str, sizeof(tel_value_str), "%.2f V", sensor->tel_data / 100.0f);
                    break;
                //Sound
                case 0x06:
                    tel_type_str = "Sonore";
                    snprintf(tel_value_str, sizeof(tel_value_str), "%.1f dB", sensor->tel_data / 10.0f);
                    break;
                //Unknown
                default:
                    tel_type_str = "Inconnu";
                    snprintf(tel_value_str, sizeof(tel_value_str), "0x%04x", sensor->tel_data);
                    break;
            }
            LOG_INFO("-> Telemetrie : %s = %s\n", tel_type_str, tel_value_str);

            char tel_str[64];
            snprintf(tel_str, sizeof(tel_str), "Val: %s", tel_value_str);
            graphics_update_node(sensor->id, tel_str);

            LOG_INFO("=====================================\n");
            break;
        }

        // Case where we recieve the signal of the target device(final device which send the secret message if whe have the completed master password).
        case MSG_TARGET: {
            
            LOG_INFO("Capteur TARGET detecte ! Il est pret pour le MDP.\n");
            // Checks if the master password is complete.
            bool mdpComplet = true;
            for (int i = 0 ; i < 14; i++){
                if (password_final[i] == '\0') {
                    mdpComplet = false;
                    break;
                }
            }

            // In case of incomplete password
            if (!mdpComplet) {
                LOG_WARN("Le mot de passe est encore incomplet. On attend...\n");
                break; 
            }

            LOG_INFO("Le mot de passe est complet. Envoi en cours...\n");

            msg_auth_req_t maReq;
            maReq.type = MSG_AUTH_REQ;
            maReq.id = 23; 
            memcpy(maReq.mdp, password_final, 14);

            NETSTACK_MAC.sendto((const linkaddr_t *)&info->src, (const uint8_t *)&maReq, sizeof(msg_auth_req_t));

            break; 
        }

        // If the distant device refuses the connection
        case MSG_AUTH_FAIL: {
            const msg_auth_fail_t* fail = (const msg_auth_fail_t*) data;
            LOG_ERR("auth_fail : Refuse par le capteur ID %d\n", fail->id);
            break;
        }

        // If we successfully authenticated to the distant device
        case MSG_AUTH_SUCCESS: {
            const msg_auth_success_t* success = (const msg_auth_success_t*) data;
            
            LOG_INFO("-------------------------------------\n");
            LOG_INFO("Authentification reussie par le capteur Target %d !\n", success->id);

            LOG_INFO("Message secret recu : %.*s\n", 
                     success->longueur, 
                     success->message_secret); 
            LOG_INFO("-------------------------------------\n");
            
            char secret_propre[65] = {0}; 
            
            int taille_secret = success->longueur;
            if (taille_secret > 64) {
                taille_secret = 64; 
            }

            memcpy(secret_propre, success->message_secret, taille_secret);
            secret_propre[taille_secret] = '\0';

            graphics_update_secret(secret_propre);
            break;
        }

        default:
            LOG_INFO("Message ignore ou inconnu (Type: 0x%02X)\n", msg->type);
            break;
    }
}

// Graphical part
void app_main(void)
{
    if (graphics_init() == FAILURE)
    {
        LOG_ERR("Cannot start graphics, exiting\n");
        return;
    }

    if (NETSTACK_MAC.init() == FAILURE)
    {
        LOG_ERR("Cannot start network layer, exiting\n");
        graphics_deinit();
        return;
    }

    graphics_start();
    NETSTACK_MAC.set_link_rcv_callback(on_received);

    sleep(5);
    

    
    msg_discover_t my_discover_msg;
    my_discover_msg.type = MSG_DISCOVER;
    my_discover_msg.id = 23;

    // Infinite loop to send the discovery message indefinitely
    while(true){
        LOG_INFO("Envoi de la requete DISCOVER sur le broadcast...\n");
        
        NETSTACK_MAC.broadcast((const uint8_t*)&my_discover_msg, sizeof(msg_discover_t));
        
        sleep(10);
    }
}