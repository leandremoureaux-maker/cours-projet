package structdonnees;

/**
 * Interface représentant une table de données.
 */
public interface Table {

	/**
	 * Obtient la donnée associée à la clé spécifiée.
	 * @param cle la clé de la donnée à obtenir
	 * @return la donnée correspondante, ou null si introuvable
	 */
	public Object obtenir(String cle);
	
	/**
	 * Insère une nouvelle donnée avec sa clé dans la table.
	 * @param cle la clé de la donnée
	 * @param donnee la donnée à insérer
	 * @return true si l'insertion a réussi, false sinon
	 */
	public boolean inserer(String cle, Object donnee);
	
	/**
	 * Supprime la donnée associée à la clé spécifiée.
	 * @param cle la clé de la donnée à supprimer
	 * @return true si la suppression a réussi, false sinon
	 */
	public boolean supprimer(String cle);
	
}