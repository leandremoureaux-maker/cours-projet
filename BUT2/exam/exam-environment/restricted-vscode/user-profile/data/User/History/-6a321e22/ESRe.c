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

void connexion(){
    struct sockaddr_in addr;
    addr.sin_family = AF_INET;
    addr.sin_port = htons(port);


    struct hostent *server = gethostbyname(host);
    if (server == NULL) {
        fprintf(stderr, "Erreur : adresse ou nom de domaine inconnu (%s)\n", host);
        close(client_fd);
        exit(EXIT_FAILURE);
    }
    
    memcpy(&addr.sin_addr.s_addr, server->h_addr, server->h_length);

    //connect to the server
    if (connect(client_fd,(struct sockaddr*) &addr, sizeof(addr))<0){
        perror("connection failed");
        close(client_fd);
        exit(EXIT_FAILURE);
    }
}