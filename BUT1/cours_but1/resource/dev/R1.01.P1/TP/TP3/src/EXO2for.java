/**
* calcul le cumul des valeur du tableau avec une boucle for.
* @author L. MOUREAUX
*/
class EXO2for{
	void principal(){
		int[] t = {4,8,6};
		int[] cumul=t;
		System.out.print("t : ");
		displayTab(t);
		
		for(int i=0; i<t.length-1; i++){
			cumul[i+1]=t[i]+t[i+1];
		}		
		cumul[0]=t[0];
		System.out.print("cumul : ");
		displayTab(cumul);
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

