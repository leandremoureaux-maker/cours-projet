package structdonnees;

public interface Table<A extends Comparable<A>, B>{
	
	/**
	 * Renvoie la donnée contenue dand le noeud correspondant 
	 * à la clé de recherche
	 * 
	 * @param cle la clé de recherche
	 * @return  la donnée correspondant à la clé, null si n'existe pas
	 */
	public B obtenir(A cle);
	
	
	/**
	 * insert au bon endroit dans l’arbre un nouveau nœud
	 * 
	 * @param cle la clé de recherche
	 * @param donnee donnée du noeud à insérer
	 * @return boolean false si l'insertion n'est pas possible, true sinon
	 */
	public boolean inserer(A cle, B donnee);
	
	
	/**
	 * Détruit de l’arbre binaire le nœud correspondant 
	 * à la clé passée en paramètre
	 * 
	 * @param cle la clé
	 * @return boolean false si la destruction est impossible, false sinon
	 */
	public boolean supprimer(A cle);
}
