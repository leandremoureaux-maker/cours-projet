package dataStruct;

import java.util.Iterator;

/**
 * Interface définissant les opérations de base pour une liste triée.
 * @param <T> le type des éléments stockés dans la liste
 */
public interface SortedList<T> {

	/**
	 * Insère un nouvel élément dans la liste en respectant l'ordre de tri actuel.
	 * @param data la donnée à insérer
	 */
	public void insert(T data);
	
	/**
	 * Vérifie si la liste est actuellement vide.
	 * @return true si la liste ne contient aucun élément, false sinon
	 */
	public boolean isEmpty();
	
	/**
	 * Récupère le nombre d'éléments actuellement présents dans la liste.
	 * @return la taille de la liste
	 */
	public int getSize();
	
	/**
	 * Retourne une représentation textuelle des éléments de la liste.
	 * @return une chaîne de caractères représentant la liste
	 */
	public String toString();
	
	/**
	 * Inverse l'ordre de la liste (passe d'un tri croissant à décroissant, ou inversement).
	 */
	public void reverseList();
	
	/**
	 * Fournit un itérateur permettant de parcourir les éléments de la liste.
	 * @return un Iterator pour parcourir les éléments de type T
	 */
	public Iterator<T> getIterator();
	
}