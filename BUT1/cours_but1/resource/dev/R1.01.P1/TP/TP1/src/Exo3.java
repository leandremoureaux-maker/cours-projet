/*
 * calcul l'aire et le périmètre d'un cercle
 * @author L. Moureaux
 */
 
public class Exo3 {
	void principal(){
		
		double aire;
		double perimetre;
		int rayon ;
		double pi = 3.14 ;
		
		rayon = SimpleInput.getInt("quelle rayon choisi tu:");
		aire = pi * Math.pow(rayon,2);
		perimetre = 2 * pi * rayon;
		System.out.println("le périmètre du cercle est de :"+ perimetre);
		System.out.println("l'aire du cercle est de :"+ aire);
	}
}

