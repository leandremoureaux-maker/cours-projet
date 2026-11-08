package stuctdonnees;

/**
 * class interface 
 * @param <E> type générique
 * @param <T> type générique
 */
public interface Table<E extends Comparable <E>,T> {
	
	
	/**
	 * Cette méthode renvoie la donnée contenue dans le nœud correspondant à la clé de recherche cle passée
	 * en paramètre. Renvoie null si la clé n’existe pas.
	 * @param cle clee du noeud
	 * @return T noeud
	 */
	public T obtenir ( E cle ) ;

	
	/**
	 * Si la clé n’existe pas déjà dans la table, cette méthode insert au bon endroit dans l’arbre un nouveau
	 * nœud dont la clé (cle) et la donnée (donnee) sont passées en paramètres. Renvoie faux si l’insertion
	 * n’est pas possible.
	 * @param cle du noeud a insérer
	 * @param donnee donnée du neoud
	 * @return true si insérer false sinon
	 */
	public boolean inserer ( E cle, T donnee ) ;
	
	/**
	 * Détruit de l’arbre binaire le nœud correspondant à la clé passée en paramètre. Renvoie faux si la
	 * destruction n’est pas possible (i.e. la clé n’existe pas).
	 * @param cle du noeud
	 * @return true si supprimer false sinon
	 */
	public boolean supprimer ( E cle );
}
