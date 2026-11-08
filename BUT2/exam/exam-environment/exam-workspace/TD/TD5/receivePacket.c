#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>

int main(int argc, char *argv[])
{
    int port = atoi(argv[1]);

    // Create socket
    int server_fd;
    if((server_fd = socket(AF_INET, SOCK_STREAM, 0)) < 0)
    {
        perror("Socket failed");
        exit(EXIT_FAILURE);
    }

    // Prepare the socket address and port
    struct sockaddr_in addr;
    addr.sin_family = AF_INET; // IPv4
    addr.sin_addr.s_addr = INADDR_ANY; // All adresses
    addr.sin_port = htons(port); // Convert port to network binary
    socklen_t addrlen = sizeof(addr);

    // Attach the socket to the port
    if (bind(server_fd, (struct sockaddr*) &addr, addrlen) < 0)
    {
        perror("Bind failure");
        close(server_fd);
        exit(EXIT_FAILURE);
    }

    // Open the socket and listen for connections
    if (listen(server_fd, 5) < 0)
    {
        perror("Listen");
        close(server_fd);
        exit(EXIT_FAILURE);
    }

    fprintf(stderr, "Start server on port %d\n", port);

    int client_socket;
    char client_ip[INET_ADDRSTRLEN];
    char msg[1024];
    int read_val = 0;
    int msg_len = 0;

    for (;;)
    {
        // Wait and accept incoming connections
        if ((client_socket = accept(server_fd, (struct sockaddr*) &addr, &addrlen)) < 0)
        {
            perror("Accept");
            break;
        }

        // Convert IP from network binary value to text
        if(inet_ntop(AF_INET, &addr.sin_addr, client_ip, INET_ADDRSTRLEN) == NULL)
            perror("Cannot get IP address");
        else
            fprintf(stderr, "Client coeming from %s:%d\n", client_ip, ntohs(addr.sin_port));

        // Read messages from server and respond from stdin
        while ((read_val = read(client_socket, msg, 1024 - 1)) > 0)
        {
            msg[read_val] = '\0';
            fprintf(stdout, "%s", msg);
            if(fgets(msg, 1024 - 1, stdin) == NULL)
                break;

            send(client_socket, msg, strlen(msg), 0);
        }
        
        if(read_val == -1)
        {
            perror("Read");
            break;
        }

        // Close the client socket
        fprintf(stderr, "Socket closed\n");
        close(client_socket);
    }

    // Close the server
    close(server_fd);
    
    return 0;
}