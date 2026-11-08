
/**
 * reprend le programm précédent mais affiche les indices de fin et de début de séquences croissantes.
 * @author L. MOUREAUX
 */
class EXO4{
	void principal(){
		int[] t = {41,1,2,3,8,14,25,3,1,5,6,8,7,5,4,1,4,4};
		int j=1; // j'ai mit 1 car une suite de nombre est forcément de + de 1 nombres.
		int i=0;
		int rep=j;
		boolean fin = false;
		int indice = 0;
		int indicedeb = 0;
		int indicefin = 0;
		
		System.out.print("t : ");
		displayTab(t);
		
		while (i<t.length-1 && fin == false){
			if (t[i+1]>=t[i]){
				j++;
				i++;
			}else{
				if (j>rep){
					rep=j;
					indicedeb = indice;
					indicefin = i;
				}
				j=1;
				indice = i+1 ;
				
				if (rep>(t.length-1)-i){
					fin = true;
				}
			i++;
			
			}
		}
		//if 
		
		System.out.println("la longueur de la suite la plus longue du tableau est de : "+rep);
		System.out.println("Indice de début : " + indicedeb);
        System.out.println("Indice de fin   : " + indicefin);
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

