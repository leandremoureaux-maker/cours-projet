typedef struct log_msg_s logger_level_t;
typedef enum : uint8_t;
bool logger_add(log_msg_t *logger, char app, logger_level_t niveauDeLog,char msg_n);