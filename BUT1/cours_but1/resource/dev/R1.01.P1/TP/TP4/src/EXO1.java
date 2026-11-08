/**
 * calcul de combinaison
 * @author M. Léandre
 */

class EXO1{

	void principal (){
		testFactorielle ();
		testCombinaison ();
	}
	/**
	* Teste la méthode factorielle()
	*/
	void testFactorielle () {
		System.out.println ();
		System.out.println ("*** testFactorielle()");
		testCasFactorielle (5, 120);
		testCasFactorielle (0, 1);
		testCasFactorielle (1, 1);
		testCasFactorielle (2, 2);
	}
	/**
	* Teste la méthode combinaison()
	*/
	void testCombinaison (){
		System.out.println ("*** testCasCombinaison()");
		testCasCombinaison (5,2 , 10);
		testCasCombinaison (7,3 , 35);
		testCasCombinaison (4,2 , 6);
		testCasCombinaison (8,6 , 28);
	}	
	
	/**
	 * @param n 1ère valeur de la combinaison à calculer
	 * @param k 2ème valeur de la combinaison a calculer
	 * @param result resultat attendu
	 */
	 void testCasCombinaison (int n, int k, int result) {
		// Affichage
		System.out.print ("combinaison (" + n +","+ k + ") \t= " + result + "\t : ");	
		// Appel
		int resExec = combinaison(n,k);
		// Verification
		if (resExec == result){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
	}
	
	/**
	* teste un appel de factorielle
	* @param n valeur de la factorielle à calculer
	* @param result resultat attendu
	*/
	void testCasFactorielle (int n, int result) {
		// Affichage
		System.out.print ("factorielle (" + n + ") \t= " + result + "\t : ");	
		// Appel
		int resExec = factorielle(n);
		// Verification
		if (resExec == result){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
	}

	/** 
	* calcul de la factorielle du paramètre 
	* @param n valeur de la factorielle à calculer, n>=0 
	* @return factorielle de n 
	*/ 
	int factorielle (int n){
		int total = 1;
		for(int i=1;i<=n;i++){
			total=total*i;
		}
		return total;
	}

	/**
	* calcul de la combinaison k parmi n
	* @param n cardinalité de l’ensemble 
	* @param k nombre d’éléments dans n avec 0<=k<=n 
	* @return nombre de combinaisons de k parmi n 
	*/
	int combinaison(int n, int k){
		return factorielle (n) / (factorielle(k)*factorielle(n-k));
	}

}

