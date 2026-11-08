package stuctdonnees;

import org.junit.*;
import org.junit.runner.*;
import static org.junit.Assert.*;

/**
 * Classe de tests unitaires JUnit 4 pour la structure de données ArbreBinaire.
 * Vérifie le comportement normal, les cas limites et les cas d'erreur.
 */
public class TestArbreBinaire {

    /**
     * Instance d'un arbre vide.
     */
    private ArbreBinaire<Integer, String> arbreVide;

    /**
     * Instance d'un arbre pré-rempli avec plusieurs éléments.
     */
    private ArbreBinaire<Integer, String> arbreRempli;

    /**
     * Initialise l'environnement de test avant l'exécution de chaque méthode de test.
     */
    @Before
    public void instancier() {
        this.arbreVide = new ArbreBinaire<>(null);
        
        this.arbreRempli = new ArbreBinaire<>(null);
        this.arbreRempli.inserer(10, "Dix");
        this.arbreRempli.inserer(5, "Cinq");
        this.arbreRempli.inserer(15, "Quinze");
        this.arbreRempli.inserer(3, "Trois");
        this.arbreRempli.inserer(7, "Sept");
        this.arbreRempli.inserer(20, "Vingt");
    }

    /**
     * Teste l'état initial de l'arbre.
     */
    @Test
    public void testConstructeur() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test du constructeur - cas normal");
        assertNull("Echec : la racine initiale devrait être null", this.arbreVide.obteniLaRacines());
        assertTrue("Echec : un arbre vide est considéré comme AVL", this.arbreVide.estAVL());
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste l'insertion d'éléments et la gestion des doublons.
     */
    @Test
    public void testInsertion() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode inserer - cas normal");
        assertTrue("Echec : l'insertion devrait réussir", this.arbreVide.inserer(50, "Cinquante"));
        assertNotNull("Echec : la racine ne devrait plus être null", this.arbreVide.obteniLaRacines());
        assertEquals("Echec", "Cinquante", this.arbreVide.obtenir(50));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode inserer - cas limite (doublon)");
        assertFalse("Echec : l'insertion d'un doublon devrait renvoyer false", this.arbreRempli.inserer(10, "DixBis"));
        assertEquals("Echec : la donnée ne doit pas être écrasée par un doublon", "Dix", this.arbreRempli.obtenir(10));
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste l'accès aux éléments existants et inexistants.
     */
    @Test
    public void testObtenir() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode obtenir - cas normal");
        assertEquals("Echec : la donnée récupérée n'est pas la bonne", "Quinze", this.arbreRempli.obtenir(15));
        assertEquals("Echec : la donnée récupérée n'est pas la bonne", "Trois", this.arbreRempli.obtenir(3));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode obtenir - cas limite (clé inexistante)");
        assertNull("Echec : devrait renvoyer null pour une clé inexistante", this.arbreRempli.obtenir(99));
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste la suppression d'éléments (feuille, un fils, deux fils).
     */
    @Test
    public void testSuppression() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode supprimer - cas normal (feuille)");
        assertTrue("Echec : la suppression de la feuille (3) devrait réussir", this.arbreRempli.supprimer(3));
        assertNull("Echec : l'élément devrait être introuvable après suppression", this.arbreRempli.obtenir(3));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode supprimer - cas normal (un fils)");
        assertTrue("Echec : la suppression du noeud (15) avec un fils devrait réussir", this.arbreRempli.supprimer(15));
        assertNull("Echec : l'élément 15 devrait être introuvable", this.arbreRempli.obtenir(15));
        assertEquals("Echec : le fils (20) devrait avoir été rattaché et être trouvable", "Vingt", this.arbreRempli.obtenir(20));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode supprimer - cas normal (deux fils)");
        assertTrue("Echec : la suppression du noeud (5) avec deux fils devrait réussir", this.arbreRempli.supprimer(5));
        assertNull("Echec : l'élément 5 devrait être introuvable", this.arbreRempli.obtenir(5));
        assertEquals("Echec : la structure devrait être préservée (7 accessible)", "Sept", this.arbreRempli.obtenir(7));
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode supprimer - cas limite (clé inexistante)");
        assertFalse("Echec : la suppression d'une clé inexistante doit renvoyer false", this.arbreRempli.supprimer(99));
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste la validation de l'équilibre de l'arbre (AVL).
     */
    @Test
    public void testEstAVL() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode estAVL - cas normal (arbre équilibré)");
        assertTrue("Echec : l'arbre de base est censé être équilibré", this.arbreRempli.estAVL());
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode estAVL - cas limite (arbre déséquilibré)");
        this.arbreVide.inserer(1, "Un");
        this.arbreVide.inserer(2, "Deux");
        this.arbreVide.inserer(3, "Trois");
        assertFalse("Echec : l'arbre inséré en ligne ne devrait pas être AVL", this.arbreVide.estAVL());
        System.out.println("Test Réussi\n");
    }

    /**
     * Point d'entrée pour l'exécution autonome des tests via JUnitCore.
     * 
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        JUnitCore.main("stuctdonnees.TestArbreBinaire");
    }
}