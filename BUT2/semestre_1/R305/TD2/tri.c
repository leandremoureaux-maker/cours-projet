/*
 * Application de tri de tableau.
 * L'utilisateur choisit la taille utile du tableau, execute l'algorithme
 * implémenté, puis affiche le temps d'execution totale.
 */
 
/**
 * @author //MOUREAUX: Ajouter nom
 */

// -----------------------------------------
// System includes
// -----------------------------------------
#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>
#include <time.h>

// -----------------------------------------
// Function definitions
// -----------------------------------------
int getSize(void);
int* createTable(int);
void printTable(int*, int);
bool isSorted(int*, int);
void bubbleSort(int*, int);
void destroyTable(int*);
int main(void);

/**
 * @brief Requests the table size from the user
 *
 * Dans cette fonction, vous allez ecrire l'intéraction avec l'utilisateur
 * pour récuperer le nombre de valeurs que vous souhaitez trier.
 * Vous implémenterai également un mécanisme de protection, pour vérifier
 * que :
 * - La valeur est un bien un nombre
 * - La valeur est positif, > 1, <= 1 000 000
 * 
 * Toute erreur rencontré resulte avec un message affiché sur la stderr,
 * et le programme termine immédiatement avec la valeur 1
 * 
 * @return	The table size
 */
int getSize(void)
{
	int var;
	while(true){
		char s[10];
		printf("Entrez une taille de tableau : ");
		fgets(s,10,stdin);

		sscanf(s,"%d",&var);
		if (var < 1){
			printf("tableau ne peux pas être <1 (%d)\n",var);
		}else if (var >= 100001) {
			printf("tableau trop haut (%d)\n",var);
		}else{
			return var;
		}
	}
}

/**
 * @brief Create the table to sort
 *
 * Dans cette fonction, vous allez allouer l'espace mémoire nécessaire
 * correspondant au nombre d'élements précédamment entrée. Vous remplierai
 * également le tableau de valeurs aléatoires.
 * N'oubliez pas d'ajouter une protection contre le manque d'espace mémoire
 * via la commande malloc (consulter la documentation si besoin)
 * 
 * @param	size 	The number of elements in the table
 * @return			The pointer to the table 
 */
int* createTable(int size)
{
	srand(time(NULL));
	int *tab = (int*) malloc(sizeof(int) * size);
	for (int i= 0; i<size;i++){
		tab[i] = rand() % 1000;
	}
	return tab;
}

/**
 * @brief Print the table contents to stdout
 * 
 * @param	Tab		The table to print
 * @param	size	The number of elements in the table
 */
void printTable(int *Tab, int size)
{
	printf("[");
	for (int i= 0; i<size;i++){
		printf("%d",Tab[i]);
		printf("|");
	}
	printf("]");
}

/**
 * @brief Check if the provided table is sorted from smallest to largest
 * 
 * Dans cette fonction, vous implémenterai une vérification de la contenue
 * du tableau pour vérifier qu'il est completement trié dans l'ordre croissant
 *
 * @param	Tab		Pointer to the table to check 
 * @param	size	Number of values in the table 
 * @return 	true	If the table is sorted 	
 * @return 	false 	If the table is not sorted
 */
bool isSorted(int *Tab, int size)
{
	bool sorted = true;
	for(int i = 0; i<size-1;i++){
		if (Tab[i] > Tab[i+1]){
			sorted = false;
		}
	}
	return sorted;
}

/**
 * @brief Bubble sort algorithm
 *
 * Dans cette fonction, vous implémenterai l'algorithme de tri "bubble sort", ou
 * "tri a bulles". Le principe est de parcourir le tableau, et de vérifier que la
 * valeur a l'emplacement i est plus petite que la valeur a l'emplacement i + 1.
 * Si la valeur a i est plus grande, alors les valeurs sont simplement échangés,
 * et on continue de parcourir le tableau
 * 
 * @param	Tab		Table to sort
 * @param	size	Number of elements in the table
 */
void bubbleSort(int *Tab, int size)
{
	int tmp;
		for(int i = 0; i<size-1;i++){
			if (Tab[i]>Tab[i+1]){
				tmp = Tab[i];
				Tab[i] = Tab[i+1];
				Tab[i+1] = tmp; 
			}
		}
}

/**
 * @brief Free the allocated table memory
 * 
 * Dans cette fonction, vous liberez l'espace que vous avez alloué
 * au tableau contenant les valeurs a trier
 *
 * @param	Tab		Pointer to the table to free
 */
void destroyTable(int *Tab)
{
	free(Tab);
}

/**
 * @brief Main function
 * 
 * @return	Testament status
 */
int main(void)
{
	int size;
	int *Tab;
	clock_t clockStart, clockEnd;
	double totalTime;
	
	// Récuperer taille demandé par utilisateur
	size = getSize();
	
	// Créer le tableau et l'initialiser avec des valeurs aléatoires
	Tab = createTable(size);
	
	// Pour le debug, si le tableau est petit, afficher le contenu
	if (size <= 50)
	{
		printTable(Tab, size);
	}
	
	// Stocker l'heure de début
	clockStart = clock();
	
	// Boucle de tri
	// Tant que le tableau n'est pas trié, lancer l'algorithme
	while(!isSorted(Tab, size))
	{
		bubbleSort(Tab, size);
	}
	
	// Stocker l'heure de fin
	clockEnd = clock();
	fprintf(stdout, "Start --> %f\n", (double) clockStart);
	totalTime = ((double) (clockEnd - clockStart)) / CLOCKS_PER_SEC;
	
	// Pour le debug, si le tableau est petit, afficher le contenu trié
	if (size <= 50)
	{
		printTable(Tab, size);
	}
	
	fprintf(stdout, "Temps de tri : %0.0000f secondes\n", totalTime);
	
	// Terminer par détruire la mémoire
	destroyTable(Tab);
}
