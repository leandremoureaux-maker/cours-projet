package stuctdonnees;
/* import
 */
import ihm.TreeDraw;
/**
 * class simulant un arbre binaire
 * @param <E> type générique
 * @param <T> type générique
 */
public class ArbreBinaire <E extends Comparable <E>,T> implements Table<E,T>{
	
	/**
	 * racine de l'arbre binaire
	 */
	private Noeud racine;
	
	
	/**
	 * constructeur de la classe ArbreBinaire
	 * @param racine_n valeurs de la racine
	 */
	public ArbreBinaire(Noeud racine_n) {
		this.racine = racine_n;
	}
	
	
	/**
	 * getteur pour le noeud racine
	 * @return la racine actuelle
	 */
	public Noeud obteniLaRacines() {
		return this.racine;
	}
	
	/**
	 * to string de a classe ArbreBinaire
	 * @return info de l'arbre
	 */
	public String toString() {
		return obtenirInfo(this.racine);
	}

	/**
	 * pour obtenir des infos sur le noeud en parammètre
	 * @param leNoeud le noeud sur lequel on veux des infos
	 * @return les infos du neoud en question
	 */
	private String obtenirInfo(Noeud leNoeud) {
		String infosNoeudG, infosNoeudD, infosNoeud;
		String ret;
		
		if (leNoeud != null) {
			infosNoeudG = obtenirInfo(leNoeud.filsG);
			infosNoeudD = obtenirInfo(leNoeud.filsD);
			infosNoeud = "\nclé=" + leNoeud.cle.toString() + "\tdonnée=" + leNoeud.donnee.toString();
			ret = infosNoeudG + infosNoeud + infosNoeudD;
		} else {
			ret = "";
		}
		
		return ret;
	}
	
	/**
	 * clone l'abre binaire actuelle
	 * @return un nouvel arbre binaire identique
	 */
	public ArbreBinaire<E,T> cloner() {
		ArbreBinaire<E,T> nouvelArbre = new ArbreBinaire<>(null);
		
		if (this.racine != null) {
			nouvelArbre.racine = this.racine.cloner();

			nouvelArbre.fabriquerClone(this.racine.filsG, nouvelArbre.racine);
			nouvelArbre.fabriquerClone(this.racine.filsD, nouvelArbre.racine);
		}
		
		return nouvelArbre;
	}

	/**
	 * crée un clone du neoud premier noeud en paramètre
	 * @param noeudACopier noeud a copier
	 * @param nouveauPere le nouveau père après l'exécusion du programme
	 */
	private void fabriquerClone(Noeud noeudACopier, Noeud nouveauPere) {
		if (noeudACopier != null) {
			Noeud nouveauNoeud = noeudACopier.cloner();
			nouveauNoeud.pere = nouveauPere;
			if (nouveauNoeud.cle.compareTo(nouveauPere.cle) < 0) {
				nouveauPere.filsG = nouveauNoeud;
			} else {
				nouveauPere.filsD = nouveauNoeud;
			}
			fabriquerClone(noeudACopier.filsG, nouveauNoeud);
			fabriquerClone(noeudACopier.filsD, nouveauNoeud);
		}
	}
	
	/**
	 * Affiche l'arbre dans une fenêtre graphique.
	 */
	public void afficherArbre() {
		ArbreBinaire<E, T> arbreClone = this.cloner();
		TreeDraw<E, T> dessin = new TreeDraw<>(arbreClone.obteniLaRacines());
		dessin.drawTree();
	}

	/**
	 * Calcule la hauteur d'un noeud donné de manière récursive.
	 * @param leN le noeud dont on veut calculer la hauteur
	 * @return la hauteur (0 si leN est null)
	 */
	private int calculerH(Noeud leN) {
		if (leN == null) {
			return 0;
		}
		return Math.max(calculerH(leN.filsG), calculerH(leN.filsD)) + 1;
	}

	/**
	 * Indique si l'arbre binaire est un arbre AVL (équilibré).
	 * @return true si l'arbre est équilibré en tout noeud, false sinon
	 */
	public boolean estAVL() {
		return verifierAVL(this.racine);
	}

	/**
	 * Méthode privée récursive pour vérifier si chaque noeud est équilibré.
	 * @param leNoeud noeud a vérifier
	 * @return true or false
	 */
	private boolean verifierAVL(Noeud leNoeud) {
		if (leNoeud == null) {
			return true;
		}
		int hauteurGauche = calculerH(leNoeud.filsG);
		int hauteurDroite = calculerH(leNoeud.filsD);
		if (Math.abs(hauteurGauche - hauteurDroite) > 1) {
			return false;
		}
		return verifierAVL(leNoeud.filsG) && verifierAVL(leNoeud.filsD);
	}
	
	/**
	 * Cette méthode renvoie la donnée contenue dans le nœud correspondant à la clé de recherche cle passée
	 * en paramètre. Renvoie null si la clé n’existe pas.
	 * @param cle du noeud
	 * @return donner du noeud
	 */
	public T obtenir(E cle) {
		Noeud rec = trouverNoeud(this.racine, cle);
		if (rec == null) {
			return null;
		}
		return rec.donnee;
	}
	
	/**
	 * trouve un noeud de manière récursive
	 * @param leNoeud le noeud a trouver
	 * @param cle ça clée
	 * @return return le noeud trouver
	 */
	private Noeud trouverNoeud(Noeud leNoeud, E cle) {
		if (leNoeud == null) {
			return null; 
		}
		
		if (leNoeud.cle.compareTo(cle) == 0) {
			return leNoeud;
		} else if (leNoeud.cle.compareTo(cle) > 0) {
			return trouverNoeud(leNoeud.filsG, cle);
		} else {
			return trouverNoeud(leNoeud.filsD, cle);
		}
	}

	
	/**
	 * Si la clé n’existe pas déjà dans la table, cette méthode insert au bon endroit dans l’arbre un nouveau
	 * nœud dont la clé (cle) et la donnée (donnee) sont passées en paramètres. Renvoie faux si l’insertion
	 * n’est pas possible.
	 * @param cle clée du neoud a insérer 
	 * @param donnee donnée du neoud a insérer
	 * @return true si insérer false sinon
	 */
	public boolean inserer(E cle, T donnee) {
		if (this.racine == null) {
			this.racine = new Noeud(null, null, null, donnee, cle);
			return true;
		}
		try {
			Noeud p = chercherPere(cle);
			Noeud nouvNoeud = new Noeud(null, null, p, donnee, cle);
			if (cle.compareTo(p.cle) < 0) {
				p.filsG = nouvNoeud;
			} else {
				p.filsD = nouvNoeud;
			}
			return true;
		} catch (Exception e) {
			return false; 
		}	
	}
	
	
	/**
	 * cherche le père du noeud courrant
	 * @param cle clée du noeud
	 * @return le père du noeud courrant
	 * @throws Exception si la clé n'est pas unique
	 */
	private Noeud chercherPere(E cle) throws Exception {
		Noeud current = this.racine;
		while (true) {
			if (current.cle.compareTo(cle) == 0) {
				throw new Exception("La clé n'est pas unique");
			}
			if (current.cle.compareTo(cle) > 0) {
				if (current.filsG == null) return current; 
				current = current.filsG;
			} 
			else {
				if (current.filsD == null) return current; 
				current = current.filsD;
			}
		}
	}
	
	/**
	 * Détruit de l'arbre binaire le nœud correspondant à la clé passée en paramètre. 
	 * Renvoie faux si la destruction n'est pas possible (i.e. la clé n'existe pas).
	 * @param cle cléée du noeud
	 * @return true si bien supprimer ou false si l'inverse
	 */
	public boolean supprimer(E cle) {
		Noeud noeudASup = trouverNoeud(this.racine, cle);
		if (noeudASup == null) {
			return false;
		}
		supprimer(noeudASup);
		return true;
	}
	

	/**
	 * action de suppression
	 * @param leNoeud le noeud a suprimer
	 */
	private void supprimer(Noeud leNoeud) {
	    if (leNoeud.filsG != null && leNoeud.filsD != null) {
	        Noeud noeudGrand = leNoeud.filsG;
	        while (noeudGrand.filsD != null) {
	            noeudGrand = noeudGrand.filsD;
	        }
	        leNoeud.cle = noeudGrand.cle;
	        leNoeud.donnee = noeudGrand.donnee;
	        supprimer(noeudGrand);
	        return;
	    }
	    Noeud filsUnique = (leNoeud.filsG != null) ? leNoeud.filsG : leNoeud.filsD;
	    if (leNoeud.pere == null) {
	        this.racine = filsUnique;
	        if (filsUnique != null) {
	            filsUnique.pere = null;
	        }
	    } else {
	        if (leNoeud.pere.filsG == leNoeud) {
	            leNoeud.pere.filsG = filsUnique;
	        } else {
	            leNoeud.pere.filsD = filsUnique;
	        }
	        if (filsUnique != null) {
	            filsUnique.pere = leNoeud.pere;
	        }
	    }
	}

	/**
	 * Classe interne représentant un nœud de l'arbre binaire.
	 */
	public class Noeud{
		
		/**
		 * fils gauche (peux être null si n'éxiste pas)
		 */
		private Noeud filsG;
		
		/**
		 * fils droit (peux être null si n'éxiste pas)
		 */
		private Noeud filsD;
		
		/**
		 * père (peux être null si le noeud est racine)
		 */
		private Noeud pere;
		
		/**
		 * donnée stockée
		 */
		private T donnee;
		
		/**
		 * clé unique 
		 */
		private E cle;
		
		/**
		 * Constructeur d'un nœud.
		 * @param filsG Le fils gauche
		 * @param filsD Le fils droit
		 * @param pere Le nœud parent
		 * @param donnee La donnée à stocker
		 * @param cle La clé d'identification unique
		 */
		public Noeud(Noeud filsG, Noeud filsD, Noeud pere, T donnee, E cle) {
			this.filsG = filsG;
			this.filsD = filsD;
			this.pere = pere;
			this.donnee = donnee;
			this.cle = cle;
		}
		
		
		/**
		 * caractérisqitque du noeud format texte
		 * @return ce que veaux la clée et la donner du noeud courrant
		 */
		public String getLabel() {
			return "cle=" + this.cle.toString() + " \ndonnee=" + this.donnee.toString();
		}
		
		/**
		 * retourne le fisl gauche
		 * @return le fils gauche
		 */
		public Noeud getLeft() {
			return this.filsG;
		}
		
		/**
		 * retourne le fils droit
		 * @return le fils droit
		 */
		public Noeud getRight() {
			return this.filsD;
		}
		
		/**
		 * clonage du noeud courrant
		 * @return un clone du noeud courrant
		 */
		public Noeud cloner() {
			return new Noeud(null, null, null, this.donnee, this.cle);
		}
	}
}
