#include <sys/socket.h>
#include <netinet/in.h>
#include <stdlib.h>
#include <stdio.h>
#include <arpa/inet.h>
#include <unistd.h>
#include <string.h>


int main(int argc, char *argv[]){
    char* ip = argv[1];
    int port = atoi(argv[2]);
    int client_fd;

    // create socket
    if ((client_fd = socket(AF_INET,SOCK_STREAM,0))<0){
        perror("socket failed");
        exit(EXIT_FAILURE);
    }


    //prepare the socket address family and port number
    struct sockaddr_in addr;
    addr.sin_family = AF_INET;
    addr.sin_port = htons(port);

    // convert IPv4 and IPv6 addresses from text to binary
    if (inet_pton(AF_INET,ip,&addr.sin_addr)<=0){
        fprintf(stderr, "Invalid address / address not supported\n");
        close(client_fd);
        exit(EXIT_FAILURE);
    }

    //connect to the server
    if (connect(client_fd,(struct sockaddr*) &addr, sizeof(addr))<0){
        perror("connection failed");
        close(client_fd);
        exit(EXIT_FAILURE);
    }

    // send messages from stdin and read response
    char msg[1024];
    int msg_len;
    while(fgets(msg,1023,stdin)){
        send(client_fd,msg,strlen(msg),0);
        msg_len = read(client_fd,msg,1023);
        msg[msg_len] = '\0';
        printf("%s",msg);
    }

    //close the socket
    close(client_fd);
}

