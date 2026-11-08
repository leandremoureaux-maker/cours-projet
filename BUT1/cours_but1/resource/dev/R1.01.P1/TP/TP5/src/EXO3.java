 class EXO3{
	 
	void principal(){
		testCompteDiffVal();
	}
	/**
	 * vérification de testCasCompteDiffVal
	 */
	void testCompteDiffVal(){
		System.out.print("***testCompteDiffVal***");
		int t[]={0, 0, 2, 3, 0, 2, 1, 3, 3, 0};
		int t2[]={245,4545,245,255,8,9};
		testCasCompteDiffVal(t,4);
		testCasCompteDiffVal(t2,5);
		testCasCompteDiffVal(t2,8);
	}
	/**
	 * vérifie la fonction compteDiffVal
	 * @param t[] tableau sur lequel la méthode compteDiffVal va être active
	 * @param res vérification de la fonction
	 */
	void testCasCompteDiffVal(int t[],int res){
		System.out.print("\nce tableau ");
		displayTab(t);
		System.out.print(" possède "+res+" valeurs distincte : ");
		int restemp = compteDiffVal(t);
		if (restemp == res ){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
	}
	
	
	/** 
	 * compte le nombre de valeurs différentes dans un tableau 
	 * @param tab tableau d’entiers 
	 * @return le nombre de valeurs différentes du tableau 
	 */ 
	int compteDiffVal(int[] tab){
		int compteur=0;
		for (int i=0; i<tab.length; i++){
			boolean dejavu = false; 
			for (int j = 0; j < i; j++){
				if (tab[j] == tab[i]){
					dejavu = true; 
				}
			}
			if (!dejavu) {
				compteur++;
			}
		}
    return compteur;
	}
	
	void displayTab(int[] t){
		int i = 0;
		
		System.out.print("{");
		while(i<t.length-1){
			System.out.print(t[i] + ",");
			i=i+1;
		}
		if(t.length !=0){
			System.out.print(t[i]+"}");
		}else{
			System.out.print("}");
		}
	}
}
