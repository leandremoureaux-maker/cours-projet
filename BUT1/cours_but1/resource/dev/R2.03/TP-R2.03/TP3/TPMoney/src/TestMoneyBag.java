import org.junit.*;
import org.junit.runner.*;
import static org.junit.Assert.*;

/**
 * Classe de tests unitaires JUnit4 pour la classe MoneyBag.
 * @author MOUREAUX.L
 */
public class TestMoneyBag {
    
    /** 
     * Une instance de MoneyBag initialement vide utilisée pour les scénarios de test. 
     */
    private MoneyBag sacVide;
    
    /** 
     * Une instance de MoneyBag pré-remplie avec 10 EUR pour les scénarios de test. 
     */
    private MoneyBag sacEUR10;
    
    /** 
     * Instance témoin positive de Money en Euros. 
     */
    private Money moneyEUR10;
    
    /** 
     * Instance témoin alternative de Money en Dollars. 
     */
    private Money moneyUSD5;
    
    /** 
     * Instance témoin négative de Money en Euros pour simuler les soustractions ou annulations. 
     */
    private Money moneyEUR10Negatif;
    
    /**
     * Constructeur explicite de la classe TestMoneyBag permettant d'éviter l'avertissement de documentation.
     */
    public TestMoneyBag() {
    }
    
    /**
     * Initialise l'environnement de test avant chaque exécution.
     */
    @Before
    public void instancier() {
        try {
            this.sacVide = new MoneyBag();
            this.sacEUR10 = new MoneyBag();
            
            this.moneyEUR10 = new Money(10, "EUR");
            this.moneyUSD5 = new Money(5, "USD");
            this.moneyEUR10Negatif = new Money(-10, "EUR");
            
            this.sacEUR10.appendMoney(moneyEUR10);
        } catch (BadCurrencyException e) {
            System.out.println("Erreur d'initialisation des tests : " + e.getMessage());
        }
    }

    /**
     * Point d'entrée JUnit pour le test de la méthode appendMoney de MoneyBag.
     */
    @Test
    public void testAppendMoney() {
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println("=== TEST DE APPENDMONEY ===");
        
        testCasAppendMoney();
    }

    /**
     * Point d'entrée JUnit pour le test de la méthode theSame de MoneyBag.
     */
    @Test
    public void testTheSame() {
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println("=== TEST DE THESAME ===");
        
        testCasTheSame();
    }

    /**
     * Regroupe et exécute l'ensemble des scénarios de test pour la méthode appendMoney.
     */
    private void testCasAppendMoney() {
        System.out.println(" -> Exécution du cas normal (nouvelle devise)");
        this.sacVide.appendMoney(moneyEUR10);
        assertEquals("Echec : l'élément n'a pas été ajouté", 1, this.sacVide.monies.size());
        System.out.println("    [OK] Succès");

        System.out.println(" -> Exécution du cas erreur (paramètre null)");
        int tailleAvant = this.sacVide.monies.size();
        this.sacVide.appendMoney(null);
        assertEquals("Echec : la taille a changé", tailleAvant, this.sacVide.monies.size());
        System.out.println("    [OK] Succès");

        System.out.println(" -> Exécution du cas limite (total tombe à zéro)");
        this.sacEUR10.appendMoney(moneyEUR10Negatif);
        assertEquals("Echec : la devise à zéro aurait dû être supprimée", 0, this.sacEUR10.monies.size());
        System.out.println("    [OK] Succès");
    }

    /**
     * Regroupe et exécute l'ensemble des scénarios de test pour la méthode theSame.
     */
    private void testCasTheSame() {
        System.out.println(" -> Exécution du cas normal (sacs identiques)");
        MoneyBag autreSac = new MoneyBag();
        autreSac.appendMoney(moneyEUR10);
        try {
            this.sacEUR10.theSame(autreSac);
            System.out.println("    [OK] Succès");
        } catch (NotTheSameException e) {
            System.out.println("    [ECHEC] Exception inattendue : " + e.getMessage());
        }

        System.out.println(" -> Exécution du cas erreur (sacs de contenus différents)");
        MoneyBag autreSacDiff = new MoneyBag();
        autreSacDiff.appendMoney(moneyUSD5);
        try {
            this.sacEUR10.theSame(autreSacDiff);
            System.out.println("    [ECHEC] Une exception aurait dû être levée");
        } catch (NotTheSameException e) {
            System.out.println("    [OK] Exception capturée : " + e.getMessage());
        }

        System.out.println(" -> Exécution du cas limite (deux sacs vides)");
        MoneyBag autreSacVide = new MoneyBag();
        try {
            this.sacVide.theSame(autreSacVide);
            System.out.println("    [OK] Deux sacs vides sont bien identiques");
        } catch (NotTheSameException e) {
            System.out.println("    [ECHEC] Exception inattendue : " + e.getMessage());
        }
        System.out.println("-----------------------------");
    }

    /**
     * Exécute le lanceur de test JUnit autonome pour la classe TestMoneyBag.
     * @param args Arguments de la ligne de commande 
     */
    public static void main(String[] args) {
        JUnitCore.main("TestMoneyBag");
    }
}