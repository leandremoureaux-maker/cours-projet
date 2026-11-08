#include <stdio.h>
#include <unistd.h>
#include <sys/types.h>
#include <sys/ipc.h>
#include <sys/msg.h>
#include <sys/wait.h>
#include <stdlib.h>
typedef struct msg_s{
    long mtype;
    int val;
} msg_t;



int main(){
    int id_file = msgget(IPC_PRIVATE, IPC_CREAT | 0666);
    int fils1 = fork();
    if(fils1 == 0){
        for (int i = 0 ; i<10; i++){
            msg_t msg_envoi;
            msg_envoi.mtype = 1;
            msg_envoi.val = rand() % 100 + 1;
            msgsnd(id_file,&msg_envoi,sizeof(int),0);
            sleep(1);
            
        }
        return 0;
        
    }
    if(fils1 > 0){
        int fils2 = fork();
        if (fils2 == 0){
            for (int i = 0 ; i<10; i++){
                msg_t msg_recu;
                int  rcv = msgrcv(id_file, &msg_recu, sizeof(int), 1, 0);
                printf("Reçu : %d, Carré : %d\n", msg_recu.val, msg_recu.val * msg_recu.val);
                
            }
            return 0;
        }
        wait(NULL);
        wait(NULL);
        msgctl(id_file, IPC_RMID, NULL);
    }





    
}