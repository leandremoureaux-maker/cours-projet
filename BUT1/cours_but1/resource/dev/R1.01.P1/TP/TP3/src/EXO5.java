/**
 * génère un valeur aléatoire ente 0 et 9 1000 fois et stock dans un tableau combien de fois chaque chiffre a été généré.
 * @author L. MOUREAUX
 */
class EXO5{
	void principal(){
		int[] t = new int[10];
		
		for (int i=0; i!=1000 ; i++){
			int valO = (int) (Math.random() * (10-0)); // 10 en max car le chiffre écris en max n'est pas inclut.
			t[valO]++;
			
		}
		System.out.print("t = ");
		displayTab(t);
		
	}
	void displayTab(int[] t){
		int i = 0;
		
		System.out.print("{");
		while(i<t.length-1){
			System.out.print(t[i] + ",");
			i=i+1;
		}
		if(t.length !=0){
			System.out.println(t[i]+"}");
		}else{
			System.out.println("}");
		}
	}
}	


