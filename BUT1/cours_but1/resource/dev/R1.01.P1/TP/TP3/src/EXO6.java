/**
 * ce programme est constituer de 2 boucle la première qui vérifie si la valeur demander est bien supérieur a 0.
 * l'autre fait les calcul et vérifie le max tout en comptant le nombre d'étapes faite.
 * @author L. MOUREAUX
 */
class EXO6{
	void principal(){
		int val;
		
		do{ //cette boucle permet de vérifier si la valeur demander est inférieure positive, elle redemande un nouvelle valeur si la valeur utiliser est négative. 
			//do while est la plus adapter car les instructions ce font au moin 1 fois.
			val=SimpleInput.getInt("quelle valeur propose tu: ");
		}while(val<0);
		
		int max=0;
		int i=0;
		
		while (val!=1){ // cette boucle faite toute la partie calcul du programm avec la vérification de la valeur max et le nombre détapes.
						// while est la plus adapter car elle est faite pour continuer boucler tant que la condition n'est pas remplie contrairement a for qui est faite pour boucler pour un certain temps donner.
			if (val % 2 == 0){
				val=val/2;
				i++;
			}else{
				val=(val*3)+1;
				i++;
			}
			if (val>max){
				max=val;
			}
		}
		System.out.print("nombre d'étapes: "+ i +", nombres max calculer: "+max);
	}
}

