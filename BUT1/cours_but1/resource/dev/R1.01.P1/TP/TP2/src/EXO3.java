/**
 * demande a l'utilisateur un nombre en continue. le program s'arrete si le nombre saisie est plus petit que le nombre précédement saisie.
 * 
 * @author M. Leandre
 */
 
class EXO3 {
	void principal(){
		int val1;
		int temp= -1;
		int i=1;
		
		val1 = SimpleInput.getInt("quelle valeurs choisi tu: ");
		System.out.println("valeur "+i+"ère: "+val1);
		while (temp<val1){
			i=i+1;
			temp=val1;
			val1 = SimpleInput.getInt("quelle valeurs choisi tu:");
			System.out.println("valeur "+i+"ème "+val1);
		}
		System.out.println("Fin de programm");
	}
}
