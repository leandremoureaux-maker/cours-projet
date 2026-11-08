package structdonnees;

// supprimer/afficherArbre-->treeDraw/cloner/estAVL

public class ArbreBinaire<E extends Comparable<E>, T> implements Table<E, T> {
	
	/** sommet de l'arbre */
	private Noeud racine;
	
	/**
	 * Constructeur de la classe ArbreBinaire
	 */
	public ArbreBinaire() {
		this.racine = null;
	}
	
	/**
	 * Accesseur qui renvoie la référence sur l'attribut racine
	 * 
	 * @return Noeud la racine
	 */
	public Noeud obtenirLaRacine()
	{
		return this.racine;
	}
	
//--------------------------------- Obtenir / trouverNoeud ------------------------------
	
	/**
	 * Renvoie la donnée contenue dand le noeud correspondant 
	 * à la clé de recherche
	 * 
	 * @param cle la clé de recherche
	 * @return  la donnée correspondant à la clé, null si n'existe pas
	 */
	public T obtenir(E cle) {
		Noeud rec = trouverNoeud(this.racine, cle);
		return rec.donnee;
	}
	
	/**
	 * Méthode récursive qui renvoie le noeud correspondant à la clé de recherche
	 * 
	 * @param leNoeud le noeud testé
	 * @param cle la clé de recherche
	 * @return Noeud le noeud avec la bonne clé de recherche
	 */
	private Noeud trouverNoeud(Noeud leNoeud, E cle) {
		if(leNoeud.cle == cle ) {
			return leNoeud;
		} else if(leNoeud.cle.compareTo(cle) > 0) {
			return trouverNoeud(leNoeud.filsG, cle);
		} else {
			return trouverNoeud(leNoeud.filsD, cle);
		}
	}

//--------------------------------- inserer / chercherPere ------------------------------

	
	/**
	 * insert au bon endroit dans l’arbre un nouveau nœud
	 * 
	 * @param cle la clé de recherche
	 * @param donnee donnée du noeud à insérer
	 * @return boolean false si l'insertion n'est pas possible, true sinon
	 */
	public boolean inserer(E cle, T donnee) {
		Noeud pere;
		try {
			pere = chercherPere(cle);
			Noeud nouvNoeud = new Noeud(null, null, pere, donnee, cle);
			return true;
		} catch (Exception e) {
			e.getMessage();
			return false;
		}	
	}
	
	
	/**
	 * Trouve le noeud pere correspondant au noeud dont la clé est pasée en paramètre
	 * 
	 * @param cle le clé de recherche
	 * @return Noeud le noeud pere recherché
	 * @throws Exception 
	 */
	private Noeud chercherPere(E cle) throws Exception {
		Noeud current = this.racine;
		while(current.filsD != null && current.filsG != null) {
			if (current.cle.compareTo(cle) < 0) {
				current = current.filsD;
			}else if (current.cle.compareTo(cle) == 0) {
				throw new Exception("La clé n'est pas unique !");
			} else {
				current =  current.filsG;
			}
		}
		return current;
	}

//------------------------------------ supprimer ----------------------------------------
	
	
	/**
	 * Détruit de l’arbre binaire le nœud correspondant 
	 * à la clé passée en paramètre
	 * 
	 * @param cle la clé
	 * @return boolean false si la destruction est impossible, false sinon
	 */
	public boolean supprimer(E cle) {
		Noeud noeudASup = trouverNoeud(this.racine, cle);
		supprimer(noeudASup);
	}
	
	
	
	/**
	 * 
	 * @param leNoeud
	 */
	private void supprimer(Noeud leNoeud) {
		Noeud lePere = leNoeud.pere;
		
		//============== AUCUN FILS ===================
		if (leNoeud.filsG == null && leNoeud.filsD == null) {
			if (leNoeud.cle.compareTo(lePere.cle) > 0) {
				lePere.filsD = null;
			}else {
				lePere.filsG = null;
			}
		}
		
		//============= UN SEUL FILS ===================
		if (leNoeud.filsG != null || leNoeud.filsD != null) {
			//Plus grand que le Noeud père
			if (leNoeud.cle.compareTo(lePere.cle) > 0) {
				//si le fils est à gauche
				if (leNoeud.filsG != null) {
					lePere.filsD = leNoeud.filsG;
					leNoeud.filsG.pere = lePere;
				//si le fils est à droite
				} else {
					lePere.filsD = leNoeud.filsD;
					leNoeud.filsD.pere = lePere;
				}
			//Plus petit que le Noeud père
			} else if (leNoeud.cle.compareTo(lePere.cle) < 0){
				//si le fils est à gauche
				if (leNoeud.filsG != null) {
					lePere.filsG = leNoeud.filsG;
					leNoeud.filsG.pere = lePere;
				//si le fils est à droite
				} else {
					lePere.filsG = leNoeud.filsD;
					leNoeud.filsG.pere = lePere;
				}
			}
		}
		
		//================ DEUX FILS ===================
		if (leNoeud.filsG != null && leNoeud.filsD != null) {
			
		}
	}
	

//--------------------------------- toString --------------------------------------------

	
	/**
	 * Méthode toString de la class ArbreBinaire
	 * 
	 * @return String une chaîne de caracteère représentant l'arbre
	 */
	public String toString() {
		String ret = this.obtenirInfo(this.racine);
		return ret;
	}
	
	
	
	/**
	 * Méthode récursive renvoyant les informatiosn d' un Noeud
	 * 
	 * @param leNoeud
	 * @return
	 */
	private String obtenirInfo(Noeud leNoeud) {
		String infosNoeudG, infosNoeudD, infosNoeud;
		String ret;
		
		if (leNoeud != null) {
			infosNoeudG = obtenirInfo(leNoeud.filsG);
			infosNoeudD = obtenirInfo(leNoeud.filsD);
			infosNoeud = new String ("\nclé = " + leNoeud.cle.toString() + "\tdonnée = " + leNoeud.donnee.toString());
			ret = new String(infosNoeudG + infosNoeud + infosNoeudD);
		}
		else ret = new String("");
		
		return ret;
	}
	
	
// ==============================================================================================
// ========================================= classe Noeud =======================================
// ==============================================================================================
	
	
	public class Noeud {
		
		/** fils gauche */
		private Noeud filsG;
		/** fils droit */
		private Noeud filsD;
		/** père */
		private Noeud pere;
		/** donnée stockée */
		private T donnee;
		/** clé unique */
		private E cle;
		
		
		
		/**
		 * Constructeur de la classe interne Noeud
		 * 
		 * @param G fils gauche
		 * @param D fils droit
		 * @param pere Noeud pere
		 * @param donnee la donnée stockée
		 * @param cle la clé unique
		 */
		public Noeud(Noeud G, Noeud D, Noeud pere, T donnee, E cle) {
			this.filsG = G;
			this.filsD = D;
			this.pere = pere;
			this.donnee = donnee;
			this.cle = cle;
		}
		
		
		
		/**
		 * Duplique en mémoire le noeud courantt
		 * 
		 * @return Noeud une nouvelle référence pointant vers le noeud courant
		 */
		public Noeud cloner() {
			return new Noeud(this.filsG, this.filsD, this.pere, this.donnee, this.cle);	
		}
	}
}
