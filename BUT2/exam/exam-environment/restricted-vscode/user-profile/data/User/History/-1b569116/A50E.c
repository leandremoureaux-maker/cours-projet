#include "logger.h"


 // Structure de donnees recus par le socket
typedef struct log_msg_s {
    char app[16]; // le nom de l’application
    logger_level_t level; // le niveau de log
    char msg[256]; // le message de log
} log_msg_t;