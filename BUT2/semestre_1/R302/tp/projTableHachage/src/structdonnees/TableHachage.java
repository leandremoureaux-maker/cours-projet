package structdonnees;

/**
 * Classe représentant une table de hachage.
 */
public class TableHachage implements Table {
	
	/**
	 * Tableau de tuples représentant la table.
	 */
	private Tuple[] table;
	
	/**
	 * Nombre actuel de tuples dans la table.
	 */
	private int nbTuples;
	
	/**
	 * Taille maximale de la table.
	 */
	private int taille;

	/**
	 * Constructeur de la table de hachage.
	 * 
	 * @param laTaille la taille de la table
	 * @throws IllegalArgumentException si la taille est inférieure ou égale à 0
	 */
	public TableHachage(int laTaille) {
		if (laTaille <= 0) {
			throw new IllegalArgumentException("La taille doit être strictement positive.");
		}
		this.table = new Tuple[laTaille];
		this.taille = laTaille;
		this.nbTuples = 0;
	}
	
	/**
	 * Obtient la donnée associée à la clé spécifiée.
	 * 
	 * @param cle la clé de la donnée à obtenir
	 * @return la donnée correspondante, ou null si introuvable
	 * @throws IllegalArgumentException si la clé est nulle ou vide
	 */
	@Override
	public Object obtenir(String cle) {
		if (cle == null || cle.isEmpty()) {
			throw new IllegalArgumentException("Clé invalide.");
		}
		
		int indexCalc = calculerIndex(cle);
		
		if (this.table[indexCalc] != null && this.table[indexCalc].memeCle(cle)) {
			return this.table[indexCalc].donnee;
		}
		
		int res = rechercheCirculaire(cle, indexCalc);
		if (res != -1) {
			return this.table[res].donnee;
		}
		
		return null;
	}

	/**
	 * Insère une nouvelle donnée avec sa clé dans la table.
	 * 
	 * @param cle la clé de la donnée
	 * @param donnee la donnée à insérer
	 * @return true si l'insertion a réussi, false sinon
	 * @throws IllegalArgumentException si la clé ou la donnée est invalide
	 */
	@Override
	public boolean inserer(String cle, Object donnee) {
		if (cle == null || cle.isEmpty() || donnee == null) {
	        throw new IllegalArgumentException("Paramètres invalides.");
	    }
		if (this.nbTuples >= this.taille) {
		    return false; 
		}
		int indexCalc = calculerIndex(cle);
		if ((this.table[indexCalc] != null && this.table[indexCalc].memeCle(cle)) || rechercheCirculaire(cle, indexCalc) != -1) {
			return false; 
		}
		int indexInsertion = indexCalc;
		while (this.table[indexInsertion] != null) {
		    indexInsertion = (indexInsertion + 1) % this.taille; 
		}
		this.table[indexInsertion] = new Tuple(cle, donnee);
		this.nbTuples++;
		return true; 
	}

	/**
	 * Supprime la donnée associée à la clé spécifiée.
	 * 
	 * @param cle la clé de la donnée à supprimer
	 * @return true si la suppression a réussi, false sinon
	 * @throws IllegalArgumentException si la clé est nulle ou vide
	 */
	@Override
	public boolean supprimer(String cle) {
		if (cle == null || cle.isEmpty() ) {
	        throw new IllegalArgumentException("Clé invalide.");
	    }	
		int indexCalc = calculerIndex(cle);
		int res = -1;
		if (this.table[indexCalc] != null && this.table[indexCalc].memeCle(cle)) {
			res = indexCalc;
		} else {
			res = rechercheCirculaire(cle, indexCalc);
		}
		if (res == -1) {
			return false; 
		}
		this.table[res] = null; 
		this.nbTuples--;
		return true;
	}
	
	/**
	 * Obtient le nombre de tuples actuellement dans la table.
	 * 
	 * @return le nombre de tuples
	 */
	public int obtenirNbTuples() {
		return this.nbTuples;
	}
	
	/**
	 * Calcule l'index de hachage pour une clé donnée.
	 * 
	 * @param cle la clé
	 * @return l'index calculé
	 */
	private int calculerIndex(String cle) {
		int indice = 0;
		for (int i =0; i<cle.length();i++) {
			indice += cle.charAt(i);
		}
		return indice%this.taille;
	}
	
	/**
	 * Effectue une recherche circulaire à partir d'un indice donné.
	 * 
	 * @param cle_n la clé à rechercher
	 * @param indice l'indice de départ
	 * @return l'indice où la clé a été trouvée, ou -1 si introuvable
	 */
	private int rechercheCirculaire ( String cle_n, int indice ) {
		int res =-1;
		for(int i = indice; i<this.taille+indice;i++) {
			Tuple t = this.table[i%this.taille];
			if (t != null) {
				if (cle_n.equals(t.cle)) {
					res = i%this.taille;
				}
			}
		}
		return res;
	}
		
	/**
	 * Retourne une représentation sous forme de chaîne de caractères de la table.
	 * 
	 * @return la chaîne de caractères représentant la table
	 */
	public String toString() {
		String res = "[";
		int i = 0 ;
		for(Tuple t : this.table) {
			res += this.table[i]+",";
			i++;
		}
		res+="]";
		return res;
	}
	
	
	/**
	 * Classe interne représentant un Tuple (clé et donnée).
	 */
	private class Tuple {
		/**
		 * La clé d'identification du Tuple.
		 */
		String cle; 
		
		/**
		 * La donnée du Tuple.
		 */
		Object donnee;
		
		/**
		 * Constructeur d’un Tuple, initialisation des attributs.
		 * 
		 * @param cle_n la clé du tuple
		 * @param donnee_n la donnée du tuple
		 * @throws IllegalArgumentException si la clé ou la donnée est invalide
		 */
		Tuple ( String cle_n, Object donnee_n ) {
			if (cle_n == null || cle_n.isEmpty() || donnee_n == null) {
				throw new IllegalArgumentException("Clé ou donnée invalide pour le Tuple.");
			}
			this.cle = cle_n;
			this.donnee = donnee_n;
		}
		
		/**
		 * Méthode qui compare la clé du Tuple avec une autre clé (autreCle).
		 * Méthode utilisée pour rechercher le Tuple dans la table (le tableau).
		 * 
		 * @param autreCle l'autre clé à comparer
		 * @return vrai si les deux clés sont identiques (faux sinon).
		 */
		boolean memeCle ( String autreCle ) {
			// Bug corrigé ici !
			return this.cle.equals(autreCle);
		}
			
			
		/**
		 * Renvoie le Tuple sous forme d’une chaîne de caractères qui contiendra
		 * sa clé et sa donnée.
		 * 
		 * @return la représentation du Tuple en chaîne de caractères
		 */
		public String toString() { 
			String res = "[";
			res+= "clee : "+this.cle+", donnée : "+this.donnee;
			return res;
		}
	}
}