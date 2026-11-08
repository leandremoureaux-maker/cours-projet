 class EXO4{
	 
	void principal(){
		testEstSousChaine();
		
	}
	
	/**
	 * test de la fonction testCasEstSousChaine.
	 */
	void testEstSousChaine (){
		System.out.print("***testEstSousChaine***");
		testCasEstSousChaine("ses","abcdsesdef",true);
		testCasEstSousChaine("ses","je n'aimais pas la ses au lycée.",true);
		testCasEstSousChaine("ses","l'info c'est bien.",true);
	}	
	
	/**
	 * test cas de la fonction estSousChaine
	 * @param mot chaîne de caractères 
	 * @param phrase chaîne de carectères 
	 * @param res vérification
	 */
	void testCasEstSousChaine(String mot,String chaine, boolean res) {
		System.out.print ("\nla chainse de caractère : "+ mot +" est présente dans la chaine de caracètre : "+ chaine +" = "+res+" : ");
		boolean restemp = estSousChaine(mot,chaine);
		if (restemp == res ){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
	}
	
	/** 
	 * teste si une chaîne est une sous-chaîne d’une autre 
	 * @param mot chaîne de caractères 
	 * @param phrase chaîne de carectères 
	 * @return vrai ssi mot est présent dans phrase 
	 */ 
	boolean estSousChaine(String mot, String phrase) {
		for (int i = 0; i <= phrase.length() - mot.length(); i++) {
			int verif = 0;
			for (int j = 0; j < mot.length(); j++) {
				if (phrase.charAt(i + j) == mot.charAt(j)) {
					verif++;
				}
			}
			if (verif == mot.length()) {
				return true;
			}
		}
		return false;
	}
}

