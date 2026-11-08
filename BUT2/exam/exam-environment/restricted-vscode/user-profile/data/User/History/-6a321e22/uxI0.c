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

void * msg_receiver_server(void *data)
{
	info_t *shared_info = (info_t*) data;

	// Accept a server connection
	struct sockaddr_in addr;
	addr.sin_family = AF_INET;
	socklen_t addrlen = sizeof(addr);
	char buffer[MAX_DATA_BUFFER];
	// Keep running until shutdown requested
	while (!shared_info->shutdown)
	{
		// Get a new socket
		if ((shared_info->socket = accept(shared_info->server, (struct sockaddr *) &addr, &addrlen)) < 0)
		{
			if (errno != EINVAL)
				perror("Error with accepting client socket");
			shared_info->shutdown = true;
			return NULL;
		}

		// Get Port and IP of client
		shared_info->port = addr.sin_port;
		if (inet_ntop(AF_INET, &addr.sin_addr, shared_info->ip, INET_ADDRSTRLEN) == NULL)
		{
			perror("Cannot get connection IP address");
		}

		fprintf(stderr, "Client connection received\n");

		// Receive all messages and print to screen
		while (!shared_info->shutdown && receive_tcp_packet(shared_info->socket, (uint8_t *) buffer, MAX_DATA_BUFFER) > 0)
			fprintf(stdout, " < |%s:%d| %s", shared_info->ip, shared_info->port, buffer);

		fprintf(stderr, "Receiver shutdown\n");

		// Shutdown and close the socket
		shutdown(shared_info->socket, SHUT_RDWR);
		close_socket(shared_info->socket);
		shared_info->socket = -1;
	}

	return NULL;
}

/**
 * @brief Start the messenger as a server, waiting for client connections with
 * which to communicate with.
 */
void run_server(void)
{
	fprintf(stderr, "Running as messenger server...\n");
	info.client = false;

	// Create TCP server
	info.server = new_tcp_server(info.port);
	if (info.server == 0)
	{
		perror("Erorr creating server socket");
		exit(EXIT_FAILURE);
	}

	fprintf(stderr, "Waiting for client...\n");

	// Start receiver thread
	pthread_t receiver;
	pthread_create(&receiver, NULL, msg_receiver_server, &info);

	// Run sender
	msg_sender(&info);

	// Wait for receiver to end
	pthread_join(receiver, NULL);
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