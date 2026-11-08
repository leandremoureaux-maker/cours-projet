// #include <csignal>
#include <stdbool.h>
#include <stdio.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/ipc.h>
#include <sys/msg.h>
#include <sys/wait.h>
#include <sys/shm.h>
#include <sys/prctl.h>
#include <stdlib.h>

typedef struct msg_s{
    long mtype;
    int val;
} msg_t;

static bool *shm;

void signalhandler(int sig){
    if (sig == SIGINT){
        *shm = false; 
    }else{
        perror("wrong signal");
    }
}

int main(){
    int id_file = msgget(IPC_PRIVATE, IPC_CREAT | 0666);

    int shmid = shmget(IPC_PRIVATE, sizeof(bool), 0666 | IPC_CREAT);
    if (shmid == -1) {
        perror("Erreur shmget");
        exit(1);
    }
    shm = (bool*)shmat(shmid, 0, 0);
    if (shm == (void*)-1) {
        perror("Erreur shmat");
        exit(1);
    }

    *shm = true;

    char *name = "fils1";
    prctl(PR_SET_NAME, (unsigned long) name);

    // fils 1 
    int fils1 = fork();
    if(fils1 == 0){
        while (*shm == true){
            msg_t msg_envoi;
            msg_envoi.mtype = 1;
            msg_envoi.val = rand() % 100 + 1;
            msgsnd(id_file, &msg_envoi, sizeof(int), 0);
            sleep(1); // 1 seconde d'écart entre chaque valeur[cite: 1]
        }
        
        exit(0);           
    }

    // père
    if(fils1 > 0){
        signal(SIGINT, signalhandler);

        // fils 2
        int fils2 = fork();
        if (fils2 == 0){
            while (*shm == true){
                msg_t msg_recu;
                int rcv = msgrcv(id_file, &msg_recu, sizeof(int), 1, 0);
                
                if (rcv != -1) {
                    printf("Consommateur -> Reçu : %d | Carré : %d\n", msg_recu.val, msg_recu.val * msg_recu.val);
                }
            }
            
            exit(0);
        }
    }

    wait(NULL);
    wait(NULL);
    

    msgctl(id_file, IPC_RMID, NULL);
    shmdt(shm);
    shmctl(shmid, IPC_RMID, NULL);

    
    return 0;
}