/**
 * demande a l'utilisateur une suite de nombre et les affiches le programme ce termine quand -1 est rentrer (avec une boucle while).
 * 
 * @author M. leandre
 */

class EXO1p2{
	void principal () {
		int nb=0;
		int i=0;
		double moy=0;
		
		while (nb!=-1) {
			i=i+1;
			moy=nb+moy;
			nb = SimpleInput.getInt ("qu'elle nombres veux tu ajouter a la liste :");
			if (nb!=-1){
				System.out.println("voici le "+i+"ème nombre de la liste: "+nb);
			}
		}
		if (moy!=0){
			System.out.println("voici la moyenne de votre liste de nombres: "+moy/2);
		}else{
			System.out.println("Fin du programme");
		}
	}
}
