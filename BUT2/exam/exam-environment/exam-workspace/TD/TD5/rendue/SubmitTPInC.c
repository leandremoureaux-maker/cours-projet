#include <sys/socket.h>
#include <netinet/in.h>
#include <stdlib.h>
#include <stdio.h>
#include <arpa/inet.h>
#include <unistd.h>
#include <string.h>
#include <netdb.h>

int main(int argc, char *argv[]){
    char* host = argv[1];
    int port = atoi(argv[2]);
    int tp = atoi(argv[3]);
    char* id = argv[4];
    char* file = argv[5];
    int client_fd;
    int server_fd;

    if ((client_fd = socket(AF_INET,SOCK_STREAM,0))<0){
        perror("socket failed");
        exit(EXIT_FAILURE);
    }
    if(host == NULL || strcmp(host,"") == 0){
        perror("host can't be null or empty");
        exit(EXIT_FAILURE);
    }
    if (port < 1024 || port > 65535){
        perror("port need to be between 1024 et ");
        exit(EXIT_FAILURE);
    }
    if (tp == 0){
        perror("host can't be null or empty");
        exit(EXIT_FAILURE);
    }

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
    
    //connexion to the server 
    char msg[1024];
    int msg_len;
    snprintf(msg, sizeof(msg), "11%d%s\r\n", tp, id);
    send(client_fd, msg, strlen(msg), 0);


    // read server respons
    msg_len = read(client_fd, msg, sizeof(msg) - 1);
    if (msg_len > 0) {
        msg[msg_len] = '\0'; 

        // check if we receive the code : 20
        if (strncmp(msg, "20", 2) == 0) {
            char login[256];
            char resp[2];
            sscanf(msg + 2, "%s", login);

            // ask to the user if this is the right login
            while (strcmp(resp,"y") != 0 && strcmp(resp,"n") != 0){
                printf("%s est ce le bon? [y/n]\n", login);
                scanf("%s", resp);
            }
            if (strcmp(resp,"n") == 0){
                perror("you're id isn't the right one ");
                close(client_fd);
                exit(EXIT_FAILURE);
            }
            printf("Authentification succedeed. \nask for transfer.\n");

            // send the request to transfer a file 
            snprintf(msg, sizeof(msg), "12\r\n");
            send(client_fd, msg, strlen(msg), 0);

            // read the port that the server send you
            msg_len = read(client_fd, msg, sizeof(msg) - 1);
            
            if (msg_len > 0) {
                msg[msg_len] = '\0';

                if (strncmp(msg, "22", 2) == 0) {
                    char port_str[256];
                    sscanf(msg + 2, "%s", port_str);
                    int new_port = atoi(port_str);

                    // new socket for transferring the files
                    if ((server_fd = socket(AF_INET, SOCK_STREAM, 0)) < 0) {
                        perror("socket failed");
                        exit(EXIT_FAILURE);
                    }

                    // connect the new socket
                    struct sockaddr_in new_addr;
                    memset(&new_addr, 0, sizeof(new_addr));
                    new_addr.sin_family = AF_INET;
                    new_addr.sin_port = htons(new_port);
                    memcpy(&new_addr.sin_addr.s_addr, server->h_addr, server->h_length);

                    sleep(1);
                    if (connect(server_fd, (struct sockaddr*)&new_addr, sizeof(new_addr)) < 0) {
                        perror("connexion failed");
                        close(client_fd);
                        exit(EXIT_FAILURE);
                    }


                    send(server_fd, file, strlen(file)+1, 0);

                    sleep(1);

                    FILE *f = fopen(file, "rb");
                    if (f == NULL) {
                        perror("open files error");
                        printf("closing connection.\n");
                        close(client_fd);
                        exit(EXIT_FAILURE);
                    } else {
                        char buffer[1024];
                        size_t bytes_read;
                        
                        // read and send the files 
                        while ((bytes_read = fread(buffer, 1, sizeof(buffer), f)) > 0) {
                            send(server_fd, buffer, bytes_read, 0);
                        }
                        fclose(f);
                        printf("end of the transfer.\n");
                    }


                    // close transfor socket
                    shutdown(server_fd, SHUT_WR);
                    
                    sleep(1);

                    close(server_fd);

                    sleep(2);

                    snprintf(msg, sizeof(msg), "13\r\n");
                    send(client_fd, msg, strlen(msg), 0);

                    // read the respons of the server
                    msg_len = read(client_fd, msg, sizeof(msg) - 1);
                    if (msg_len > 0) {
                        msg[msg_len] = '\0';
                    }

                    // ask to closed the client socket
                    snprintf(msg, sizeof(msg), "14\r\n");
                    send(client_fd, msg, strlen(msg), 0);

                    // read the last respons of the server
                    msg_len = read(client_fd, msg, sizeof(msg) - 1);
                    if (msg_len > 0) {
                        msg[msg_len] = '\0';
                        printf("transfert successful : %s \n", msg);
                    }
                }
            }
            
        } else {
            if (strncmp(msg,"50",2) == 0){
                printf("student number or TD unreconize");
                close(client_fd);
                exit(EXIT_FAILURE);
            }
            if (strncmp(msg,"51",2) == 0){
                printf("TP is not available to transfer");
                close(client_fd);
                exit(EXIT_FAILURE);
            }
            if (strncmp(msg,"60",2) == 0){
                printf("command send unreconize or servor error");
                close(client_fd);
                exit(EXIT_FAILURE);
            }
            close(client_fd);
            exit(EXIT_FAILURE);
        }
    }
}