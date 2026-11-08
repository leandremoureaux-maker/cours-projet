/**
* Compte le nombre de jours entre deux dates
* @author Stagiaire LN
*/
class ADebugger {
		void principal () {
			System.out.println(nbj(25,10,2006,15,11,2025));
			System.out.println(nbj(15,10,2006,25,10,2006));
			System.out.println(nbj(28,06,2006,25,10,2006));
			System.out.println(nbj(25,10,2006,15,10,2025));
		}
		/**
		 * cette fonction vérifie si l'année est bissextile
		 * @param annee
		 * @return return une année bissextyle
		 */
		boolean bsx (int annee){
			return (annee%4 == 0 && annee%100 !=0)||(annee%400 == 0);
			
		}
			
		/**
		 * cette valeur vérifie le nombre de jour dans une année et dans une année bissextiles
		 * @param a anée
		 * @return nb nombre de jour dans une anée
		 */
		int nbja (int a){
			int nb = 0;
			
			if (bsx(a)){
				nb = 366;
				
			}else{
				nb = 365;
				
			}
			
			return nb;
		}
		
	/**
	 * vériefie le nombre de jour dans chaqe mois et vérifie si l'année est bissextiles
	 * @param a mois 
	 * @param b année
	 * @return nb nombre de jour danns un mois
	 */
	int nbjm (int a, int b){
		int nb = 0;
		
		if (a == 2){
			if (bsx(b)){
				nb = 29;
				
			}else{
				nb = 28;
				
			}
			
		}else if(a <= 7){
			nb = 30 + a%2;
			
		}else{
			nb = 31 - a%2;
			
		}
		
		return nb;
	}
	
	
	/**
	 * calcul le nombre de jour depuis l'année choisi
	 * @param a jour de naissance
	 * @param b mois de naissance
	 * @param c année de naissances
	 * @param d jour actuelle
	 * @param e mois actuelle
	 * @param f année actuelle
	 * @return nb resultat du calcul entre le jour de votre naissance et le jour actuelle
	 */
	int nbj (int j1, int m1, int a1, int j2, int m2, int a2){
		int nb = 0;
		int i = a1+1;
		
		
		while (i < a2) { // #1 compte le nombre de jour dans les année complète entre a1 et a2
			nb += nbja (i);
			i = i + 1;
			
		}
		i = m1 + 1;
		if (a1==a2){
			while (i <= 12) { // #2 compte le nombre de jour dans les mois complet entre m1 et décembre de la même année
				nb += nbjm (i,a1);
				i++;
				
			}
			i = 1;
			while (i < m2) { //
				nb += nbjm (i,a2);
				i++;
			}
		}
		
		nb += nbjm (m1,a1)-j1; // #2 nb jours dans m1-j1
		nb += j2 ; // j2
		if (a1==a2){
			if(bsx(a1)){
				nb-=366;
			}else{
				nb-=365;
			}
		}
		
		return nb;
		
	}
	
}
