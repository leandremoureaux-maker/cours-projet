#include "logger.h"


 // Structure de donnees recus par le socket
typedef struct log_msg_s {
    char app[16]; // le nom de l’application
    logger_level_t level; // le niveau de log
    char msg[256]; // le message de log
} log_msg_t;


// Enumeration des niveaux de log
typedef enum : uint8_t {
    LOG_LEVEL_DEBUG = 0, // messages de debug
    LOG_LEVEL_INFO, // messages d’information
    LOG_LEVEL_WARN, // messages d’avertissement
    LOG_LEVEL_ERROR // messages d’erreur
} logger_level_t;

volatile bool resto_open = true;
log_msg_t *ma_file = NULL; 


void* thread_producteur(void* arg) {
    log_msg_t *file = (log_msg_t*) arg; 

    while (resto_open) {

        queue_wait_add(file, val);
        sleep(1); 
    }
    for (int i = 0; i < nb_cuisinier; i++) {
        queue_wait_add(file, (void*)-1);
    }
    
    return NULL; 
}


bool logger_add(log_msg_t *logger, void *elt);





