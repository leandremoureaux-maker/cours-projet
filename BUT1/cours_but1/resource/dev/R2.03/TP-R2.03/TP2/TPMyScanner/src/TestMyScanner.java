import java.io.*;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
/**
 * Classe contenant les méthodes permettant de tester la classe MyScanner
 * 
 * @author MOUREAUX.L
 */
public class TestMyScanner {


    /**
     * Constructeur par défaut pour éviter les warning a la génération de la javadoc.
     */
    public TestMyScanner() {}


    /**
     * main appelant les méthode de test unitaire de la class MyScanner
     * 
     * @param args arguement 
     */
    public static void main(String[] args) {
        testConstructeur();  
        testClose();         
        testHasNextLine();
        testNextLine();      
        testNextInt();       
    }


//------------------------------------------------------------------------------------------
// test 


    /**
     * méthode de test unitaire appelant testCasconstructeur1() et testCasconstructeur2() pour test les 2 constructeur de la class MyScanner
     */
    public static void testConstructeur() {
        System.out.println("---------------------");
        System.out.println("-- testConstructeur --");
        System.out.println("---------------------");
        System.out.println();
        System.out.println("Test Normal : ");
        testCasConstructeur1(new File("../fichier/test.txt"), false);
        System.out.println();
        System.out.println("---------------------");
        System.out.println("Test Null : ");
        testCasConstructeur1(null, true);
        System.out.println();
        System.out.println("---------------------");
        System.out.println("-- testConstructeur2 --");
        System.out.println("---------------------");
        System.out.println("Test Normal : ");
        testCasConstructeur2(System.in, false);
        System.out.println();
        System.out.println("Test null : ");
        testCasConstructeur2(null, true);
        System.out.println();
        System.out.println();
    }


    /**
     * méthode de test unitaire appelant testCasClose() pour test close()
     */
    public static void testClose() {
        System.out.println("---------------");
        System.out.println("-- testClose --");
        System.out.println("---------------");
        System.out.println("Test normaux :");
        try{
            testCasClose(new MyScanner(new File("../fichier/test.txt")), false);
        }catch(FileNotFoundException e){
        }
        System.out.println();
        System.out.println();
    }


    /**
     * méthode de test unitaire appelant testCasHasNextLine() pour test hasNextLine()
     */
    public static void testHasNextLine() {
        System.out.println("---------------------");
        System.out.println("-- testHasNextLine --");
        System.out.println("---------------------");
        System.out.println("Test normaux :");
        try{
        testCasHasNextLine(new MyScanner(new File("../fichier/test.txt")), false);
        }catch(FileNotFoundException e){
        }
        System.out.println();
        System.out.println();
    }


    /**
     * méthode de test unitaire appelant testCasNextLine) pour test nextLine()
     */
    public static void testNextLine() {
        System.out.println("------------------");
        System.out.println("-- testNextLine --");
        System.out.println("------------------");
        System.out.println("Test normaux :");
        try{
            testCasNextLine(new MyScanner(new File("../fichier/test.txt")), false); 
        }catch(FileNotFoundException e){
        }

        System.out.println();
        System.out.println("------------------");
        System.out.println("Test Erreur IllegalStateException :");
        try{
            MyScanner sc = new MyScanner(new File("../fichier/test.txt"));
            sc.close();
            testCasNextLine(sc, true); 
        }catch(FileNotFoundException e){
        }

        System.out.println();
        System.out.println("------------------");
        System.out.println("Test Erreur NoSuchElementException :");
        try{
            testCasNextLine(new MyScanner(new File("../fichier/test2.txt")), true); 
        }catch(FileNotFoundException e){
        }
        System.out.println();
        System.out.println();
    }


    /**
     * méthode de test unitaire appelant testCasNextInt() pour test nextInt()
     */
    public static void testNextInt() {
        System.out.println("-----------------");
        System.out.println("-- testNextInt --");
        System.out.println("-----------------");
        System.out.println("Test normaux :");
        try{
            testCasNextInt(new MyScanner(System.in), false); 
        }catch(IllegalArgumentException e){
        }
        System.out.println();
        System.out.println("---------------------");
        System.out.println("Cas erreur InputMismatchException :");
        try{
            testCasNextInt(new MyScanner(System.in), true); 
        }catch(IllegalArgumentException e){
        }
        System.out.println();
        System.out.println("---------------------");
        System.out.println("Cas erreur NoSuchElementException :");
        try{
            testCasNextInt(new MyScanner(System.in), true); 
        }catch(IllegalArgumentException e){
        }
        System.out.println();
        System.out.println("---------------------");
        System.out.println("Cas erreur IllegalStateException :");
        try{
            MyScanner sc = new MyScanner(System.in);
            sc.close();
            testCasNextInt(sc, true); 
        }catch(IllegalArgumentException e){
        }
        System.out.println();
    }


//------------------------------------------------------------------------------------------
// test cas 


    /**
     * méthode de testCas du premier constructeur 
     * 
     * @param f fichier que le constructeur ce doit de lire
     * @param casErr cas d'erreur ou non
     */
    public static void testCasConstructeur1(File f, boolean casErr) {
        try {
            MyScanner ms = new MyScanner(f);
            if (!casErr){
                System.out.println("test réussi");
            } 
            else{
                System.out.println("echec du test");
            }
                 
        } catch (FileNotFoundException e) {
            if (casErr){
                System.out.println("test réussi : " + e.getMessage());
            }
            else {
                System.out.println("echec du test");
            }
        }
    }


    /**
     * méthode de testCas du deuxième constructeur 
     * 
     * @param in input que l'on remplie dans le terminal
     * @param casErr cas d'erreur ou non
     */
    public static void testCasConstructeur2(InputStream in, boolean casErr) {
        try {
            MyScanner ms = new MyScanner(in);
            if (!casErr){
                System.out.println("test réussi");
            } 
            else{
                System.out.println("echec du test");
            }
                 
        } catch (IllegalArgumentException e) {
            if (casErr){
                System.out.println("test réussi : " + e.getMessage());
            }
            else {
                System.out.println("echec du test");
            }
        }
    }

    
    /**
     * méthode de testCas de la méthode close()
     * 
     * @param ms scanner sur lequel on test la méthode close()
     * @param casErr cas d'erreur ou non
     */
    public static void testCasClose(MyScanner ms, boolean casErr){
        ms.close();
        if (!casErr){
            if (ms.getIsClosed()){
                System.out.println("test réussi");
            }else{
                System.out.println("test échouée");
            }
        }else{
            if (!ms.getIsClosed()){
                System.out.println("test réussi");
            }else{
                System.out.println("test échouée");
            }
        }
        
    }


    /**
     * méthode de testCas de la méthode nextLine()
     * 
     * @param ms scanner sur lequel on test la méthode nextLine()
     * @param casErr cas d'erreur ou non
     */
    public static void testCasNextLine(MyScanner ms, boolean casErr) {
        try {
            ms.nextLine();
            if (!casErr){
                System.out.println("test réussi");
            }else{
                System.out.println("echec du test");
            } 

        } catch (IllegalStateException e) {
            if (casErr){
                System.out.println("test réussi : "+e.getMessage());
            } else{
                System.out.println("echec du test");
            } 
        }catch (NoSuchElementException e) {
            if (casErr){
                System.out.println("test réussi : "+e.getMessage());
            } else{
                System.out.println("echec du test");
            } 
        }
    }


    /**
     * méthode de testCas de la méthode hasNextLine()
     * 
     * @param ms scanner sur lequel on test la méthode nextLine()
     * @param casErr cas d'erreur ou non
     */
    public static void testCasHasNextLine(MyScanner ms, boolean casErr) {
        try {
            ms.hasNextLine();
            if (!casErr){
                System.out.println("test réussi");
            }else{
                System.out.println("echec du test");
            } 

        } catch (IllegalStateException e) {
            if (casErr){
                System.out.println("test réussi : "+e.getMessage());
            } else{
                System.out.println("echec du test");
            } 
        }
    }


    /**
     * méthode de testCas de la méthode nextInt()
     * 
     * @param ms scanner sur lequel on test la méthode nextLine()
     * @param casErr cas d'erreur ou non
     */
    public static void testCasNextInt(MyScanner ms, boolean casErr) {
    try {
        ms.nextInt();
        if (!casErr) {
            System.out.println("test réussi");
        } else {
            System.out.println("echec du test ");
        } 

    } catch (InputMismatchException e) {
        if (casErr) {
            System.out.println("test réussi : "+e.getMessage());
        } else {
            System.out.println("echec du test : "+e.getMessage());
        } 
    } catch (IllegalStateException e) {
        if (casErr) {
            System.out.println("test réussi : " + e.getMessage());
        } else {
            System.out.println("echec du test");
        } 
    } catch (NoSuchElementException e) {
        if (casErr) {
            System.out.println("test réussi : " + e.getMessage());
        } else {
            System.out.println("echec du test");
        } 
    }
}

}