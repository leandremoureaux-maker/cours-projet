/**
 * @file receivePacket.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Receive packet source file
 * @version 0.1
 * @date 2026-10-10
 * 
 * @copyright Copyright (c) 2026, IUT Vannes, Université Bretagne Sud, France.
 * 
 */

// -----------------------------------------
// Local includes
// -----------------------------------------
#include "receivePacket.h"

// -----------------------------------------
// System includes
// -----------------------------------------
#include <arpa/inet.h>
#include <errno.h>
#include <errno.h>
#include <netinet/in.h>
#include <stdint.h>
#include <stdio.h>
#include <sys/socket.h>
#include <unistd.h>

// -----------------------------------------
// Macro definitions
// -----------------------------------------

// -----------------------------------------
// Variable definitions
// -----------------------------------------

// -----------------------------------------
// Function definitions
// -----------------------------------------

// -----------------------------------------
// Function implementation
// -----------------------------------------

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

/*----------------------------------------------------------------------------*/

size_t receive_udp_packet(int socket, uint8_t *data, size_t len, char *ip, int *port)
{
	if (socket < 0 || data == NULL)
		return 0;

	if (len == 0)
	{
		fprintf(stderr, "Cannot send message of size 0\n");
		return 0;
	}

	struct sockaddr_in addr;
	addr.sin_family = AF_INET;
	socklen_t addrlen = sizeof(addr);

	int nb_chars = recvfrom(socket, data, len, 0, (struct sockaddr *) &addr, &addrlen);
	data[nb_chars] = '\0';

	if (ip != NULL)
	{
		if (inet_ntop(AF_INET, &addr.sin_addr, ip, INET_ADDRSTRLEN) != NULL)
			fprintf(stderr, "Invalid address / Address not supported\n");
	}
	if (port != NULL)
		*port = addr.sin_port;

	return nb_chars;
}