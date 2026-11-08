package structdonnees;

/**
 * class Liste Chainee qui impléments l'interface Liste
 */
public class ListeChainee implements Liste {
	
	/**
	 * classe privée interne Element 
	 */
	/**
	 * Classe privée interne Element. 
	 */
	private class Element{
		/** Connexion à l’élément précédent de la liste */
		Element prec; 
		/** Connexion à l’élément suivant de la liste */
		Element suiv; 
		/** Donnée stockée */
		Object data; 
		
		/**
		 * Constructeur de la classe interne Element.
		 * @param prec_n connexion à l'élément précédent de la liste chaînée
		 * @param suiv_n connexion à l'élément suivant de la liste chaînée
		 * @param donnee la donnée stockée
		 */
		Element (Element prec_n, Element suiv_n, Object donnee){
			prec = prec_n;
			suiv = suiv_n;
			data = donnee;
		}
	}

	/**
	 * Élément qui permet d'éviter les cas particuliser d'insert et de supression sur une liste vide
	 */
	private Element sentinel;
	
	/**
	 * curseur utilisé pour parcourir la liste en passant d'un élément à son voisin
	 */
	private Element courant;
	
	/**
	 * taille de la liste actuelle
	 */
	private int taille;
	
	/**
	 * Constructeur de la liste chaînée. Initialise la sentinelle et la taille à 0.
	 */
	public ListeChainee () {
		sentinel = new Element(null,null,null);
		sentinel.prec = sentinel;
		sentinel.suiv = sentinel;
		courant = sentinel;

		taille = 0;
		
		if (invariant() == false) {
		    throw new IllegalStateException("Problème interne : l'état de la liste est corrompu !");
		}
	}
	
	//méthode implenter par Liste
	
	/**
	 * Insère un nouvel élément dans la liste à la position courante.
	 * @param data la donnée à insérer
	 */
	@Override
	public void inserer(Object data) {
		if (data == null) {
			throw new IllegalArgumentException("data ne peux pas être null") ;
		}else {
			Element nouvelElement = new Element(courant.prec, courant, data);
			courant.prec.suiv = nouvelElement;
			courant.prec = nouvelElement;
			courant = nouvelElement;
			taille++;
			
			if (invariant() == false) {
			    throw new IllegalStateException("Problème interne : l'état de la liste est corrompu !");
			}
		}
	}

	/**
	 * Supprime l'élément courant de la liste.
	 * @return true si la suppression a réussi, false si la liste était vide
	 */
	@Override
	public boolean supprimer() {
		boolean value;
		if(estVide()) {
			value = false;
		}else {
			value = true;
			courant.prec.suiv = courant.suiv;
			courant.suiv.prec = courant.prec;
			if (courant.prec == sentinel) {
			    courant = courant.suiv;
			} else {
			    courant = courant.prec; 
			}
			taille--;
		}
		
		if (invariant() == false) {
		    throw new IllegalStateException("Problème interne : l'état de la liste est corrompu !");
		}
		
		return value;
	}

	/**
	 * Vérifie si la liste contient la donnée spécifiée.
	 * @param data la donnée à rechercher
	 * @return true si la liste contient l'élément, false sinon
	 */
	@Override
	public boolean contient(Object data) {
		Element monCur = sentinel.suiv;
		boolean contientElem = false;
		for (int i = 0 ; i < this.taille; i++) {
			if (monCur.data.equals(data)) {
				contientElem = true;
			}
				monCur = monCur.suiv;
		}
		return contientElem;
	}

	/**
	 * Ajoute un élément à une position spécifique dans la liste.
	 * @param index la position où ajouter l'élément
	 * @param data la donnée à ajouter
	 */
	@Override
	public void ajouter(int index, Object data) {
		Element monCur = sentinel.suiv;
		if (index > this.taille || index < 0) {
			throw new IndexOutOfBoundsException("ne peux pas être plus grand que la taille de la liste");
		}else if( data == null){
			throw new IndexOutOfBoundsException("data ne peux pas être null");
		}
		for (int i = 0; i< index; i++) {
			monCur = monCur.suiv;
		}
		Element nouvelElem = new Element(monCur.prec,monCur,data);
		monCur.prec.suiv = nouvelElem;
		monCur.prec = nouvelElem;
		courant = nouvelElem;
		taille++;
		
		if (invariant() == false) {
		    throw new IllegalStateException("Problème interne : l'état de la liste est corrompu !");
		}
	}

	/**
	 * Obtient la valeur de l'élément sur lequel se trouve le curseur courant.
	 * @return la donnée de l'élément courant
	 */
	@Override
	public Object obtenirValeur() {
		if (estVide()) {
			throw new IllegalStateException("la liste est vide, donc curseur courant sur sentinel, donc valeur Null");
		}
		return this.courant.data;
	}

	/**
	 * Modifie la valeur de l'élément sur lequel se trouve le curseur courant.
	 * @param newData la nouvelle donnée à assigner
	 */
	@Override
	public void changerValeur(Object newData) {
		if (estVide()) {
			throw new IllegalStateException("La liste est vide");
		}
		this.courant.data = newData;
	}

	/**
	 * Vérifie si la liste est vide.
	 * @return true si la liste est vide, false sinon
	 */
	@Override
	public boolean estVide() {
		Boolean value;
		if (this.taille == 0){
			value = true;
		}else {
			value = false;
		}
		return value;
	}

	/**
	 * Obtient la taille actuelle de la liste.
	 * @return le nombre d'éléments dans la liste
	 */
	@Override
	public int obtenirTaille() {
		return this.taille;
	}
	
	//méthodes spécial a ListeChainee
	
	/**
	 * Place le curseur sur la tête de liste
	 */
	public void teteListe() {
		this.courant = this.sentinel.suiv;
	} 
	
	/**
	 * Place le curseur en fin de liste
	 */
	public void finListe() {
		this.courant = this.sentinel.prec;
	} 
	
	/**
	 * Place le curseur sur son suivant si existant
	 * @return true si le déplacement a été effectué, false sinon
	 */
	public boolean suivant() {
		boolean value = false;
		if (this.courant.suiv != this.sentinel) {
			this.courant = this.courant.suiv;
			value = true;
		}
		return value;
	} 
	
	/**
	 * Place le curseur sur son précédent si existant
	 * @return true si le déplacement a été effectué, false sinon
	 */
	public boolean precedent() {
		boolean value = false;
		if (this.courant.prec != this.sentinel) {
			this.courant = this.courant.prec;
			value = true;
		}
		return value;
	} 
	
	/**
	 * Renvoie tout le contenu de la liste sous forme textuelle (i.e. toutes les données)
	 * @return une représentation en chaîne de caractères du contenu de la liste
	 */
	@Override
	public String toString() {
		String texte = "[";

		if (!estVide()) {
		    Element monCur = sentinel.suiv;
		    for (int i = 0; i < this.taille; i++) {
		        texte += monCur.data.toString();
		        if (i < this.taille - 1) {
		            texte += ", ";
		        }
		        monCur = monCur.suiv;
		    }
		}

		return texte + "]";
	} 
	
	/**
	 * Renvoie la donnée à la position « index » dans la liste
	 * @param index la position de l'élément à récupérer
	 * @return la donnée stockée à l'index spécifié
	 */
	public Object obtenirValeurA ( int index ) {
		Element monCur = sentinel.suiv;
		if (index >= this.taille || index < 0) {
			throw new IndexOutOfBoundsException("ne peux pas être plus grand que la taille de la liste");
		}
		for (int i = 0; i< index; i++) {
			monCur = monCur.suiv;
		}
		return monCur.data;
		
	}
	
	/**
	 * Vérifie la cohérence de l'état interne de la liste.
	 * @return true si l'invariant est respecté, false si l'état est corrompu
	 */
	private boolean invariant() {
		boolean value;
		if (this.taille < 0 || this.sentinel == null || this.courant == null) {
		    value = false;
		} else {
		    value = true;
		}
		return value;
	}
}