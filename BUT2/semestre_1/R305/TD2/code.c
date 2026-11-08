#include <stdlib.h> // N’oubliez pas d’inclure la librairie de gestion de memoire
#include <stdio.h>


int main(){
    // Allocation de 1 char
    // Espace de 1 octet
    // char *c = (char*) malloc(sizeof(char));

    // Allocation de 1 int
    // Espace de 4 octets
    // int *i = (int*) malloc(sizeof(int));


    // Allocation de 2 doubles
    // Espace de 2 fois 8 octets --> 16 octets
    // Creation d’un tableau de doubles de taille 2
    // double *d = (double*) malloc(sizeof(double) * 2 );

    // Nous n’avons pas besoin de liberer b de notre 1er exemple
    // car b pointe vers a, une variable alloue par le systeme,
    // et qui sera donc libere par le systeme

    // Si plusieurs pointeurs pointent vers le meme espace memoire,
    // seulement un d’entre eux a besoin d’etre libere
    // int *e = (int*) malloc(sizeof(int));
    // int *f = e;


    char *Tab = (char*) malloc(sizeof(char) * 11 );
    // supposons que pointeur char = c et pointeur int = i
    // *c='U';
    // printf("c --> %c\n", *c);
    // for (*i = 0; *i < 12; (*i)++ ){
    // Tab[*i] = *c;
    
    // printf("i --> %d\n", *i);
    // // printf("Tab --> %s\n", Tab);
    // printf("Tab[i] --> %c\n", Tab[*i]);
    // }

    // creation d’une variable
    int i;

    // Lire une valeur numerique de type int sur stdio
    // et l’affecter a i
    scanf("%d", &i);

    // Afficher la valeur
    printf("i = %d\n", i);


    // int a = 100;
    // int *b;
    // b = &a;
    // printf("a avant -> %d\n",a);
    // *b=20;
    // printf("a après -> %d\n",a);

    // free(c);
    // free(i);
    // free(d);
    // free(f);
    // e = NULL; // effacer la reference pour se proteger

    
}