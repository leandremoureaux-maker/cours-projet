/**
 * @file sendPacket.c
 * @author Edward Staddon (edward.staddon@univ-ubs.fr)
 * @brief Send packet source file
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

// -----------------------------------------
// System includes
// -----------------------------------------
#include <arpa/inet.h>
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

/*----------------------------------------------------------------------------*/

void send_udp_packet(int socket, const uint8_t *data, const size_t len, char *ip, int port)
{
	if (socket < 0 || data == NULL)
		return;

	if (len == 0)
	{
		fprintf(stderr, "Cannot send message of size 0\n");
		return;
	}
	if (ip == NULL || port <= 0)
	{
		fprintf(stderr, "Invalid IP (%s) and port number (%d)\n", ip, port);
		return;
	}

	struct sockaddr_in addr;
	addr.sin_family = AF_INET;
	addr.sin_port = htons(port);

	if (inet_pton(AF_INET, ip, &addr.sin_addr) <= 0)
	{
		fprintf(stderr, "Invalid address / Address not supported\n");
		return;
	}

	sendto(socket, data, len, 0, (struct sockaddr *) &addr, port);
}