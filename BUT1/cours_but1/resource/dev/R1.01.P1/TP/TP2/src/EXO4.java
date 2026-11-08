/**
 * simule un distributeur automatique.
 * 
 * @author M. Leandre
 */
 
class EXO4 {
	void principal(){
		int montant;
		int prix;
		int rendu;
		int i=0;
		
		prix = SimpleInput.getInt("quelle est le prix de l'objet que vous souhaiter acheter: ");
		montant = SimpleInput.getInt("quelle montant avez vous entrez dans le distributeur: ");
		
		if (montant>0 && prix>0){
			while (prix>montant){
				montant = montant+SimpleInput.getInt("il manque un certain prix pour acheter cette article ajoutez ce montant: ");
			}
			if (montant==prix){
				System.out.println("produit acheté, pas de rendu monnaie");
			}
			if (montant>prix){
				rendu=montant-prix;
				System.out.print("le montant rendu est de: ");
				while (rendu>=50){
					i=i+1;
					rendu=rendu-50;
					System.out.print(i+" billet de 50, ");
				}
				i=0;
				while (rendu>=20){
					i=i+1;
					rendu=rendu-20;
					System.out.print(i+" billet de 20, ");
				}
				i=0;
				while (rendu>=10){
					i=i+1;
					rendu=rendu-10;
					System.out.print(i+" billet de 10, ");
				}
				i=0;
				while (rendu>=5){
					i=i+1;
					rendu=rendu-5;
					System.out.print(i+"billet de 5, ");
				}
				i=0;
				while (rendu>=2){
					i=i+1;
					rendu=rendu-2;
					System.out.print(i+" pièce de 2, ");
				}
				i=0;
				while (rendu>=1){
					i=i+1;
					rendu=rendu-1;
					System.out.print(i+" pièce de 1");
				}
				i=0;
			}
		}else{
			System.out.println("prix incorrecte");
		}
	}
}
