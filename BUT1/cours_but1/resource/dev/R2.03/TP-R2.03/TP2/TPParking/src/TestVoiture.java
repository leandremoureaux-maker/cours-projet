/**
 * class content les méthonne permettant de tester la class Voiture
 * @author MOUREAUX.L
 */
public class TestVoiture {
    
    /**
     * Constructeur par défaut pour éviter les warning a la génération de la javadoc.
     */
    public TestVoiture() {
        // Constructeur explicite pour satisfaire la Javadoc
    }


    /**
     * main faisant appel au méthode de test de la Class Voiture
     * @param args argument que l'on donne en lancant le programme
     */
    public static void main(String[] args) {
        
        testConstructeurEtToString();
    }

    /**
     * méthode de test du constructeut du bonne affichage de l'objet avec la redéfinition de toString
     */
    public static void  testConstructeurEtToString(){
        System.out.println("---------------");
        System.out.println("--testConstructeurEtToString--");
        System.out.println("---------------");
        Voiture v1 = new Voiture("audi","rs4", 2000); 
        System.out.println(v1);
        System.out.println();
        System.out.println();
    }
}
