/**
* fait soustraire le nombre le plus petit au plus grand en prenant un nombre uniquement positife et différent de 0 (avec do while).
* 
* @author M. Leandre
* 
*/
class EXO2p2do {
	void principal() {
		
		int val1=0;
		int val2=0;
		
		do{
			if (val1<=0 && val2<=0){
				val1 = SimpleInput.getInt ("Première valeur : ");
			}
			if (val1>0){
				val2 = SimpleInput.getInt ("Deuxième valeur : ");
			}
		}		
		while (val1<=0 || val2<=0);
		
		do{
			if (val1 > val2) {
				
				val1 = val1 - val2;
				
			} else {
				
				val2 = val2 - val1;
			}
		}
		while (val1 != val2);
		System.out.println("Le résultat est : " + val1);
		
	}
}
