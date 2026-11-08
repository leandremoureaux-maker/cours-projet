/**
* JavaDoc : rôle de votre classe (programme), à compléter…
*/
class SimplesTableau {
	
	/**
	* 
	*/
	void principal() {
		// appel des cas de test un par un
		testVerifTab();
		testAfficherTab();
		testTirerAleatoire ();
		testRemplirAleatoire ();
		testEgalite ();
		testCopier ();
		testLeMax(); 
		testInverse();
		testEchange ();
		testMelange();
		tetDecalerGche ();
		testSupprimerUneValeur();
		testInclusion ();
		testRemplirToutesDiff();
	}
	// ################################################################################## Fonctions a tester ##################################################################################
	
	/**
	* vérifie si le tableau a un nombre d'élément correcte ou non et est appellé a chaque fois qu'un tableau doit être varifier, tableau non valide si nbElem n'est pas compatabile avec ça taille
	* @param leTab tableau que l'on vérifier (le tableau doit être différent de null)
	* @param nbElem le nombre d'element que contiendras le tableau, doit vérifier la condition 0 < nbElem <= leTab.length
	* @return vrais si le tableau est valide faux sinon
	*/
	boolean verifTab (int[] leTab, int nbElem){
		boolean rep = false;
		if (leTab != null){
			if(nbElem>0 && nbElem<=leTab.length ){
			rep = true;
			}else{
			System.err.println("verifTab "+"erreur: nb element incorrecte");
			}
		}else{
			System.err.println("verifTab  "+"erreur : tab inexistant");
		}
		return rep;
	}
	
	
	/**
	 * Affiche le contenu des nbElem cases d'un tableau une par une. Tenir compte des cas d'erreurs concernant leTab et nbElem (appel de verifTab).
	 * @param leTab tableau afficher
	 * @param nbElem nombre d'entiers que contien ce même tableau
	 */
	void afficherTab(int[] leTab, int nbElem){
		boolean tabValide = verifTab(leTab,nbElem);
		if (tabValide){
			System.out.print("{");
			for (int i = 0; i < nbElem; i++){
				System.out.print(leTab[i] + ", ");
			}
			
			System.out.println(leTab[nbElem]+"}");
		}
	}
	
	
	/**
	 * Renvoie la copie exacte (clone) du tableau passé en paramètre.
	 * @param tabToCopy le tableau a copier
	 * @param nbElem le nombres d'entiers présents dans le tableau a copier
	 * @return nouveaux tableau qui est la copie du tableau en paramètre
	 */
	int[] copier(int[] tabToCopy, int nbElem) {
		boolean verif = verifTab(tabToCopy, nbElem);
		int [] tabCopy = new int[tabToCopy.length];
		if (verif){
			for (int i = 0 ; i<=tabToCopy.length-1; i++){
				tabCopy[i] = tabToCopy[i];
			}
		}
		return tabCopy;
	}
	
	
	/**
	 * Décale de une case de la droite vers la gauche toutes les cases d'un tableau à partir d'un indice "ind" et jusque nbElem-1
	 * @param leTab le tableau sur lequel la fonction va agire
	 * @param nbElem nb d'entier présent dans le tableau ou la fonction va agire
	 * @param ind l'indice à partir duquel commence le décalage à gauche
	 */
	void decalerGche(int[] leTab, int nbElem, int ind) {
		if(ind >=0 && ind <= nbElem-1){
			int i = ind;
			while (i<nbElem){
				leTab[i] = leTab[i+1];
				i++;
				
			}
		}
	}
	
	
	/**
	 * Echange les contenus des cases du tableau passé en paramètre, cases identifiées par les indices ind1 et ind2. 
	 * Vérifier que les indices ind1 et ind2 sont bien compris entre zéro et (nbElem-1), sinon afficher un message d'erreur.
	 * @param leTab le tableau
	 * @param nbElem nombre d'entier présent dans le tableau
	 * @param ind1 premier numéro d'une des case a échanger
	 * @param ind2 deuxième numéro d'une des cas a échanger
	 */
	void echange (int[] leTab, int nbElem, int ind1, int ind2) {
		if (ind1>=0 && ind1<=nbElem && ind2>=0 && ind2<=nbElem){
			int nombreAEchanger = 0 ;
			nombreAEchanger = leTab[ind1];
			leTab[ind1] = leTab[ind2];
			leTab[ind2] = nombreAEchanger;
		}else{
			System.err.println("echang"+"err : un des indice n'est pas compris entre éro et nbElem-1");
		}
	}
	
	
	/**
	 * Renvoie vrai si les 2 tableaux passés en paramètre sont exactement les mêmes en nombre d'éléments et en contenu (case par case). 
	 * Tenir compte des cas d'erreurs concernant tab1, nbElem1 et tab2, nbElem2 (appel de verifTab 2 fois) et afficher un éventuel message d'erreur (et dans ce cas renvoyer faux).
	 * @param tab1 premier tableau a comparée
	 * @param tab2 deuxième tableau a comparée
	 * @param nbElem1 nombre d'entier présents dans le premier tableau
	 * @param nbElem2 nombre d'entier présents dans le deuxième tableau
	 * @return vrais si c'est une égalité parfaite sinon false
	 */
	boolean egalite (int[] tab1, int[] tab2, int nbElem1, int nbElem2){
		boolean verif1 = verifTab(tab1,nbElem1);
		boolean verif2 = verifTab(tab2,nbElem2);
		boolean verifEgalite = false;
		if (verif1 == true && verif2 == true){
			if (nbElem1 == nbElem2){
				int nombreEgaux = 0;
				for (int i = 0; i<nbElem1; i++){
					if( tab1[i] == tab2[i]){
						nombreEgaux++;
					}
				}
				if (nombreEgaux == nbElem1){
					verifEgalite = true;
				}
			}
			
		}
		return verifEgalite;
	}
	
	
	/**
	 * Renvoie vrai ssi le tableau tab1 est inclus dans tab2. Autrement dit, si tous les éléments de tab1 se retrouvent intégralement dans 
	 * tab2 (y compris les doublons) mais pas nécessairement dans le même ordre. L'utilisation de méthodes déjà écrites est autorisé.
	 * @param tab1 le premier tableau
	 * @param tab2 le deuxième tableau
	 * @param nbElem1 nombre d'entier présent dans tab1
	 * @param nbElem2 nombre d'entier présent dans tab2
	 */
	boolean inclusion(int[] tab1, int[] tab2, int nbElem1, int nbElem2){
		boolean verif1 = verifTab(tab1,nbElem1);
		boolean verif2 = verifTab(tab2,nbElem2);
		boolean verifInclusion = true;
		if (verif1 && verif2){
			for (int i = 0 ; i<=nbElem1 && verifInclusion == true; i++){
				verifInclusion = false;
				for (int j = 0; j<=nbElem2; j++){
					if (tab1[i] == tab2[j]){
						j = nbElem2;
						verifInclusion = true;
					}
				}
			}
		
		}
		return verifInclusion;
	}
	
	
	/**
	 * Renvoie un nouveau tableau qui est l'inverse de celui passé en paramètre. 
	 * @param leTab le tableau
	 * @param nbElem nombre d'entier du tableau
	 * @return le nouveau tableau qui est l'inverse de leTab 
	 */
	int[] inverse(int[] leTab, int nbElem) {
		boolean verif = verifTab(leTab, nbElem);
		int[] tab = new int[nbElem+1];
		if (verif){
			int j = 0;
			for (int i = nbElem; i>=0 ; i--){
				tab[j] = leTab[i];
				j++;
			}
		}else{
			System.err.print("tableau non valide");
		}
		return tab;
	}
	
	
	/**
	 * renvoie le maximum parmis les élement du tableau
	 * @param leTab 
	 * @param nbElem nombre d'élément dans le tableau
	 * @return max renvoie le plus grand chiffre de leTab
	 */
	int leMax (int[] leTab, int nbElem) {
		int max = 0;
		for (int i = 0 ; i<=nbElem ; i++){
			if ( max < leTab[i]){
				max = leTab[i];
			}
		}
		return max;
	}
	
	
	/**
	 * mélange les élement du tableau leTab et les stocks dans un autre tableau en return
	 * @param leTab tableau a mélanger
	 * @param nbElem nombre d'élément du tableau a mélanger
	 * @return tab renvoie le tableau mélanger
	 */
	int[] melange(int[] leTab, int nbElem ){
		boolean verif = verifTab(leTab,nbElem);
		int[] tab = copier(leTab,nbElem+1);
		if (verif){
			int ind1 = 0 ;
			int ind2 = 0 ; 
			for (int i = 0; i<=nbElem ; i++){
				ind1 = tirerAleatoire(0,nbElem+1);
				ind2 = tirerAleatoire(0,nbElem+1);
				echange(tab,nbElem,ind1,ind2);
			}
		}else{
			System.err.println("tableau non valide");
		}
		return tab;
	}
	
	
	/**
	 * remplie de manière alétoire avec Math.random() un tableau
	 * @param leTab tablmeau a remplire
	 * @param nbElem nombre d'élément du tableau a remplire
	 * @param min minimum du Math.random 
	 * @param max maximum du Math.random
	 */
	void remplirAleatoire (int[] leTab, int nbElem, int min, int max){
		for (int i = 0; i <= nbElem ; i++){
			leTab[i] = tirerAleatoire(min,max);
		}
		System.out.println(leTab);
	}
	
	
	/**
	 * demande a la personne qui execute le code de remplire le tableau avec des élément tous différent
	 * @param leTab tableau a remplire
	 * @param nbElem nombre d'élément
	 */
	void remplirToutesDiff (int[] leTab, int nbElem){
		boolean verif = verifTab(leTab,nbElem);
		int valeurPotentiel;
		if(verif){
			for(int i = 0 ; i <= nbElem ; i++){
				 valeurPotentiel = SimpleInput.getInt("valeur a entrer dans le tableaux différente : ");
				 if (leTab[i] == 0){
					 leTab[i] = valeurPotentiel;
				 }
				for (int j = 0; j < i ; j++){
					if (valeurPotentiel == leTab[j]){
						valeurPotentiel = SimpleInput.getInt("valeur a entrer dans le tableaux différente : ");
						j=0;
					}else if (j==i-1 && valeurPotentiel != leTab[j]){
						leTab[i] = valeurPotentiel;
					}
				}
			}
		 }else{
			 System.err.println("le tableau n'est pas valide");
		 }
	}
	
	
	/**
	 * Supprime du tableau la première case rencontrée dont le contenu est égale à "valeur". La case du tableau est supprimée par décalage à gauche des cases du tableau.
	 * @param leTab tableau ou l'on doit supprimer valeur dans le tableau
	 * @param nbElem nombre délément du tableau leTab
	 * @param valeur valeur a supprimer
	 * @return tab renvoie le tableau sans la valeur qui a été supprimer
	 */
	int[] supprimerUneValeur (int[] leTab, int nbElem, int valeur){
		int[] tab = new int[nbElem-1];
		for (int i = 0; i<=nbElem-1 ; i++){
			if (leTab[i] == valeur){
				decalerGche(leTab,nbElem,i);
				
			}
		}
		tab=copier(leTab,nbElem-1);
		return tab;
	}
	
	
	/**
	 * tire aléatoirement un chiffre entre min et max a l'aide de Math.random
	 * @param min chiffre minimum sur lequel Math.random peux tirer
	 * @param max chiffre maximum sur lequel Math.random peux tirer
	 * @return aleatoire renvoie une valeurs aléatoire tirer par Math.random entre min et max
	 */
	int tirerAleatoire(int min, int max){
		int aleatoire ;
		aleatoire = (int) (Math.random()*(max-min));
		return aleatoire;
	}
	
	
	// ################################################################################## Fonctions test cas ##################################################################################
	
	
	/**
	* test des cas de la fonction verifTab et affiche si c'est un cas de test bon ou échouer
	* @param leTab le tableau que la fonction qu'on teste prend en paramètre
	* @param nbElem le nombre d'élément que la fonction qu'on teste prend en paramètre
	* @param result résultat attendue
	*/
	void testCasVerifTab (int[] tab , int nbElem, boolean result){
		boolean resExe = verifTab(tab, nbElem);
		if (resExe == result){
			System.out.println("test OK");
		}else{
			System.err.println("verifTab "+"erreur : test Echoue");
		}
	}
	
	
	/**
	 * test des cas des la fonctions AfficherTab affiche si le tableau s'affiche correctement
	 * @param leTab tableau que la fonction qu'on teste prend en paramètre
	 * @param nbElem nb d'élément que la fonction qu'on teste prend en paramètre
	 */
	void testCasAfficherTab(int[] leTab, int nbElem){
		if (leTab.length-1>0){
			afficherTab(leTab,nbElem);
			System.out.println("affichage tableau valide");
		}else{
			afficherTab(leTab,nbElem);
			System.err.println("afficherTab "+"erreur : affichage tableau non valide");
		}
	}
	
	
	/**
	 * test des cas de la fonctions copier et vérifie si elle le tableau a té copier correctement 
	 * @param tabToCopy tableau a copier mit en pramètre de la fonction qu'on teste
	 * @param nbElem nombre d'élément mit en paramètre de la fonction qu'on teste
	 */
	void testCasCopier (int[] tabToCopy, int nbElem){
		int[] tab = copier(tabToCopy,nbElem);
		int j = 0;
		for (int i = 0; i<= tabToCopy.length-1; i++){
			if(tab[i] == tabToCopy[i]){
				j++;
			}
		}
		if (j == tabToCopy.length){
			System.out.println("tableau bien copié");
		}else{
			System.err.println("copier "+" erreur : tableau mal copié");
		}
	}
	
	
	/**
	 * test des cas de la fonction decalerGche
	 * @param leTab tableau que la fonction prend en paramètre qu'on teste
	 * @param nbElem nb d'élément que la fonction qu'on teste prend en paramètre
	 * @param ind indice a partir duquel on commence le décalage a gauche mis en paramètre de la fonction qu'on teste
	 */
	void testCasDecalerGche (int[] leTab, int nbElem, int ind){
		decalerGche(leTab,nbElem,ind);
		afficherTab(leTab,nbElem);
	}
	
	
	/**
	 * test des cas de la fonction echange
	 * @param leTab tableau que la fonction qu'on teste prend en paramètre
	 * @param nbElem nb d'élément que la fonction qu'on teste prend en paramètre 
	 * @param ind1 indice du premier chiffre a échanger mit en paramètre de la fonction qu'on teste
	 * @param ind2 indice du deuxième chiffre a échanger mit en paramètre de la fonction qu'on teste
	 */
	void testCasEchange (int[] leTab, int nbElem, int ind1, int ind2) {
		afficherTab(leTab,nbElem);
		echange(leTab,nbElem,ind1,ind2);
	}
	
	
	/**
	 * test des cas de la fonction egalite, affiche test ok si la egalite renvoie true et si egalite renvoie false cela affiche une erreur
	 * @param tab1 tableau 1 mit en paramètre de la fonction qu'on teste
	 * @param tab2 tableau 2 mit en paramètre de la fonction qu'on teste
	 * @param nbElem1 nombre d'élément du tableau 1 mit en paramètre de la fonction qu'on teste
	 * @param nbElem2 nombre d'élément du tableau 2 mit en paramètre de la fonction qu'on teste
	 */
	void testCasEgalite (int[] tab1, int[] tab2, int nbElem1, int nbElem2) {
		boolean verifEgalite = egalite (tab1,tab2,nbElem1,nbElem2);
		if (verifEgalite == true ){
			System.out.println("test ok");
		}else{
			System.err.println("egalite "+"erreur : test Echouer");
		}
	}
	
	
	/**
	 * test des cas de la fonctions inclusion affiche test ok si la fonction renvoie ture est inclus et renvoie une erreur si elle renvoie false
	 * @param tab1 tableau 1 mit en paramètre de la fonction 
	 * @param tab2 tableau 2 mit en paramètre de la fonction 
	 * @param nbElem1 nombre d'élément du tableau 1 mit en paramètre de la fonction qu'on teste
	 * @param nbElem2 nombre d'élément du tableau 2 mit en paramètre de la fonction qu'on teste
	 */
	void testCasInclusion(int[] tab1, int[] tab2, int nbElem1, int nbElem2){
		boolean verif = inclusion(tab1,tab2,nbElem1,nbElem2);
		if (verif){
			System.out.println("test ok");
		}else{
			System.err.println("inclusion "+"erreur : test echoue");
		}
	}
	
	
	/**
	 * test des cas de la fonction inverse, vérifie chaque valeur du tableau pour voir si elle est égale aux 
	 * valeur du tableau attendue en paramètre. Affiche test ok si verif (qui vérifie si la fonction est bien inverser) est égale true
	 * c'est donc bien l'inverse et affiche une erreur si verif est égale a false ce qui veux dire que ça n'est pas l'inverse
	 * @param leTab tableau mis en paramètre de la fonction qu'on teste
	 * @param nbElem nombre d'élément mis en paramètre de la fonction qu'on teste
	 * @param estCeInverse tableau attendue donc qu'on compare a ce que renvoie la fonction que l'on teste
	 */
	void testCasInverse (int[] leTab, int nbElem, int[] estCeInverse){
		int[] inverRes = inverse(leTab,nbElem);
		boolean verif = true;
		for (int i = 0; i<nbElem ; i++){
			if ( inverRes[i] != estCeInverse[i]){
				verif = false;
			}
		}
		if(verif){
			System.out.println(" test ok");
		}else{
			System.err.println("inverse "+"erreur : test échouée");
		}
	}
	
	
	/**
	 * test des cas de la fonctions leMax, si la valeur renvoyer par la fonction est égale a estCeLeMax 
	 * alors cela affiche test ok sinon une erreur
	 * @param leTab tableau mis en paramètre de la fonction qu'on teste
	 * @param nbElem nombre d'élément mis en paramètre de la fonction qu'on teste
	 * @param estCeInverse chiffre attendue donc qu'on compare a ce que renvoie la fonction que l'on teste
	 */
	void testCasLeMax(int[] leTab, int nbElem, int estCeLeMax){
		int max = leMax(leTab,nbElem);
		if (max == estCeLeMax){
			System.out.println("test ok");
		}else{
			System.err.println("leMax "+"erreu : test échoué");
		}
	}
	
	
	/**
	 * test des cas de la fonction melange, affiche test ok si tout les chiffres sont mélanger dans le tableau (ici on utilie inclusion pour vérifier ça
	 * @param leTab tableau mit en paramètre de la fonction qu'on test
	 * @param nbElem nombre délément mit en paramètre de la fonction qu'on test
	 */
	void testCasMelange (int[] leTab, int nbElem) {
		int[] tab1 = melange(leTab,nbElem);
		boolean verif = inclusion(tab1,leTab,nbElem,nbElem);
		if (verif){
			System.out.println("test ok");
			afficherTab(tab1,nbElem);
		}else{
			System.err.println("melange "+" erreur : test échouer");
		}
	}
	
	
	/**
	 * test des cas de la fonction remplirAleatoire, verifie si la fonction est bien remplie et affiche test ok si c'est le cas sinon elle affiche une erreur
	 * @param leTab tableau mit en paramètre de la fonction qu'on test
	 * @param nbElem nombre délément mit en paramètre de la fonction qu'on test
	 * @param min nombre min mit en paramètre de la fonction que l'on test
	 * @param max nombre max mit en pramètre del a fonction que l'on test
	 */
	void testCasRemplirAleatoire (int[] leTab, int nbElem, int min, int max){
		int compteur = 0;
		for (int i = 0; i<=nbElem ; i++){
			if ( leTab[i]>= min && leTab[i]<=max){
				compteur++;
			}
		}
		if (compteur == nbElem+1){
			System.out.println("test ok");
		}else{
			System.err.println("remplirAleatoire "+"erreur : test échouer");
		}
	}
	
	
	/**
	 * test des cas de la fonction RemplirToutesDiff, ici elle affiche le tableau avant et après qu'il est été remplie 
	 * @param leTab tableau mit en paramètre de la fonction qu'on test
	 * @param nbElem nombre délément mit en paramètre de la fonction qu'on test
	 */
	void testCasRemplirToutesDiff (int[] leTab, int nbElem){
		System.out.println("tableau avant fonction : ");
		afficherTab(leTab,nbElem);
		remplirToutesDiff(leTab,nbElem);
		System.out.println("tableau après fonction : ");
		afficherTab(leTab,nbElem);
	}
	
	
	/**
	 * test des cas de la fontion supprimerUneValeur, ici on utilise egalite pour voir si 
	 * le tableux renvoyer par la fonction et le tableau attendue sont égaux
	 * @param leTab tableau mit en paramètre de la fonction qu'on test
	 * @param nbElem nombre délément mit en paramètre de la fonction qu'on test
	 * @param valeur valeur a supprimer mit en paramètre de la fonction qu'on test
	 * @param resAttendue tableau attendue après avoir supprimer une valeur avec la fonction
	 */
	void testCasSupprimerUneValeur (int[] leTab, int nbElem, int valeur, int[] resAttendue){
		int[] tab = supprimerUneValeur(leTab,nbElem,valeur);
		boolean verif = egalite(tab,resAttendue,nbElem-1,nbElem-1);
		if (verif){
			System.out.println("test ok");
		}else{
			System.err.println("supprimerUnevaleur "+"erreur : test échouer");
		}
	}
	
	
	/**
	 * test des cas de la fonction tirerAleatoire, ici on vérifie si le chiffre a été choisi de manière aléatoire entre min et max
	 * @param min minimum mit en paramètre de la fonction que l'on test
	 * @param max minimum mit en paramètre de la fonction que l'on test
	 */
	void testCasTirerAleatoire (int min, int max){
		int resAleatoire = tirerAleatoire(min, max);
		if (resAleatoire >= min && resAleatoire <= max){
			System.out.println(resAleatoire);
			System.out.println("test ok");
			
		}else{
			System.err.println("tirerAleatoire "+"erreur : test echoue");
		}
	}
	
	
	// ################################################################################## Fonctions de test ##################################################################################
	
	
	/**
	* test de la méthode verifTab
	*/
	void testVerifTab() {
		System.out.println();
		System.out.println();
		System.out.println("*testVerifTab*");
		System.out.println("cas normal");
		System.out.println("===cas normal: le tableau a une longueure de 6 par exemple");
		int[] tab1 = {1,2,3,4,5,6,7};
		testCasVerifTab(tab1,6,true);
		System.out.println();
		
		System.out.println("===cas limite: un seul élément dans le tableau ");
		int[] tab2 = {1};
		testCasVerifTab(tab2,1,true);
		System.out.println();
		
		System.out.println("cas d'erreur");
		System.out.println("===cas d'erreur: tableau null");
		int[] tab3 = null;
		testCasVerifTab(tab1,0,true);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode afficherTab
	 */
	void testAfficherTab() {
		System.out.println();
		System.out.println();
		System.out.println("*testAfficheTab*");
		System.out.println("cas normal");
		
		System.out.println("===cas normal: le tableau s'affiche");
		int[] tab1 = {1,2,3,4,5,6,7,8,9,10};
		testCasAfficherTab(tab1,tab1.length-1);
		System.out.println();
		
		System.out.println("===cas normal: le tableau s'affiche");
		int[] tab3 = new int[5];
		testCasAfficherTab(tab3,tab3.length-1);
		System.out.println();
		
		System.out.println("cas d'erreur");
		System.out.println("===cas d'erreur: le tableau ne s'affiche pas ");
		int[] tab2 = {1};
		testCasAfficherTab(tab2,tab2.length-1);
		System.out.println();
		
	}
	
	
	/**
	 * test de la méthode copier
	 */
	void testCopier () {
		System.out.println();
		System.out.println();
		System.out.println("*test copie tableau*");
		System.out.println("cas normal");
		System.out.println("===cas normal: le tableau est bien copié");
		int[] tab1 = {1,2,3};
		int[]copieTab = copier(tab1,tab1.length);
		testCasCopier(tab1,tab1.length);
		System.out.println("voici le tableau de base");
		afficherTab(tab1,tab1.length-1);
		System.out.println("voici le tableau de copier");
		afficherTab(copieTab,tab1.length-1);
		System.out.println();
		
		System.out.println("cas limite");
		System.out.println("===cas limite: bien copié mais un seul élément qui ici est 0");
		int[] tab2 = new int[1];
		testCasCopier(tab2,tab2.length);
		copieTab = copier(tab2,tab2.length);
		testCasCopier(tab2,tab2.length);
		System.out.println("voici le tableau de base");
		afficherTab(tab2,tab2.length-1);
		System.out.println("voici le tableau de copier");
		afficherTab(copieTab,tab2.length-1);
		System.out.println();
		System.out.println();
	}
	
	
	/**
	 * test de la méthode degalerGche
	 */
	void tetDecalerGche () {
		System.out.println();
		System.out.println();
		System.out.println("*test decalerGche*");
		System.out.println("cas normal");
		System.out.println("===cas normal: le tableau c'est bien décaler de la droite vers la gauche a partir de l'indice");
		int[] tab1 = {1,2,3,4,5};
		testCasDecalerGche(tab1,tab1.length-1,2);
		System.out.println();
		
		System.out.println("===cas d'erreur: le nombre délément n'est pas le bon");
		int[] tab2 = {1};
		testCasDecalerGche(tab2,tab2.length-1,0);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode echange
	 */
	void testEchange () {
		System.out.println();
		System.out.println();
		System.out.println("*test Echange *");
		System.out.println("cas normal");
		System.out.println("===cas normal :les deux nombres ce sont bien échanger");
		int[] tab1 = {1,2,3,4,5};
		testCasEchange(tab1,tab1.length-1,0,4);
		System.out.println();
		
		System.out.println("cas limite");
		System.out.println("===cas d'erreur : verifTab ne le permet pas");
		int[] tab2 = {1};
		testCasEchange(tab2,tab2.length-1,0,0);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode egalite
	 */
	void testEgalite () {
		System.out.println();
		System.out.println();
		System.out.println("*test Égalité *");
		System.out.println("cas normal");
		System.out.println("===cas normal = les deux tableaux sont bien égaux");
		int[] tab1 = {1,2,3};
		int[] tab2 = {1,2,3};
		testCasEgalite (tab1,tab2,tab1.length,tab2.length);
		System.out.println();
		
		System.out.println("cas d'erreur");
		System.out.println("===cas d'erreur = les deux tableaux sont bien égaux");
		int[] tab3 = {1,2,3};
		int[] tab4 = {1,2,4};
		testCasEgalite (tab3,tab4,tab3.length,tab4.length);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode inclusion
	 */
	void testInclusion () {
		System.out.println();
		System.out.println();
		System.out.println("*test méthode inclusion*");
		System.out.println("cas normal");
		System.out.println("=== cas normal = le tableau 1 est inclus dans le tableau 2");
		int[] tab1 = {1,2,3,4,5};
		int[] tab2 = {1,6,4,3,2,5,7,7,8};
		testCasInclusion(tab1,tab2,tab1.length-1,tab2.length-1);
		System.out.println();
		
		System.out.println("cas limite");
		System.out.println("=== cas limite = ici le tableau 5 est considéré comme inclus car il n'y a pas d'autre valeur que 0 et que dans le tableau 2 il y a u moin une fois 0 ");
		int[] tab5 = new int[5];
		int[] tab6 = {0,4,5,0,5};
		testCasInclusion(tab5,tab6,tab5.length-1,tab6.length-1);
		System.out.println();
		
		System.out.println("cas d'erreur");
		System.out.println("=== cas erreur = le tableau 1 n'est pas inclus dans le tableau 2");
		int[] tab3 = {1,2,3,4,5,9};
		int[] tab4 = {1,6,4,3,2,5,7,7,8};
		testCasInclusion(tab3,tab4,tab3.length-1,tab4.length-1);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode inverse
	 */
	void testInverse () {
		System.out.println();
		System.out.println();
		System.out.println("*test méthode inverse*");
		System.out.println("cas normal:");
		System.out.println("=== cas normal : le tab2 tableau est bien l'inverse de tab1 ");
		int[] tab1 = {1,2,3};
		int[] tab2 = {3,2,1};
		testCasInverse(tab1,tab1.length-1,tab2);
		System.out.println();
		
		System.out.println("cas limite:");
		System.out.println("=== cas limite : ici verifTab ne permet pas mais le test est ok car le tableau ne possède qu'un seul élément");
		int[] tab3 = {0};
		int[] tab4 = {0};
		testCasInverse(tab3,tab3.length-1,tab4);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode leMax
	 */
	void testLeMax() {
		System.out.println();
		System.out.println();
		System.out.println("*test méthode leMax*");
		System.out.println("cas normal");
		System.out.println("===cas normal: ici le maximum est bien 9");
		int[] tab1 = {1,2,3,5,9,1};
		testCasLeMax(tab1,tab1.length-1,9);
		System.out.println();
		
		System.out.println("cas d'erreur");
		System.out.println("===cas d'erreur : ici le nombre attendue n'est pas le bon");
		int[] tab2 = {1,2,3,5,9,8};
		testCasLeMax(tab2,tab2.length-1,3);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode melange
	 */
	void testMelange (){
		System.out.println();
		System.out.println();
		System.out.println("*test méthode melange*");
		System.out.println("cas normal : ");
		System.out.println("=== cas normal : tab1 bien mélanger");
		int[] tab1 = {1,2,3,4,5};
		testCasMelange(tab1,tab1.length-1);
		System.out.println();
		
	}
	
	
	/**
	 * test de la méthode remplirAleatoire
	 */
	void testRemplirAleatoire () {
		System.out.println();
		System.out.println();
		System.out.println("*test Remplire aléatoire*");
		System.out.println("cas normal");
		System.out.println("===test Cas normal = le tablau possède bien des élément entre min et max de manière aléatoire");
		int[] tab1 = new int[5];
		testCasRemplirAleatoire (tab1,tab1.length-1,0,10);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode remplirToutesDiff
	 */
	void testRemplirToutesDiff () {
		System.out.println();
		System.out.println();
		System.out.println("test méthode remplirToutesDiff");
		System.out.println("cas normal");
		System.out.println("=== cas normal : tableau de 5");
		int[] tab1 = new int[5];
		testCasRemplirToutesDiff(tab1,tab1.length-1);
		System.out.println();
	}
	
	/**
	 * test de la méthode supprimerUneValeur
	 */
	void testSupprimerUneValeur () {
		System.out.println();
		System.out.println();
		System.out.println("*test méthode supprimerUneValeur*");
		System.out.println("cas normal :");
		System.out.println("=== cas normal : le tableau a bien supprimer une valeur");
		int[] tab1 = {1,2,3,4,5,6,7,8};
		int[] tab2 = {1,2,3,4,6,7,8};
		testCasSupprimerUneValeur(tab1,tab1.length-1,5,tab2);
		System.out.println();
	}
	
	
	/**
	 * test de la méthode tirerAlearoire
	 */
	void testTirerAleatoire () {
		System.out.println();
		System.out.println();
		System.out.println("*test Tirer Aleatoire*");
		System.out.println("cas normal");
		System.out.println("=== cas normal = chiffre aléatoire entre 0 et 10");
		testCasTirerAleatoire(0,10);
		
	}
}
