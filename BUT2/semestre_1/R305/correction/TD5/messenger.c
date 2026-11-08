/**
 * @file messenger.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Messenger combining the packet sender and packet receiver
 * @version 0.1
 * @date 2026-10-10
 * 
 * @copyright Copyright (c) 2026, IUT Vannes, Université Bretagne Sud, France.
 * 
 */

// -----------------------------------------
// Local includes
// -----------------------------------------
#include "sendPacket.h"
#include "receivePacket.h"

// -----------------------------------------
// System includes
// -----------------------------------------
#include <arpa/inet.h>
#include <asm-generic/socket.h>
#include <errno.h>
#include <netinet/in.h>
#include <pthread.h>
#include <signal.h>
#include <stdbool.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <unistd.h>

// -----------------------------------------
// Macro definitions
// -----------------------------------------

#define MAX_DATA_BUFFER					128

// -----------------------------------------
// Structure definitions
// -----------------------------------------

typedef struct info_s {
	bool client;
	bool shutdown;
	int server;
	int socket;
	char ip[INET_ADDRSTRLEN];
	int port;
} info_t;

// -----------------------------------------
// Variable definitions
// -----------------------------------------

static info_t info = {.client = true, .shutdown = false, .server = -1, .socket = -1, .ip = "NULL", .port = 0};

// -----------------------------------------
// Function definitions
// -----------------------------------------

void signal_handler(int sig);
void * msg_receiver_server(void *data);
void * msg_receiver_client(void *data);
void msg_sender(info_t *info);
int new_tcp_server(int port);
int new_tcp_client(char* ip, int port);
void close_socket(int socket);
void run_server(void);
void run_client(void);

// -----------------------------------------
// Function implementation
// -----------------------------------------

/**
 * @brief Signal handler for SIGINT
 * 
 * @param	sig		Captured signal
 */
void signal_handler(int sig)
{
	if (sig == SIGINT)
	{
		fprintf(stdout, "\nShutting down the server...\n");
		info.shutdown = true;
		if (info.socket >= 0)
		{
			shutdown(info.socket, SHUT_RD);
		}

		if (info.server >= 0)
		{
			shutdown(info.server, SHUT_RD);
		}
	}
	else {
		fprintf(stderr, "Unexpected signal received, ignoring\n");
	}
}

/**
 * @brief Message receiver server function which accepts connections from the
 * server socket until the server is shutdown. When a connection is accepted, all
 * received messages are printed on the screen
 * 
 * @param	data	Pointer to shared structure for shutdown
 * @return			Return NULL
 */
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
 * @brief Message receiver client function which reads form the socket and
 * prints to the screen
 * 
 * @param	data	Pointer to shared structure for shutdown
 * @return			Return NULL
 */
void * msg_receiver_client(void *data)
{
	info_t *shared_info = (info_t*) data;

	char buffer[MAX_DATA_BUFFER];
	while (!shared_info->shutdown && receive_tcp_packet(info.socket, (uint8_t *) buffer, MAX_DATA_BUFFER) > 0)
		fprintf(stdout, " < |%s:%d| %s", shared_info->ip, shared_info->port, buffer);

	fprintf(stderr, "Receiver shutdown\n");

	shared_info->shutdown = true;
	close_socket(shared_info->socket);

	return NULL;
}

/**
 * @brief Message sender function to send messages from STDIN to the socket
 * 
 * @param	info	Structure for shared information
 */
void msg_sender(info_t *shared_info)
{
	char buffer[MAX_DATA_BUFFER];
	while (fgets(buffer, MAX_DATA_BUFFER, stdin) && !shared_info->shutdown)
		send_tcp_packet(shared_info->socket, (uint8_t *) buffer, strlen(buffer));

	fprintf(stderr, "Sender shutdown\n");
}

/**
 * @brief Create a new TCP server socket
 * 
 * @param	port	The port on which the server will run
 * @return			ID of the created socket
 */
int new_tcp_server(int port)
{
	// Create socket
	int socket_id;
	if((socket_id = socket(AF_INET, SOCK_STREAM, 0)) < 0)
		return 0;

	// Prepare the socket address and port
	struct sockaddr_in addr;
	addr.sin_family = AF_INET;	// IPv4
	addr.sin_addr.s_addr = INADDR_ANY;	// All adresses
	addr.sin_port = htons(port); // Convert port to network binary
	socklen_t addrlen = sizeof(addr);

	// Attach the socket to the port
	if (bind(socket_id, (struct sockaddr*) &addr, addrlen) < 0)
	{
		close(socket_id);
		return 0;
	}

	// Open the socket and listen for connections
	if (listen(socket_id, 5) < 0)
	{
		close(socket_id);
		return 0;
	}

	fprintf(stdout, "Server started on port %d\n", port);	

	return socket_id;
}

/**
 * @brief Create a new TCP client socket and connect to the server
 * 
 * @param	ip		IP address of the remote server
 * @param	port	Port number of the remote server
 * @return			The ID of the created socket
 */
int new_tcp_client(char* ip, int port)
{
	if (ip == NULL || port < 0)
	{
		fprintf(stderr, "Invalid IP and Port for client socket\n");
		errno = EADDRNOTAVAIL;
		return 0;
	}

	// Create the socket
	int socket_id;
	if ((socket_id = socket(AF_INET, SOCK_STREAM, 0)) < 0)
		return 0;

	// Prepare the socket address family and port number
	struct sockaddr_in addr;
	addr.sin_family = AF_INET;
	addr.sin_port = htons(port);

	// Convert IPv4 and IPv6 addresses from text to binary
	if (inet_pton(AF_INET, ip, &addr.sin_addr) <= 0)
	{
		fprintf(stderr, "Invalid address / Address not supported\n");
		close(socket_id);
		errno = EADDRNOTAVAIL;
		return 0;
	}

	// Connect to the server
	if (connect(socket_id, (struct sockaddr*) &addr, sizeof(addr)) < 0)
	{
		close(socket_id);
		return 0;
	}

	return socket_id;
}

/**
 * @brief Close the provided socket
 * 
 * @param	socket	The socket to close
 */
void close_socket(int socket)
{
	if (socket < 0)
		return;

	close(socket);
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

/**
 * @brief Start the messenger as a client, connecting to a server to send messages
 * to.
 */
void run_client(void)
{
	fprintf(stderr, "Running as messenger client...\n");
	info.client = true;
	info.socket = new_tcp_client(info.ip, info.port);
	if (info.socket == 0)
	{
		perror("Erorr creating client socket");
		exit(EXIT_FAILURE);
	}

	fprintf(stderr, "Connection to server established.\n");

	// Start receiver thread
	pthread_t receiver;
	pthread_create(&receiver, NULL, msg_receiver_client, &info);

	// Run sender
	msg_sender(&info);

	// Wait for receiver to end
	pthread_join(receiver, NULL);
}

/**
 * @brief Main messenger function
 * 
 * @param	argc	Number of arguments
 * @param	argv	Array of string arguments
 * @return			Program exit value
 */
int main(int argc, char* argv[])
{
	// Check arg length
	if (argc != 3 && argc != 2)
	{
		fprintf(stderr, "Invalid number of arguments %d\n", argc - 1);
		fprintf(stderr, "For messenger server, 1 argument is expected <port>\n");
		fprintf(stderr, "For messenger client, 2 arguments are expected <port> <server_ip>\n");
		return EXIT_FAILURE;
	}

	// Get the port number
	info.port = atoi(argv[1]);
	if(info.port == 0)
	{
		fprintf(stderr, "Invalid port number '%s'\n", argv[1]);
		return EXIT_FAILURE;
	}
	// Get the server IP, if provided
	if (argc == 3)
		strcpy(info.ip, argv[2]);

	// Set signal handler
	signal(SIGINT, signal_handler);

	// If no IP is provided, run as server
	if (strcmp(info.ip, "NULL") == 0)
		run_server();
	// Run as client
	else
		run_client();

	// If a client socket is open, close it
	if (info.socket > 0)
	{
		close(info.socket);
		fprintf(stderr, "||Messenger disconnected...\n");
	}

	// If a server socket is open close it
	if (info.server > 0)
	{
		close(info.server);
		fprintf(stderr, "Messenger server shutdown...\n");
	}

	return EXIT_SUCCESS;
}