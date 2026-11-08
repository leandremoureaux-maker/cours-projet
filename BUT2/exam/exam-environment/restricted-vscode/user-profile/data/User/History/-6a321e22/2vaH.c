/**
 *  local include
 */
// #include "network.h"

/**
 *   System includes
 */
#include <netinet/in.h>
#include <sys/socket.h>

#include <arpa/inet.h>
#include <netdb.h>
#include <unistd.h>

/**
 * @brief
 *
 * @param port_t
 */
void connec(int port_t) {

  struct sockaddr_in addr;
  addr.sin_family = AF_INET;
  addr.sin_port = htons(port_t);

  memcpy(&addr.sin_addr.s_addr, server->h_addr, server->h_length);
}