#include <stdio.h>
#include <stdlib.h>

int main(){
    char *filename = "girafe.txt";
    char *mode = "r";
    FILE *GIRAFE = fopen(filename,mode);

    if (!GIRAFE){
        fprintf(stdout,"%s\n", "ya pas de girafe...");
        exit(1);
    }else{
        int size = 1024;
        char *t = malloc(size);
        char * truc  = fgets(t, size, GIRAFE);
        fprintf(stdout,"%s\n\nmoi j'adore\n",truc);
    }
    
}