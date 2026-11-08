/**
 *  local include
 */
#include "network.h"

/**
 *   System includes
 */
#include <netinet/in.h>
#include <sys/socket.h>

#include <arpa/inet.h>
#include <netdb.h>
#include <unistd.h>

typedef struct info_s {
  int port;
  int tp;
  char *id = argv[4];
  char *file = argv[5];
  int client_fd;
  int server_fd;
} info_t;

int port = atoi(argv[1]);
int tp = atoi(argv[3]);
char *id = argv[4];
char *file = argv[5];
int client_fd;
int server_fd;