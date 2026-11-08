/**
 * demande a l'utilisateur une suite de nombre et les affiches le programme ce termine quand -1 est rentrer (avec une boucle while).
 * 
 * @author M. leandre
 */

class EXO1{
	void principal () {
		int nb=0;
		int i=0;
		
		nb = SimpleInput.getInt ("quelle nombre veux tu ajouer a la liste :");
		System.out.println("la liste:"+nb);
		while (nb!=-1) {
			i=i+1;
			nb = SimpleInput.getInt ("");
			System.out.println("voici le "+i+"ème nombre de la liste: "+nb);
		}
		System.out.println("Fin du programme");
	}
}
