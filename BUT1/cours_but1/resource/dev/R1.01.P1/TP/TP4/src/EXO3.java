/**
 * calcul de combinaison
 * @author M. Léandre
 */

class EXO3{

	void principal (){
		testEstParfait();
		System.out.println(" ");
		System.out.println("//question 3: ");
		QuatreNbParfaits();
	}
	
	/**
	 * test la perfectabilité d'un nombre
	 */
	void testEstParfait(){
		System.out.println ("*** testEstParfait");
		testCasEstParfait(7,true);
		testCasEstParfait(6,true);
		testCasEstParfait(8128,true);
		
	}
	/**
	 * test d'un appel de la fonction estParfait() 
	 * @param b nombre choisi a tester
	 * @param res test du return de la fonction estParfait()
	 */
	void testCasEstParfait (int b, boolean res){
		System.out.print ("estparfait (" + b + ") \t= " + res + "\t : ");
		boolean resMét = estParfait(b);
		if (resMét == res ){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
	}
	
	/** 
	 * vérifie si un nombre est parfait 
	 * @param a entier positif 
	 * @return vrai ssi a est un nombre parfait 
	 */ 
	boolean estParfait (int a){
		int rep = 0;
		int p = 1;
		while(p<a){
			if (a%p==0){
				rep = rep+p;
			}
			p++;
		}
		return (rep == a);
	}
	
	/**
	 * Affiche les quatre premiers nombres parfaits
	 */
	void QuatreNbParfaits(){
		int j = 0;
		for (int i=1; i<=8128 ; i++){
			boolean nbParfait = estParfait(i);
			if (nbParfait == true){
				j++;
				System.out.println("voici le "+j+" nombres parait: "+ i);
			}
		}
	}
}
	

