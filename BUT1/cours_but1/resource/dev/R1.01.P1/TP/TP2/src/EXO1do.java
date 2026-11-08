/**
 * demande a l'utilisateur une suite de nombre et les affiches le programme ce termine quand -1 est rentrer (avec une boucle do while).
 * 
 * @author M. leandre
 */

class EXO1do{
	void principal () {
		int nb=0;
		int i=0;
		do{
			nb = SimpleInput.getInt ("quelle nombre veux tu ajouer a la liste :");
			i=i+1;
			System.out.println("voici le "+ i +"ème nombre de la liste: "+nb);
		}while(nb!=-1);
		System.out.println("Fin du programme");
	}
}
