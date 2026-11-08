/**
 * vérification de si un nombre est diviseur d'un autre
 * @author M. Léandre
 */

class EXO2{

	void principal (){
		testEstDiviseur ();
	}
	
	/** 
	 * teste la divisibilité de deux entiers
	*/	 
	void testEstDiviseur (){
		System.out.println ("*** testCasEstDiviseur");
		testCasEstDiviseur (5,4, false);
		testCasEstDiviseur (1,2, true);
		testCasEstDiviseur (2,6, true);
		testCasEstDiviseur (2,6, false);
		testCasEstDiviseur (4,5, true);
	}
	
	/**
	* teste un appel de diviseur
	* @param p le diviseur != 0
	* @param q celui qui est diviser par p
	*/
	void testCasEstDiviseur (int p, int q, boolean rep){
		System.out.print ("estDiviseur (" + p +","+ q + ") \t= " + rep + "\t : ");
		boolean resMét = estDiviseur(p,q);
		if (resMét == rep){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
	}
	
	/** 
	* vérifie si p est diviseur de q avec modulo (ici noter %)
	* @param p diviseur != 0 
	* @param q le nombre qui est diviseur
	* @return si p est diviseur de q avec boolean (true ou false)
	*/ 
	boolean estDiviseur (int p, int q) {
		boolean rep;
		if (q%p==0){
			rep = true;
		}else{
			rep = false;
		}
		return rep;
	}
	
}

