/**
 * Classe de test montrant la gestion des exceptions contrôlées et non contrôlées.
 * @author MOUREAUX.L
 */
public class TestException {
    
    /**
     * évitant les erreur de génération de javadoc
     */
    public TestException(){}


    /**
     * montre la levée d'une exception avec bloc complet.
     * @throws My1Exception Levée pour le test.
     */
    public void maMeth1() throws My1Exception {
        throw new My1Exception("Erreur dans maMeth1");
    }


    /**
     * montre qu'une RuntimeException n'oblige pas la directive 'throws'.
     */
    public void maMeth2() {
        // Ce code compile sans 'throws My2Exception' car c'est une exception non contrôlée.
        throw new My2Exception("Erreur dans maMeth2");
    }


    /**
     * montre l'obligation de déclaration pour les exceptions contrôlées.
     * @throws My1Exception Obligatoire ici.
     */
    public void maMeth3() throws My1Exception {
        /* 
         * EXEMPLE DE NON-COMPILATION :
         * throw new My1Exception("test"); 
         * Raison : Si on retire le 'throws My1Exception' de la signature, 
         * le code ne compile plus car My1Exception est contrôlée.
         */
        throw new My1Exception("Erreur dans maMeth3");
    }


    /**
     * Niveau 0 : Lève l'exception.
     * @throws My1Exception exception lancer 
     */
    public void p() throws My1Exception {
        throw new My1Exception("Erreur de p()");
    }


    /**
     * Niveau 1 : Propage l'exception sans la capturer.
     * @throws My1Exception exception lancer 
     */
    public void n() throws My1Exception {
        p();
    }


    /**
     * Niveau 2 : Capture l'exception venant de p() via n().
     */
    public void maMeth4() {
        try {
            n();
        } catch (My1Exception e) {
            System.out.println("5) maMeth4 a capturé : " + e.getMessage());
        }
    }


    /**
     * Point d'entrée testant les comportements de compilation et d'exécution.
     * @param args argument
     */
    public static void main(String[] args) {
        TestException instance = new TestException();

        // Test 1 :exception avec try-catch-finally
        try {
            instance.maMeth1();
        } catch (My1Exception e) {
            System.out.println("1) Capturée : " + e.getMessage());
            System.out.println();
            System.out.println();
        } finally {
            System.out.println("2) finally : bloc toujours exécuté.");
            System.out.println();
            System.out.println();
        }

        // Test 2 :exception (le catch est optionnel pour la compilation)
        try {
            instance.maMeth2();
        } catch (My2Exception e) {
            System.out.println("3) catch optionnel (My2Exception) : " + e.getMessage());
            System.out.println();
            System.out.println();
        }

        // Test 3 : Démonstration de l'obligation de capture
        /*
         * EXEMPLE DE NON-COMPILATION :
         * instance.maMeth3();
         * Raison : maMeth3 lève une exception contrôlée (My1Exception). 
         * Le code doit obligatoirement être dans un try-catch ou le main doit déclarer 'throws'.
         */
        try {
            instance.maMeth3();
        } catch (My1Exception e) {
            System.out.println("4) catch obligatoire (My1Exception)"+ e.getMessage());
            System.out.println();
            System.out.println();
        }

        // Test 4 : Propagation sur deux niveaux
        instance.maMeth4();
    }
}