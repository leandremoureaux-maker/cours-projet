package structdonnees;

import org.junit.*;
import org.junit.runner.*;
import static org.junit.Assert.*;

/**
 * Classe de tests unitaires JUnit 4 pour la structure de données ListeChainee.
 * Vérifie le comportement normal et les cas d'erreur (contrats) des méthodes de la liste.
 */
public class ListeChaineeTest {

    /**
     * Instance d'une liste vide utilisée pour les tests d'initialisation et les cas limites.
     */
    private ListeChainee listeVide;

    /**
     * Instance d'une liste pré-remplie avec trois éléments pour les tests de parcours et de modification.
     */
    private ListeChainee listeRemplie;

    /**
     * Initialise l'environnement de test avant l'exécution de chaque méthode de test.
     */
    @Before
    public void instancier() {
        this.listeVide = new ListeChainee();
        
        this.listeRemplie = new ListeChainee();
        this.listeRemplie.inserer("A");
        this.listeRemplie.inserer("B");
        this.listeRemplie.inserer("C");
    }

    /**
     * Teste l'état initial de la liste juste après son instanciation.
     */
    @Test
    public void testConstructeur() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test du constructeur - cas normal");
        assertTrue("Echec : la liste devrait être vide", this.listeVide.estVide());
        assertEquals("Echec : la taille devrait être 0", 0, this.listeVide.obtenirTaille());
        assertEquals("Echec : toString incorrect", "[]", this.listeVide.toString());
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste l'ajout et l'insertion d'éléments, ainsi que la levée des exceptions liées aux contrats.
     */
    @Test
    public void testInsertionEtAjout() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode inserer - cas normal");
        this.listeVide.inserer("Test");
        assertEquals("Echec", 1, this.listeVide.obtenirTaille());
        assertEquals("Echec", "Test", this.listeVide.obtenirValeur());
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode inserer - cas erreur (null)");
        try {
            this.listeVide.inserer(null);
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (IllegalArgumentException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }

        System.out.println("Test de la méthode ajouter - cas normal");
        this.listeRemplie.ajouter(1, "X");
        assertEquals("Echec", 4, this.listeRemplie.obtenirTaille());
        assertEquals("Echec", "X", this.listeRemplie.obtenirValeurA(1));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode ajouter - cas erreur (index négatif)");
        try {
            this.listeRemplie.ajouter(-1, "Z");
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }
    }

    /**
     * Teste la suppression d'un élément sur une liste remplie et sur une liste vide.
     */
    @Test
    public void testSuppression() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode supprimer - cas limite (liste vide)");
        assertFalse("Echec : la suppression doit renvoyer false", this.listeVide.supprimer());
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode supprimer - cas normal");
        int tailleInit = this.listeRemplie.obtenirTaille();
        assertTrue("Echec : la suppression devrait réussir", this.listeRemplie.supprimer());
        assertEquals("Echec", tailleInit - 1, this.listeRemplie.obtenirTaille());
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste le déplacement du curseur courant à travers la liste chaînée.
     */
    @Test
    public void testNavigation() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test des méthodes teteListe et finListe - cas normal");
        this.listeRemplie.teteListe();
        assertEquals("Echec", "C", this.listeRemplie.obtenirValeur());
        
        this.listeRemplie.finListe();
        assertEquals("Echec", "A", this.listeRemplie.obtenirValeur());
        System.out.println("Test Réussi\n");

        System.out.println("Test des méthodes suivant et precedent - cas normal");
        this.listeRemplie.teteListe(); 
        assertTrue("Echec", this.listeRemplie.suivant()); 
        assertEquals("Echec", "B", this.listeRemplie.obtenirValeur());
        
        assertTrue("Echec", this.listeRemplie.precedent());
        assertEquals("Echec", "C", this.listeRemplie.obtenirValeur());
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste la lecture, la modification des données et la recherche d'éléments.
     */
    @Test
    public void testAccesEtRecherche() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode changerValeur - cas normal");
        this.listeRemplie.teteListe();
        this.listeRemplie.changerValeur("Nouveau_C");
        assertEquals("Echec", "Nouveau_C", this.listeRemplie.obtenirValeur());
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode obtenirValeur - cas erreur (liste vide)");
        try {
            this.listeVide.obtenirValeur();
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (IllegalStateException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }

        System.out.println("Test de la méthode contient - cas normal");
        assertTrue("Echec", this.listeRemplie.contient("B"));
        assertFalse("Echec", this.listeRemplie.contient("Z"));
        System.out.println("Test Réussi\n");
    }

    /**
     * Point d'entrée pour l'exécution autonome des tests via JUnitCore.
     * 
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        JUnitCore.main("structdonnees.TestListeChainee");
    }
}