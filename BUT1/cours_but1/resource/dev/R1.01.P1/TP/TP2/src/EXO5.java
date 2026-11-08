/**
 * ce programme donne une valeur 'aléatoire' a i et ce programme nous la fait devinez.
 * 
 * @author M. Leandre
 */
 class EXO5 {
	 
	 void principal(){
		 int i = (int) (Math.random() * 100);
		 int valj;
		 
		 valj = SimpleInput.getInt("deviner le nombre choisi par l'ordinateur: ");
		 while (i!=valj){
			if (valj>i){
				System.out.println("Trop grand !");
				valj = SimpleInput.getInt("choisissez un autre nombres: ");
			}
			if (valj<i){
				System.out.println("Trop petit !");
				valj = SimpleInput.getInt("choisissez un autre nombres: ");
			}
		}
		System.out.println("vous avez trouvez, bravo !");
	}
}
 
