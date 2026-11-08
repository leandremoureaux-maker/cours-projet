/**
 * vérifie si un tableau est ranger dans l'ordre croissant.
 * @author M. Léandre
 */

class EXO4{
	
	void principal (){
		testEstCroissant();
	}
	
	/**
	 * test la méthode estCroissant()
	 */
	void testEstCroissant(){
		System.out.println ("*** testEstCroissant");
		testCasEstCroissant(new int[]{1,2,3,4}, true);
		testCasEstCroissant(new int[]{1,2,1,3}, true);
		testCasEstCroissant(new int[]{1,2,3,4}, false);
		testCasEstCroissant(new int[]{5,76,388,702}, true);
	}
	
	/**
	 * test un appel de la fonction estCroissant
	 * @param b tableau d'entier
	 * @param res vérification de si ce tableau est ranger dans l'ordres croissant
	 */
	void testCasEstCroissant(int[] b, boolean res) {
		System.out.print ("estCroissant (t) \t= " + res + "\t : ");
		boolean resMét = estCroissant(b);
		if (resMét == res ){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
	}
	
	/** 
	 * teste si les valeurs d’un tableau sont triées par ordre croissant 
	 * @param t tableau d’entiers 
	 * @return vrai ssi les valeurs du tableau sont en ordre croissant 
	 */
	boolean estCroissant(int[] t){
		int liste = 0;
		for (int i = 0; i<t.length-1 ; i++){
			if (t[i]<t[i+1]){
				liste++;
			}else{
				i=t.length-1;
			}
		}
		return (liste ==  t.length-1);
	}
}
	

