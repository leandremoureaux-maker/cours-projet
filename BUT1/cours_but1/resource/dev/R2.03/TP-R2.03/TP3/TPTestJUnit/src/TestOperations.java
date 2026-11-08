import org.junit.*; // accès aux classes JUnit4
import org.junit.runner.*; // permet l’exécution de la classe de test
import static org.junit.Assert.*; // accès aux assertions
public class TestOperations {
    private Operations op;

    @Before
    public void intancier(){
        this.op = new Operations();
    }

    @Test
    public void testAdditionne(){
        System.out.println();
        System.out.println("-----------------------------");
        // cas normal
        System.out.println("Test de la méthode additionne - cas normal");
        int res = this.op.additionne(1,2);
        assertEquals("echec du test",3,res);
        System.out.println("Test Réussi\n");
        // cas erreur
        System.out.println("Test de la méthode additionne - cas erreur");
        try{
            assertEquals("echec du test",4,res);
        }catch(AssertionError e){
            System.out.println("Test Réussi : "+e.getMessage());
        }
        

        
    }


    @Test
    public void testCalculeRacineCarree() {
        System.out.println();
        System.out.println("-----------------------------");
        double test = 4;
        // cas normal
        System.out.println( "Test de la méthode calculeRacineCarree – cas normal" );
        try {
            double res = this.op.calculeRacineCarree ( test );
            assertEquals ( "ECHEC du test : racine carrée incorrecte", 2d, res, 0d );
            System.out.println ( "Test réussi" );
        }
        catch ( ArithmeticException e ){
            System.out.println ( "ECHEC du test : " + e.getMessage() );
        }
        System.out.println( "\n Test de la méthode calculeRacineCarree – cas erreur 1" ); 
        // cas erreur 1
        try {
            double res = this.op.calculeRacineCarree (test+2 );
            try {
                assertEquals ( "ECHEC du test : racine carrée incorrecte", 2d, res, 0d );
            } catch (AssertionError e) {
                System.out.println ( "Test réussi : "+e.getMessage() );
            }
        }catch(ArithmeticException e){
            System.out.println ( "ECHEC du test : " + e.getMessage() );
        }
        // cas erreur 2
        System.out.println( "\n Test de la méthode calculeRacineCarree – cas erreur 2" ); 
        try {
            double res = this.op.calculeRacineCarree ( -1 );
            assertEquals ( "ECHEC du test : racine carrée incorrecte", 2d, res, 0d );
            System.out.println ( "ECHEC du test ");
        } catch (ArithmeticException e) {
            System.out.println ( "Test réussi : "+e.getMessage());
        }

        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {
        JUnitCore.main("TestOperations");
        JUnitCore.main("TestCalculeRacineCarree");
    }
}
