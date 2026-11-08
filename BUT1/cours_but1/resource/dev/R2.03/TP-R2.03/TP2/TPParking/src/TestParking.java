/**
 * class content les méthonne permettant de tester la class Parking
 * @author MOUREAUX.L
 */
public class TestParking {
    
    /**
     * Constructeur par défaut pour éviter les warning a la génération de la javadoc.
     */
    public TestParking() {
        // Constructeur explicite pour satisfaire la Javadoc
    }

    /**
     * main faisant appel au méthode de test de la Class Parking
     * @param args argument que l'on donne en lancant le programme
     */
    public static void main(String[] args) {
        
        testConstructeurEtToString();
        testGarer();
        testSortir();
    }

//------------------------------------------------------------------------------------------
// test


    /**
     * méthode de test du constructeut du bonne affichage de l'objet avec la redéfinition de toString
     */
    public static void  testConstructeurEtToString(){
        System.out.println("---------------");
        System.out.println("--testConstructeurEtToString--");
        System.out.println("---------------");
        Parking p1 = new Parking(); 
        System.out.println(p1);
        System.out.println();
        System.out.println();
    }


    /**
     * méthode de test de la classe garer() faisant appel a la méthode testCasGarer()
     */
    public static void testGarer(){
        Voiture voit = new Voiture("audi","rs4", 2000);
        Parking p1 = new Parking();
        System.out.println("---------------");
        System.out.println("--testGarer--");
        System.out.println("---------------");
        System.out.println("testNormal :");
        testCasGarer(p1, voit, 1, false);
        System.out.println();
        System.out.println("---------------");
        System.out.println("cas erreur 1 :");
        testCasGarer(p1, voit, 0, true);
        System.out.println();
        System.out.println("---------------");
        System.out.println("cas erreur 2 :");
        testCasGarer(p1, voit, 1, true);
        System.out.println();
        System.out.println();

    }


    /**
     * méthode de test de la méthode sortir() faisant appel a la méthode testCasGarer()
     */
    public static void testSortir(){
        Voiture voit = new Voiture("audi","rs4", 2000);
        Parking p1 = new Parking();
        p1.garer(voit, 1 );
        System.out.println("---------------");
        System.out.println("--testSortir--");
        System.out.println("---------------");
        System.out.println("testNormal :");
        testCasSortir(p1, 1, false);
        System.out.println();
        System.out.println("---------------");
        System.out.println("cas erreur 1 :");
        testCasSortir(p1, 0, true);
        System.out.println();
        System.out.println("---------------");
        System.out.println("cas erreur 2 :");
        testCasSortir(p1, 1, true);
    }


//------------------------------------------------------------------------------------------
// test cas 


    /**
     * méthode de test de cas de la méthode garer ()
     * @param p parking étant utiliser pour le test
     * @param voit voiture étant utiliser en paramètre de la méthode garer
     * @param placeAGarer numéro de place ou la voiture seras garer 
     * @param casErr vérification de si le test fonctionne ou non 
     */
    public static void testCasGarer(Parking p, Voiture voit ,int placeAGarer , boolean casErr){
        try {
            p.garer(voit , placeAGarer);

            if (!casErr){
                System.out.println("test réussi");
            }else {
                System.out.println("echec du test");
            }
        }catch(ArrayIndexOutOfBoundsException e){

            if (casErr){
                System.out.println("test réussi : "+ e.getMessage());
            }else {
                System.out.println("echec du test");
            }

        }catch(RuntimeException e){

            if (casErr){
                System.out.println("test réussi : "+ e.getMessage());
            }else {
                System.out.println("echec du test");
            }

        }
    }


    /**
     * méthode de test de cas de la méthode sortir()
     * @param p parking étant utiliser pour le test
     * @param placeAGarer numéro de place ou la voiture seras garer 
     * @param casErr vérification de si le test fonctionne ou non 
     */
    public static void testCasSortir(Parking p, int placeAGarer , boolean casErr){
        try {
            p.sortir(placeAGarer);

            if (!casErr){
                System.out.println("test réussi");
            }else {
                System.out.println("echec du test");
            }
        }catch(ArrayIndexOutOfBoundsException e){

            if (casErr){
                System.out.println("test réussi : "+ e.getMessage());
            }else {
                System.out.println("echec du test");
            }

        }catch(RuntimeException e){

            if (casErr){
                System.out.println("test réussi : "+ e.getMessage());
            }else {
                System.out.println("echec du test");
            }

        }
    }


}
