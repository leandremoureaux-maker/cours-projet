/**
*  local include
*/
#include "network.h"

/**
*   System includes
*/
#include <arpa/inet.h>
#include <netinet/in.h>
#include <stdint.h>
#include <stdio.h>
#include <sys/socket.h>
#include <unistd.h>

typedef struct info_s {
	bool client;
	bool shutdown;
	int server;
	int socket;
	char ip[INET_ADDRSTRLEN];
	int port;
} info_t;

size_t receive_tcp_packet(int socket, uint8_t *data, const size_t len)
{
	if (socket < 0 || data == NULL)
		return 0;

	if (len == 0)
	{
		fprintf(stderr, "Cannot send message of size 0\n");
		return 0;
	}
	int nb_chars = 0;
	while ((nb_chars = recv(socket, data, len - 1, MSG_DONTWAIT)) < 0)
	{
		if (errno != EAGAIN && errno != EWOULDBLOCK)
			return 0;
		usleep(10);
	}
	data[nb_chars] = '\0';
	
	return nb_chars;
}

void send_tcp_packet(int socket, const uint8_t *data, const size_t len)
{
	if (socket < 0 || data == NULL)
		return;
	
	if (len == 0)
	{
		fprintf(stderr, "Cannot send message of size 0\n");
		return;
	}

	send(socket, data, len, 0);
}

void connexion(int client_fd, ){
    struct socket addr;
    addr.sin_family = AF_INET;
    addr.sin_port = htons(port);

    memcpy(&addr.sin_addr.s_addr, server->h_addr, server->h_length);

    //connect to the server
    if (connect(client_fd,(struct socket*) &addr, sizeof(addr))>=0){

    }
}