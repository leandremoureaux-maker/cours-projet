/**
* décale de 1 vers la fin du tableau avec une boucle while.
* @author L. MOUREAUX
*/
class EXO1while{
	void principal(){
		int[] t = {8,984,4,50,8,6};
		int i=t.length-1;
		int der = t[t.length-1];
		int temp;
		System.out.print("Avant decalage : ");
		displayTab(t);
		
		while (i!=0){
			temp=t[i];
			t[i]=t[i-1];
			i--;
		}		
		t[0]=der;
		System.out.print("Apres decalage : ");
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
