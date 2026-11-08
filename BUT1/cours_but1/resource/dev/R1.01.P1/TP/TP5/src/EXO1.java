
class EXO1{
	 
	void principal (){
		testSontTousDiff();
	}
	/**
	 * vérifie si deux tableaux n’ont aucune valeur commune 
	 * @param tab1 premier tableau * @param tab2 deuxième tableau 
	 * @return vrai si les tableaux tab1 et tab2 n’ont aucune valeur commune, faux sinon 
	 */
	boolean sontTousDiff (int[] tab1, int[] tab2){
		boolean diff = true;
		int h;
		for(int i = 0; i<tab1.length-1; i++){
			for(int j = 0; j<tab2.length-1; j++){
				if (tab1[i]==tab2[j]){
					i=tab1.length-1;
					j=tab2.length-1;
					diff = false;
				}
			}
		}
			return diff;
	}
	
	/**
	 * vérifie testCasSontTousDiff
	 */
	void testSontTousDiff(){
		testCasSontTousDiff(new int[] {1,2,3}, new int[]{1,3,10},false);
		testCasSontTousDiff(new int[] {1,2,3}, new int[]{1,2,3},false);
		testCasSontTousDiff(new int[] {1,2,3}, new int[]{1,2,3},true);
	}
	
	/**
	 * vérifie la Méthode sontTousDiff
	 * @param tab1 premier tableau 
	 * @param tab2 2ème tableau 
	 * @param diff vérification de la différence que renvoie sontTousDiff
	 */
	void testCasSontTousDiff(int[]tab1,int[]tab2, boolean diff){
		System.out.print("sont tous diff (");
		displayTab(tab1);
		System.out.print(", ");
		displayTab(tab2);
		System.out.print(") = "+diff+": ");
		boolean res = sontTousDiff(tab1,tab2);
		if (res == diff ){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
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
