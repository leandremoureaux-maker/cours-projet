/**
 * class Voiture permettant de crée un Objet de type voiture / redéfinissant sont affichage de la méthode System.out.println / et ayant les guetteur e ces variable globa
 * @author MOUREAUX.L
 */
public class Voiture {
    /**
     * marque de l'objet Voiture
     */
    private String marque;
    /**
     * model de l'objet Voiture
     */
    private String modele;
    /**
     * puissance de l'objet Voiture
     */
    private int puissance;

    /**
     * constructeur de la classe Voiture.
     * @param n_marque valeur voulant être donner a la variables global marque
     * @param n_modele valeur voulant être donner a la variables global modele
     * @param n_puissance valeur voulant être donner a la variables global puissance
     */
    public Voiture (String n_marque, String n_modele, int n_puissance){
        if (n_marque.equals(null) || n_modele.equals(null) || n_puissance == 0 ){
            System.err.println("Erreur : attribut ne peux pas être null");

        }else{
            marque = n_marque;
            modele = n_modele;
            puissance = n_puissance;
        }

    }


    /**
     * redéfinition de la méthode to String qui modifie ici l'affichage d'un objet de type Voiture avec la méthode System.out.println()
     * @return res renvoie la marque / le modèle / la puissance de la voiture passez System.out.println()
     */
    public String toString(){
        String res = "marque : "+ getMarque() + ", modele : " + getModele() + ", puissance : " + getPuissance();
        return res;
    }

    // --------------------------------------------------------------------------------------------------------------------------------------------
    // pas demander mais utiles pour les questions : 

    /**
     * getteur de la marque de la voiture
     * @return res la marque de la voiture
     */
    public String getMarque(){
        String res = this.marque;
        return res;
    }


    /**
     * getteur du modèle de la voiture
     * @return res le modèle de la voiture
     */
    public String getModele(){
        String res = this.modele;
        return res;
    }


    /**
     * getteur de la puissance de la voiture
     * @return res la puisance de la voiture
     */
    public int getPuissance(){
        int res = this.puissance;
        return res;
    }
}