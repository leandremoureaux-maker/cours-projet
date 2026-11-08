#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <unistd.h>
#include <pthread.h>
#include <signal.h>
#include <stdint.h>

// mon include
#include "/home/sandyuu/cours/BUT2/semestre_1/R305/TD4/Queue-20260928/queue.h"

volatile bool shm = true;
queue_t *ma_file = NULL; 

void signalhandler(int sig) {
    if (sig == SIGINT) {
        shm = false;
        printf("\nSignal d'arrêt reçu. Fermeture des tâches...\n");
        if (ma_file != NULL) {
            queue_wait_add(ma_file, (void*)(intptr_t)-1);
        }
    }
}

void* thread_producteur(void* arg) {
    queue_t *file = (queue_t*) arg; 

    while (shm) {
        void *val = (void*)(intptr_t)(rand() % 100 + 1);
        queue_wait_add(file, val);
        sleep(1);
    }
    
    return NULL; 
}

void* thread_consommateur(void* arg) {
    queue_t *file = (queue_t*) arg;

    while (shm) {
        void * valRec = queue_wait_poll(file);
        
        if (valRec != NULL) {
            int val = (int)(intptr_t)valRec;
            if (val != -1) {
                int var = val;
                val = val * val;
                fprintf(stdout, "Carré de %d la valeur : %d\n",var, val);
            }
        }
    }
    
    return NULL;
}

int main() {
    srand(time(NULL));

    ma_file = queue_new(10);
    if (ma_file == NULL) {
        return 1;
    }

    signal(SIGINT, signalhandler);
    
    pthread_t prod, cons;

    pthread_create(&prod, NULL, thread_producteur, ma_file);
    pthread_create(&cons, NULL, thread_consommateur, ma_file);

    pthread_join(prod, NULL);
    pthread_join(cons, NULL);
    
    queue_destroy(ma_file);
    printf("Ressources libérées. Fin du programme.\n");

    return 0;
}