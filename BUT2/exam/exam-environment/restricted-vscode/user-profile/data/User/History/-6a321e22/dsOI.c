/**
 *  local include
 */
// #include "network.h"

/**
 *   System includes
 */
#include <arpa/inet.h>
#include <netdb.h>
#include <netinet/in.h>
#include <string.h>
#include <sys/socket.h>
#include <unistd.h>

/**
 * @brief créaction du socket
 *
 * @param port_t port du socket
 * @param host host (ici localhost ou 127.0.0.1)
 * @return struct hostent nom de domaine
 */
struct hostent socket_add(int port_t, char *host) {
  struct sockaddr_in addr;
  addr.sin_family = AF_INET;
  addr.sin_port = htons(port_t);

  struct hostent *server = gethostbyname(host);
  memcpy(&addr.sin_addr.s_addr, server->h_addr, server->h_length);
  return *server;
}

/**
 * @brief fermeture du socket
 *
 * @param server nom de domaine du server permettant de le reconnaitre
 * @param socket numéro de socket permettant a close() de le fermer
 */
void socket_remove(struct hostent *server, int socket) {
  if (server != NULL) {
    close(socket);
  }
}
