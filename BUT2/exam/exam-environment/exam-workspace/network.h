/**
 * @brief créaction du socket
 *
 * @param port_t port du socket
 * @param host host (ici localhost ou 127.0.0.1)
 * @return struct hostent nom de domaine
 */
struct hostent socket_add(int port_t, char *host);

/**
 * @brief
 *
 * @param server nom de domaine du server permettant de le reconnaitre
 * @param socket numéro de socket permettant a close() de le fermer
 */
void socket_remove(struct hostent *server, int socket);