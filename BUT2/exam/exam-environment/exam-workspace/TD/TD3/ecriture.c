#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>

int main(){
    char output[50];
    int size = 256;
    char *RAM = (char*) malloc(sizeof(char) * size);

    fprintf(stdout, "Entrez une phrase : ");
    fflush(stdout);

    fgets(RAM, size, stdin);
    sscanf(RAM, "%s", output);


    char *filename = "girafe2.txt";
    char *mode = "w";
    FILE *GIRAFE = fopen(filename,mode);                                                                                                                                                  
    if (!GIRAFE){
        fprintf(stdout,"%s\n", "ya pas de fichier...");
        exit(1);
    }else{
        char r = fputs(output, GIRAFE);
    }


}