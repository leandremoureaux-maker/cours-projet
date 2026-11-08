#include <stdio.h>
#include <unistd.h>
#include <pthread.h>
#include <stdint.h>
#include "queue.h"
#include "dishes.h"
#include <stdbool.h>
#include <string.h>
#include <sys/prctl.h>

extern volatile bool resto_open;
extern queue_t *ma_file; 

void* thread_consommateur(void* arg) {
    int id = (int)(intptr_t)arg;

    char nom_tache[32];
    snprintf(nom_tache, sizeof(nom_tache), "Cuisinier_%d", id);
    prctl(PR_SET_NAME, (unsigned long)nom_tache);
    while (1) {
        dish_t *valRec = (dish_t*)queue_wait_poll(ma_file);
        if (valRec == (dish_t*)-1) {
            break; 
        }

        if (valRec != NULL) {
            int Tplat = dish_get_cook_duration(valRec);
            char * Nplats = dish_to_str(valRec);
            fprintf(stderr, "[%s] Je prépare : (%s) et cela prend : (%d)s\n", nom_tache, Nplats, Tplat);
            sleep(Tplat);
            fprintf(stderr, "[%s] Plat préparé : (%s) fini\n", nom_tache, Nplats);
        }
    }
    
    return NULL;
}