package structdonnees;

import org.junit.*;
import org.junit.runner.*;
import static org.junit.Assert.*;

/**
 * Classe de tests unitaires JUnit 4 pour la structure de données TableHachage.
 * Vérifie le comportement normal, les cas limites (collisions, table pleine) et les cas d'erreur.
 */
public class TableHachageTest {

    /**
     * Instance d'une table vide de petite taille (pour tester facilement les cas limites).
     */
    private TableHachage tableVide;

    /**
     * Instance d'une table pré-remplie avec trois éléments.
     */
    private TableHachage tableRemplie;

    /**
     * Initialise l'environnement de test avant l'exécution de chaque méthode de test.
     */
    @Before
    public void instancier() {
        this.tableVide = new TableHachage(5);
        
        this.tableRemplie = new TableHachage(5);
        this.tableRemplie.inserer("CleA", "DonneeA");
        this.tableRemplie.inserer("CleB", "DonneeB");
        this.tableRemplie.inserer("CleC", "DonneeC");
    }

    /**
     * Teste l'état initial de la table et les erreurs du constructeur.
     */
    @Test
    public void testConstructeur() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test du constructeur - cas normal");
        assertEquals("Echec : la taille initiale devrait être 0", 0, this.tableVide.obtenirNbTuples());
        System.out.println("Test Réussi\n");

        System.out.println("Test du constructeur - cas erreur (taille négative ou nulle)");
        try {
            new TableHachage(0);
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (IllegalArgumentException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }
    }

    /**
     * Teste l'insertion d'éléments, la gestion des cas limites et les exceptions.
     */
    @Test
    public void testInsertion() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode inserer - cas normal");
        assertTrue("Echec : l'insertion devrait réussir", this.tableVide.inserer("TestCle", "TestDonnee"));
        assertEquals("Echec", 1, this.tableVide.obtenirNbTuples());
        assertEquals("Echec", "TestDonnee", this.tableVide.obtenir("TestCle"));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode inserer - cas limite (doublon)");
        assertFalse("Echec : l'insertion d'un doublon devrait renvoyer false", this.tableRemplie.inserer("CleA", "AutreDonnee"));
        assertEquals("Echec : le nombre de tuples ne devrait pas changer", 3, this.tableRemplie.obtenirNbTuples());
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode inserer - cas limite (table pleine)");
        this.tableRemplie.inserer("CleD", "DonneeD");
        this.tableRemplie.inserer("CleE", "DonneeE");
        assertFalse("Echec : l'insertion devrait échouer car la table est pleine", this.tableRemplie.inserer("CleF", "DonneeF"));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode inserer - cas erreur (clé null)");
        try {
            this.tableVide.inserer(null, "Valeur");
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (IllegalArgumentException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }
    }

    /**
     * Teste l'accès aux éléments existants et inexistants.
     */
    @Test
    public void testObtenir() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode obtenir - cas normal");
        assertEquals("Echec : la donnée récupérée n'est pas la bonne", "DonneeB", this.tableRemplie.obtenir("CleB"));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode obtenir - cas limite (clé inexistante)");
        assertNull("Echec : devrait renvoyer null pour une clé inexistante", this.tableRemplie.obtenir("CleInconnue"));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode obtenir - cas erreur (clé vide)");
        try {
            this.tableRemplie.obtenir("");
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (IllegalArgumentException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }
    }

    /**
     * Teste la suppression d'éléments et les comportements en cas d'échec.
     */
    @Test
    public void testSuppression() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode supprimer - cas normal");
        assertTrue("Echec : la suppression devrait réussir", this.tableRemplie.supprimer("CleA"));
        assertEquals("Echec", 2, this.tableRemplie.obtenirNbTuples());
        assertNull("Echec : l'élément devrait être introuvable après suppression", this.tableRemplie.obtenir("CleA"));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode supprimer - cas limite (clé inexistante)");
        assertFalse("Echec : la suppression d'une clé inexistante doit renvoyer false", this.tableRemplie.supprimer("CleInconnue"));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode supprimer - cas erreur (clé null)");
        try {
            this.tableVide.supprimer(null);
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (IllegalArgumentException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }
    }

    /**
     * Teste spécifiquement le comportement de la recherche circulaire lors d'une collision.
     */
    @Test
    public void testCollisions() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la recherche circulaire - cas limite (collision)");
        this.tableVide.inserer("A", "ValeurA"); 
        assertTrue("Echec : l'insertion devrait gérer la collision", this.tableVide.inserer("F", "ValeurF")); 
        
        assertEquals("Echec", "ValeurA", this.tableVide.obtenir("A"));
        assertEquals("Echec : la recherche circulaire n'a pas trouvé la clé décalée", "ValeurF", this.tableVide.obtenir("F"));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la suppression - cas limite (après collision)");
        this.tableVide.supprimer("A");
        assertNull("Echec : A devrait être supprimé", this.tableVide.obtenir("A"));
        assertEquals("Echec : F devrait toujours être trouvable après suppression de A", "ValeurF", this.tableVide.obtenir("F"));
        System.out.println("Test Réussi\n");
    }

    /**
     * Point d'entrée pour l'exécution autonome des tests via JUnitCore.
     * 
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        JUnitCore.main("structdonnees.TableHachageTest");
    }
}