/*
 * simule les rêgles du bowling et affiche nombre incorrecte si on tape un nombre négatif ou supérieur a 10
 * @author L. Moureaux
 */
 
public class Exo4 {
	void principal(){
	
		double lancer1;
		double lancer2;
		double total;
		
		lancer1 = SimpleInput.getInt("combien de quilles sont tomber au premier lancer? : ");
		
		
		
		if (lancer1==10){
			
			System.out.println("Strike !");
			
		}else if (lancer1 <0 || lancer1>10){
		
			System.out.println("nombre incorrecte");
			
		}else{
			
			lancer2 = SimpleInput.getInt("combien de quilles sont tomber au deuxième lancer? : ");
			total = lancer1 + lancer2;
			
			if (lancer2 < 0 || lancer2>10) {
				
				System.out.println("nombre incorrecte");
				
		
			}	else if(lancer1+lancer2==10) {
				
					System.out.println("Spare.");
				
			
			}	if (lancer1 + lancer2 !=10 && lancer2>0){
				
					System.out.println("tu a renverser " + total + " au total.");
			}
		}
	}
}
