 class EXO5{
	 
	void principal(){
		displayTab(saisirEtTrier(10));
	}
	
	/** 
	 * Crée et saisit un tableau trié de LG_TAB entiers
	 * @param LG_TAB pour faire que la taille du tableau ce gère dans void principal
	 * @return tableau trié de LG_TAB entiers 
	 */ 
	int[] saisirEtTrier (int LG_TAB) { 
		int[] t = new int[LG_TAB]; 
		int i = 0; 
		
		while (i < t.length) {
			t[i] = SimpleInput.getInt ("Entrer un entier : ");
			for (int j = i; j > 0 && t[j - 1] > t[j]; j--){
				int temp = t[j];
				t[j] = t[j - 1];
				t[j - 1] = temp;
			}
			i = i + 1; 
		} 
		return t; 
	}
	
	void displayTab(int[] t){
		int i = 0;
		
		System.out.print("{");
		while(i<t.length-1){
			System.out.print(t[i] + ",");
			i=i+1;
		}
		if(t.length !=0){
			System.out.print(t[i]+"}");
		}else{
			System.out.print("}");
		}
	}
}
