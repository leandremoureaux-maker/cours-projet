package dataStruct;

import org.junit.*;
import org.junit.runner.*;
import static org.junit.Assert.*;
import java.util.Iterator;
import java.util.NoSuchElementException;


/**
 * Classe de tests unitaires JUnit 4 pour la structure de données LinkedSortedList.
 * Vérifie le comportement normal, les cas limites (ordre de tri) et les cas d'erreur.
 */
public class TestLinkedSortedList {
	
	/**
     * Instance d'une liste vide pour tester les comportements initiaux.
     */
    private LinkedSortedList<Integer> listeVide;

    /**
     * Instance d'une liste pré-remplie avec quelques éléments (dont un doublon).
     */
    private LinkedSortedList<Integer> listeRemplie;

    /**
     * Initialise l'environnement de test avant l'exécution de chaque méthode de test.
     */
    @Before
    public void instancier() {
        this.listeVide = new LinkedSortedList<>();
        
        this.listeRemplie = new LinkedSortedList<>();
        this.listeRemplie.insert(5);
        this.listeRemplie.insert(2);
        this.listeRemplie.insert(8);
        this.listeRemplie.insert(5); 
    }

    /**
     * Teste l'état initial de la liste et ses propriétés basiques.
     */
    @Test
    public void testConstructeur() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test du constructeur - cas normal");
        assertEquals("Echec : la taille initiale devrait être 0", 0, this.listeVide.getSize());
        assertTrue("Echec : la liste devrait être considérée comme vide", this.listeVide.isEmpty());
        assertEquals("Echec : l'affichage d'une liste vide est incorrect", "[]", this.listeVide.toString());
        assertTrue("Echec : l'invariant devrait être respecté", this.listeVide.invariant());
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste l'insertion d'éléments, le maintien du tri croissant et les exceptions.
     */
    @Test
    public void testInsertion() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode insert - cas normal (tri croissant)");
        assertEquals("Echec : la taille devrait être de 4", 4, this.listeRemplie.getSize());
        assertFalse("Echec : la liste ne devrait pas être vide", this.listeRemplie.isEmpty());
        assertEquals("Echec : l'ordre de la liste n'est pas correct", "[2, 5, 5, 8]", this.listeRemplie.toString());
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode insert - cas erreur (donnée null)");
        try {
            this.listeVide.insert(null);
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (IllegalArgumentException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }
    }

    /**
     * Teste l'inversion de la liste et l'insertion en mode décroissant.
     */
    @Test
    public void testReverseList() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode reverseList - cas normal");
        this.listeRemplie.reverseList();
        assertEquals("Echec : la taille ne doit pas changer après inversion", 4, this.listeRemplie.getSize());
        assertEquals("Echec : la liste devrait être inversée (tri décroissant)", "[8, 5, 5, 2]", this.listeRemplie.toString());
        System.out.println("Test Réussi\n");
        
        System.out.println("Test de la méthode insert - cas limite (insertion après inversion)");
        this.listeRemplie.insert(6); 
        this.listeRemplie.insert(1); 
        assertEquals("Echec : l'insertion en ordre décroissant est incorrecte", "[8, 6, 5, 5, 2, 1]", this.listeRemplie.toString());
        System.out.println("Test Réussi\n");
    }

    /**
     * Teste le parcours basique de l'itérateur et ses exceptions en fin de liste.
     */
    @Test
    public void testIterateurParcours() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de l'itérateur (hasNext et next) - cas normal");
        Iterator<Integer> it = this.listeRemplie.getIterator();
        assertTrue("Echec : hasNext devrait renvoyer true", it.hasNext());
        assertEquals("Echec : le premier élément devrait être 2", Integer.valueOf(2), it.next());
        assertEquals("Echec : le deuxième élément devrait être 5", Integer.valueOf(5), it.next());
        System.out.println("Test Réussi\n");

        System.out.println("Test de l'itérateur - cas limite (liste vide)");
        Iterator<Integer> itVide = this.listeVide.getIterator();
        assertFalse("Echec : hasNext sur liste vide devrait être false", itVide.hasNext());
        System.out.println("Test Réussi\n");

        System.out.println("Test de l'itérateur - cas erreur (next après la fin)");
        try {
            itVide.next();
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (NoSuchElementException e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }
    }

    /**
     * Teste la suppression via l'itérateur et sa sécurité contre les doubles suppressions.
     */
    @Test
    public void testIterateurRemove() {
        System.out.println();
        System.out.println("-----------------------------");
        
        System.out.println("Test de la méthode remove de l'itérateur - cas normal");
        Iterator<Integer> it = this.listeRemplie.getIterator();
        it.next(); 
        it.remove();
        assertEquals("Echec : la taille devrait diminuer", 3, this.listeRemplie.getSize());
        assertEquals("Echec : le 2 n'a pas été supprimé", "[5, 5, 8]", this.listeRemplie.toString());
        System.out.println("Test Réussi\n");

        System.out.println("Test de la méthode remove - cas erreur (2 suppressions consécutives)");
        try {
            it.remove(); 
            System.out.println("ECHEC du test : l'exception n'a pas été levée");
        } catch (Exception e) {
            System.out.println("Test Réussi : " + e.getMessage() + "\n");
        }
    }

    /**
     * Point d'entrée pour l'exécution autonome des tests via JUnitCore.
     * 
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        JUnitCore.main("dataStruct.LinkedSortedListTest");
    }
}