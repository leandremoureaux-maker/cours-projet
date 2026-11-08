/**
* fait soustraire le nombre le plus petit au plus grand avec while.
* 
* @author M. Leandre
*/
class EXO2 {
	void principal() {
		
		int val1;
		int val2;
		
		val1 = SimpleInput.getInt ("Première valeur : ");
		val2 = SimpleInput.getInt ("Deuxième valeur : ");
		
		while (val1 != val2) {
			
			if (val1 > val2) {
				
				val1 = val1 - val2;
				
			} else {
				
				val2 = val2 - val1;
				
			}
		}
		
		System.out.println("Le résultat est : " + val1);
		
	}
}
