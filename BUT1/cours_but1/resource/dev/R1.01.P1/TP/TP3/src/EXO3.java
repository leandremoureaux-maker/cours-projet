/**
* détermine la plus grande suite croissante du tableau avec une boucle while
* @author L. MOUREAUX
*/
class EXO3{
	void principal(){
		int[] t = {41,1,2,3,8,14,25,3,1,5,6,8,7,5,4,1,4,4};
		int j=1; // j'ai mit 1 car une suite de nombre est forcément de + de 1 nombres.
		int i=0;
		int rep=j;
		boolean fin = false;
		System.out.print("t : ");
		displayTab(t);
		while (i<t.length-1 && fin == false){
			if (t[i+1]>=t[i]){
				j++;
				i++;
			}else{
				if (j>rep){
					rep=j;
				}
				j=1;
				if (rep>(t.length-1)-i){
					fin = true;
				}
			i++;
			}
		}
		System.out.print("la longueur de la suite la plus longue du tableau est de : "+rep);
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

