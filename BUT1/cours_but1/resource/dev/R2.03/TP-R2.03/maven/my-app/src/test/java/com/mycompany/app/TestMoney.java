import org.junit.*;
import org.junit.runner.*;
import static org.junit.Assert.*;

/**
 * Classe de tests unitaires JUnit4 pour la classe Money.
 * @author MOUREAUX.L
 */
public class TestMoney {
    
    /** 
     * Instance de référence pour une somme de 10 EUR. 
     */
    private Money moneyEUR10;
    
    /** 
     * Instance de référence pour une somme de 5 EUR. 
     */
    private Money moneyEUR5;
    
    /** 
     * Instance de référence pour une somme de 10 USD. 
     */
    private Money moneyUSD10;

    /**
     * Constructeur explicite de la classe TestMoney permettant d'éviter l'avertissement de documentation.
     */
    public TestMoney() {
    }

    /**
     * Initialise l'environnement de test avant l'exécution de chaque méthode de test.
     */
    @Before
    public void instancier() {
        try {
            this.moneyEUR10 = new Money(10, "EUR");
            this.moneyEUR5 = new Money(5, "EUR");
            this.moneyUSD10 = new Money(10, "USD");
        } catch (BadCurrencyException e) {
            System.out.println("Erreur d'initialisation des tests : " + e.getMessage());
        }
    }

    /**
     * Point d'entrée JUnit pour le test du constructeur de Money.
     */
    @Test
    public void testConstructeur() {
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println("=== TEST DU CONSTRUCTEUR ===");
        
        testCasConstructeur();
    }

    /**
     * Point d'entrée JUnit pour le test de la méthode add de Money.
     */
    @Test
    public void testAdd() {
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println("=== TEST DE LA METHODE ADD ===");
        
        testCasAdd();
    }

    /**
     * Point d'entrée JUnit pour le test de la méthode equals de Money.
     */
    @Test
    public void testEquals() {
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println("=== TEST DE LA METHODE EQUALS ===");
        
        testCasEquals();
    }

    /**
     * Regroupe et exécute l'ensemble des scénarios de test pour le constructeur de Money.
     */
    private void testCasConstructeur() {
        System.out.println(" -> Exécution du cas normal");
        try {
            Money m = new Money(20, "EUR");
            assertEquals("Echec : montant incorrect", 20, m.getAmount());
            assertEquals("Echec : devise incorrecte", "EUR", m.getCurrency());
            System.out.println("    [OK] Succès");
        } catch (BadCurrencyException e) {
            System.out.println("    [ECHEC] Exception inattendue : " + e.getMessage());
        }

        System.out.println(" -> Exécution du cas erreur (devise invalide - Exception contrôlée ancienne)");
        try {
            new Money(20, "XYZ");
            System.out.println("    [ECHEC] Une exception aurait dû être détectée");
        } catch (BadCurrencyException e) {
            System.out.println("    [OK] Exception BadCurrencyException capturée : " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("    [OK] Pré-condition interceptée correctement via : " + e.getMessage());
        }

        System.out.println(" -> Exécution du cas erreur (Test dédié de la pré-condition)");
        try {
            new Money(50, "INVALID");
            System.out.println("    [ECHEC] IllegalArgumentException n'a pas été levée alors que la devise est invalide.");
        } catch (IllegalArgumentException e) {
            System.out.println("    [OK] Pré-condition fonctionnelle : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("    [ECHEC] Mauvais type d'exception reçu : " + e.getClass().getName());
        }

        System.out.println(" -> Exécution du cas limite (montant à zéro)");
        try {
            Money m = new Money(0, "EUR");
            assertEquals("Echec : montant à zéro non accepté", 0, m.getAmount());
            System.out.println("    [OK] Succès");
        } catch (BadCurrencyException e) {
            System.out.println("    [ECHEC] Exception inattendue : " + e.getMessage());
        }
    }

    /**
     * Regroupe et exécute l'ensemble des scénarios de test pour la méthode add de Money.
     */
    private void testCasAdd() {
        System.out.println(" -> Exécution du cas normal (même devise)");
        IMoney resMeme = this.moneyEUR10.add(this.moneyEUR5);
        assertTrue("Echec : Le résultat devrait être de type Money", resMeme instanceof Money);
        assertEquals("Echec du montant", 15, ((Money) resMeme).getAmount());
        System.out.println("    [OK] Succès");

        System.out.println(" -> Exécution du cas normal (devises différentes)");
        IMoney resDiff = this.moneyEUR10.add(this.moneyUSD10);
        assertTrue("Echec : Le résultat devrait être un MoneyBag", resDiff instanceof MoneyBag);
        System.out.println("    [OK] Succès");

        System.out.println(" -> Exécution du cas limite (addition d'un montant négatif)");
        try {
            Money moneyNegatif = new Money(-3, "EUR");
            IMoney resNeg = this.moneyEUR10.add(moneyNegatif);
            assertTrue("Echec : Le résultat doit être un Money", resNeg instanceof Money);
            assertEquals("Echec du calcul", 7, ((Money) resNeg).getAmount());
            System.out.println("    [OK] Succès");
        } catch (BadCurrencyException e) {
            System.out.println("    [ECHEC] Exception inattendue : " + e.getMessage());
        }
        System.out.println("-----------------------------");
    }

    /**
     * Regroupe et exécute l'ensemble des scénarios de test pour la méthode equals de Money.
     */
    private void testCasEquals() {
        System.out.println(" -> Exécution du cas normal (objets identiques)");
        try {
            Money jumeauEUR10 = new Money(10, "EUR");
            assertTrue("Echec : deux objets avec même montant et devise doivent être égaux", this.moneyEUR10.equals(jumeauEUR10));
            System.out.println("    [OK] Succès");
        } catch (BadCurrencyException e) {
            System.out.println("    [ECHEC] Exception inattendue : " + e.getMessage());
        }

        System.out.println(" -> Exécution du cas erreur (montants ou devises différents)");
        assertFalse("Echec : les devises sont différentes, ils ne devraient pas être égaux", this.moneyEUR10.equals(this.moneyUSD10));
        assertFalse("Echec : les montants sont différents, ils ne devraient pas être égaux", this.moneyEUR10.equals(this.moneyEUR5));
        System.out.println("    [OK] Succès");

        System.out.println(" -> Exécution du cas limite (comparaison avec null ou un autre type d'objet)");
        assertFalse("Echec : la comparaison avec null doit retourner false et ne pas crasher", this.moneyEUR10.equals(null));
        assertFalse("Echec : la comparaison avec une String doit retourner false et ne pas crasher", this.moneyEUR10.equals("10 EUR"));
        System.out.println("    [OK] Succès");
        System.out.println("-----------------------------");
    }

    /**
     * Exécute le lanceur de test JUnit autonome pour la classe TestMoney.
     * @param args Arguments de la ligne de commande 
     */
    public static void main(String[] args) {
        JUnitCore.main("TestMoney");
    }
}