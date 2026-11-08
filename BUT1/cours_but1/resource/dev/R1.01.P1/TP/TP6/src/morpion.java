class morpion{
	void principal () { 
		int lg;
		do{
			lg = SimpleInput.getInt("sur un morpion de qu'elle longueur voulez vous jouez : ");
		}while (lg>10);
		char[][] plateau = creerPlateau(lg);
		affichePlateau(plateau); 
		
	}
	
	/** 
	 * Affichage du plateau de Morpion avec les indices de lignes 
	 * et de colonnes 
	 * @param plateau le tableau a afficher 
	 */ 
	void affichePlateau(char[][] plateau){
		System.out.print("  ");
		for (int i = 0 ; i<plateau.length ; i++){
			if(i<plateau.length){
				System.out.print("  "+i);
			}else{
				System.out.print("  "+i);
				
			}
		}
		System.out.println();
		
		for (int i = 0;i < plateau.length; i++) {
			for (int j = 0;j < plateau.length;j++) {
				if(j==0){
					if(i<10){
						System.out.print(i+" ");
					}else{
						System.out.print(i);
					}
				}
				System.out.print( " | "+plateau[i][j]);
				if(j==plateau.length-1){
					System.out.print(" | ");
				}
			}
			System.out.println();
		}
	}
	
	/** 
	 * Créer un plateau de jeu carré rempli de caractere espace ’ ’ 
	 * @param lg taille du plateau (lg < 10 : pas à vérifier) 
	 * @return tableau de caractere en deux dimensions 
	 */
	char[][] creerPlateau(int lg){
		char[][] plateau = new char[lg][lg];
		return plateau;
	}
}

