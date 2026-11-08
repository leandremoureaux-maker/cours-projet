/**
 * compte combien de fois un caractère est présent dans une suite de caractère
 * @author M. Léandre
 */

class EXO5{
	
	void principal (){
		testNB0cc();
	}
	
	/**
	 * test la méthode NB0cc()
	 */
	void testNB0cc(){
		testCasNB0CC("aza",'a',2);
		testCasNB0CC("aza",'a',4);
		testCasNB0CC("j'ai pris du temps sur ce tp",'s',3);
		testCasNB0CC("mais j'ai appris des choses",'s',3);
	}
	
	/**
	 * 
	 * @param chaine Chaine de caractère 
	 * @param car Caractere a rechercher 
	 * @param vérification le nombre trouver avec NB0cc() 
	 */
	void testCasNB0CC(String chaine,char b, int res) {
		System.out.print ("est présent dans la chaine de caractère (" + b + ") \t= " + res + "\t : ");
		int resMét = NB0cc(chaine,b);
		if (resMét == res ){
			System.out.println ("OK");
		} else {
			System.err.println ("ERREUR");
		}
	}
	
	/** 
	 * cherche combien de fois un caractère est présent dans une chaîne de caractères 
	 * @param chaine Chaine de caractère 
	 * @param car Caractere a rechercher 
	 * @return nombre d’occurences de car dans chaine 
	 */
	int NB0cc(String chaine, char c){
		int a = 0;
		for (int i = 0; i<chaine.length(); i++) {
			if (chaine.charAt(i) == c){
				a++;
			}
		}
		return a;
	}
}
	

