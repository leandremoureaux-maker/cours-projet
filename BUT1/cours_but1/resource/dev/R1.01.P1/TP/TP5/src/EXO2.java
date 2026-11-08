 class EXO2{
	 
	void principal(){
		int t[]={1,2,3,4};
		int t2[]={5,6,7,8};
		int t3[]={3,6,4,35,727,8};
		System.out.println("***indiceTab \nvoici l'indice ou le chiffre a été trouver en premeir dans le tableau: "+indiceTab(t,3));
		
		//decalergaucheN
		
		System.out.println("\n***decalerGaucheN : ");
        System.out.println("avant : ");
        displayTab(t);
        System.out.println();
        decalerGaucheN (t,3);
        System.out.println("\naprès : ");
        displayTab(t);
        
        //degcalergauche
        
        System.out.println("\n\n***decalerGauche : ");
        System.out.println("avant : ");
        displayTab(t2);
        System.out.println();
        decalerGauche (t2);
        System.out.println("\naprès : ");
        displayTab(t2);
        
        // decaleValeur
        System.out.println("\n\n***decaleValeur : ");
        System.out.println("avant : ");
        displayTab(t3);
        System.out.println();
        decaleValeur (t3,727);
        System.out.println("\naprès : ");
        displayTab(t3);
        
	}
	
	//q1
	/**
	 * décale les entiers d’un tableau d’une position vers la gauche 
	 * L’élément en 0 se retrouve à la fin du tableau 
	 * @param tab tableau d’entiers 
	 */ 
	void decalerGauche (int[] tab){
		int val = tab[0];
		for (int i = 0; i<tab.length-1; i++){
				tab[i]=tab[i+1];
			}
		tab[tab.length-1]=val;
	}
	
	//q2
	/** 
	 * décale les entiers d’un tableau de n positions vers la gauche 
	 * @param tab tableau d’entiers 
	 * @param n entier nombre de cases à décaler 
	 */ 
	void decalerGaucheN (int[] tab, int n){
		for (int i = 0; i<n ; i++){
			decalerGauche(tab); 
		}
		
	}
	
	//q3
	/** 
	 * cherche l’indice de la premiere occurrence d’une valeur dans un tableau 
	 * @param tab tableau d’entiers 
	 * @param v valeur à chercher 
	 * @return l’indice de la première valeur v dans tab si v est dans tab, -1 sinon 
	 */ 
	int indiceTab (int[] tab, int v){
		int tempo = -1;
		for (int i = 0 ; i<tab.length-1;i++){
			if (v == tab[i]){
				tempo = i;
				i=tab.length-1;
			}
		}
		return tempo;
	}
	
	//q4
	/** 
	 * décale les valeurs d’un tableau de manière à ramener la valeur cherchée 
	 * à l’indice 0 * Si la valeur n’est pas présente, le tableau n’est pas modifié 
	 * @param tab tableau d’entiers 
	 * @param v valeur à chercher 
	 */ 
	void decaleValeur (int[] tab, int v){
		v=indiceTab(tab,v);
		decalerGaucheN(tab,v);
	}
	
	/**
	 * sers a afficher un tableau de manière propre.
	 */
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
