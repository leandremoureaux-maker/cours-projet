/**
 * ce programme propose un nombres et l'utiliser dit si ce nombre ce rapproche du sien, si le nombres proposer est plus petit que le notres alors on écris -, 
 * a l'inverse on écris + si il est plus grand et on écris = si le nombre proposer est le même que celui qu'on a donner.
 * 
 * @author M. Leandre
 */
 class EXO6 {
	 
	 void principal(){
		int valU;
        int min = 0;
        int max = 1000;
        int valO = -1;
        char rep;
        
        
		valU = SimpleInput.getInt("Choisissez un nombre entre 0 et 1000 : ");
		
        while (valO != valU) {
            valO = (int) (Math.random() * (max - min + 1)) + min;
            
            do{
				rep = SimpleInput.getChar("Est-ce-que c'est " + valO + "? ");
				
            }while (rep != '=' && rep != '+' && rep != '-');
			if (rep == '=') { 
				System.out.println("J'ai trouvé! ta valeur était : " + valO);
				valU = valO;
				
			} else if (rep == '-') {
				max = valO - 1;
				
			} else if (rep == '+') {
				min = valO + 1;
				
			}
        }
    }
}
