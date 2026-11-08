#include "logger.h"
#include <pthread.h>
#include <signal.h>
#include <stdbool.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

/**
 * @brief 4 niveaux de logger
 *
 */
typedef enum : uint8_t {
  LOG_LEVEL_DEBUG = 0, // messages de debug
  LOG_LEVEL_INFO,      // messages d’information
  LOG_LEVEL_WARN,      // messages d’avertissement
  LOG_LEVEL_ERROR      // messages d’erreur
} logger_level_t;

/**
 * @brief message de log a envoyer
 *
 */
typedef struct log_msg_s {
  char app[16];         // le nom de l’application
  logger_level_t level; // le niveau de log
  char msg[256];        // le message de log
} log_msg_t;

volatile bool resto_open = true;
log_msg_t *loggers = NULL;
int nbDeLogger = 0;

/**
 * @brief ajouter un logger
 *
 * @param logger structure du logger
 * @param app le nom de l'appli qui envoie des log
 * @param niveauDeLog niveaux de log
 * @param msg_n message de log a envoyer
 * @return true si crée
 * @return false sinon
 */
bool logger_add(log_msg_t *logger, char app[16], logger_level_t niveauDeLog,
                char msg_n) {

  if (logger == NULL) {
    fprintf(stderr, "ERROR: [%s | %d | %s()] No logger provided\n", __FILE__,
            __LINE__, __func__);
    return false;
  }

  logger->app[16] = app[16];
  logger->level = niveauDeLog;
  logger->msg[256] = msg_n;
  nbDeLogger++;

  return true;
}

/**
 * @brief
 *
 * @param arg
 * @return void*
 */
void *thread_producteur(void *arg) {
  log_msg_t *loggers = (log_msg_t *)arg;

  for (int i = 0; i < nb_cuisinier; i++) {
    queue_add(loggers[i], loggers[i].app[16], loggers[i].level, loggers[i].msg)
  }

  return NULL;
}
