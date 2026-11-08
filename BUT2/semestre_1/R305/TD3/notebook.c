#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>
#include <string.h>

int main(int argc, const char *argv[]) {

    if (argc == 3) {

        if (strcmp(argv[1], "text") == 0 || strcmp(argv[1], "bin") == 0) {
            const char *filename = argv[2];
            char *mode;
            
            if (strcmp(argv[1], "text") == 0) {
                mode = "a+";
            } else {
                mode = "ab+";
            }
            
            FILE *fichier = fopen(filename, mode);
            int size = 1024;
            char *t = malloc(size);
            
            if (strcmp(argv[1], "text") == 0) {
                while (fgets(t, size, fichier) != NULL) {
                    fprintf(stdout, "%s", t); 
                }
            } else {
                size_t bytes_read;
                while ((bytes_read = fread(t, 1, size, fichier)) > 0) {
                    for (size_t i = 0; i < bytes_read; i++) {
                        
                        fprintf(stdout, "%02X ", (unsigned char)t[i]);
                        
                        if ((i + 1) % 16 == 0) {
                            fprintf(stdout, "\n");
                        }
                    }
                }
                fprintf(stdout, "\n");
            }
            free(t);

            while (true) {
                char *RAM = (char*) malloc(sizeof(char) * size);


                if (fgets(RAM, size, stdin) == NULL) {
                    fprintf(stdout, "\nla sauvegarde du fichier est en cours...\n");
                    free(RAM);
                    break; 
                }
                
                fputs(RAM, fichier);
                free(RAM);
            }
            

            fclose(fichier);

        /*
            programmation déffensive 
        */
        } else {
            fprintf(stdout, "%s\n", "type doit être <bin> ou <text>");
            exit(2);
        }
    /*
        programmation déffensive 
    */
    } else {
        fprintf(stdout, "%s\n", "nombre d'argument différent de 2.");
        exit(1);
    }
    
    // AJOUT : Un programme C doit retourner une valeur entière
    return 0;
}