#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <pthread.h>
#include <signal.h>
#include <stdint.h>
#include "queue.h"
#include "dishes.h"
#include <stdbool.h>
#include <stdlib.h>
#include <string.h>

/*
Q6:
    - comme le (restaurant) producteur donne une commande toutes les secondes le surplus de commande par rapport 
        au nombre de consommateur (cuisinier)est possible si on met un nombre de cuisinier trop bas et inversement trop de cuisinier
        fait qu'il attendrons trop longtemps une prochainnes commande.
    - 20 serais le meilleur nombre car on aurais toujours des cuisiniers de disponible pour une file de 10
*/

volatile bool resto_open = true;
queue_t *ma_file = NULL; 
int nb_cuisinier = 0;

void signalhandler(int sig) {
    if (sig == SIGINT) {
        resto_open = false;
        printf("\nHeure de fermeture: fin de service, on termine les commandes en cours...\n");
    }
}

void* thread_producteur(void* arg) {
    queue_t *file = (queue_t*) arg; 

    while (resto_open) {
        void *val = (void*)dish_get_random_dish();
        queue_wait_add(file, val);
        sleep(1); 
    }
    for (int i = 0; i < nb_cuisinier; i++) {
        queue_wait_add(file, (void*)-1);
    }
    
    return NULL; 
}

void* thread_consommateur(void* arg);

int main(int argc, const char *argv[]) {
    if (argc != 2){
        printf("vousdevez mettre un argument.\n");
    }else{
        nb_cuisinier = atoi(argv[1]);
        /*
            initialisation de la queue
        */
        ma_file = queue_new(10);
        if (ma_file == NULL) {
            return 1;
        }

        signal(SIGINT, signalhandler);

        pthread_t prod;
        pthread_create(&prod, NULL, thread_producteur, ma_file);
        
        pthread_t *cons = malloc(nb_cuisinier * sizeof(pthread_t));
        for (int i = 0; i < nb_cuisinier; i++) {
            pthread_create(&cons[i], NULL, thread_consommateur, (void*)(intptr_t)(i + 1));
        }
        
        pthread_join(prod, NULL);
        for (int i = 0; i < nb_cuisinier; i++) {
            pthread_join(cons[i], NULL);
        }

        queue_destroy(ma_file);
        free(cons);
        }
}