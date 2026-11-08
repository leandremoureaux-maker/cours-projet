/**
* calcul le cumul des valeur du tableau avec une boucle while.
* @author L. MOUREAUX
*/
class EXO2while{
	void principal(){
		int[] t = {1,2,3,4};
		int[] cumul=t;
		int i=0;
		System.out.print("t : ");
		displayTab(t);
		
		while (i<t.length-1){
			cumul[i+1]=t[i]+t[i+1];
			i++;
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
