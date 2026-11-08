#include <stdlib.h> // N’oubliez pas d’inclure la librairie de gestion de memoire
#include <stdio.h>

void printRAM(char* RAM, int size){
    fprintf(stderr, "RAM = |");
    for (char* i = RAM; i < RAM + size; i++){
        fprintf(stderr, " %#x |", *i);
    }
    fprintf(stderr, "\n");
}

int main(){
    int age;
    char prenom[50];
    int size = 256;
    char *RAM = (char*) malloc(sizeof(char) * size);

    fprintf(stdout, "Entrez ton prénom : ");
    fflush(stdout);

    fgets(RAM, size, stdin);
    sscanf(RAM, "%s", prenom);

    printRAM(RAM, size);

    fprintf(stdout, "Entrez ton age : ");
    fflush(stdout);

    fgets(RAM, size, stdin);
    sscanf(RAM, "%d", &age);


    printRAM(RAM, size);

    printf("\n\nBonjour %s, vous avez %d ans\n", prenom, age);

}

