/**
 * Représente un parking avec un nombre fixe de places pour des voitures.
 */
public class Parking {
    /**
     * Nombre total de places disponibles dans le parking.
     */
    private final int NB_PLACES = 4 ;
    /**
     * Tableau représentant l'état de chaque place (occupée par une voiture ou null).
     */
    private Voiture[] lesPlaces;


    /**
     * Initialise un nouveau parking vide avec la capacité définie.
     */
    public Parking(){
        lesPlaces = new Voiture[NB_PLACES];
    }
    
    
    /**
     * Retourne une représentation textuelle de l'état du parking.
     * @return res Une chaîne de caractères listant les voitures présentes ou les places libres.
     */
    public String toString(){
        String res = "";
        for (int i = 0 ; i<NB_PLACES ;i++){
            if (lesPlaces[i] == null){
                res+= " place libre ";
            }else{
                res+= lesPlaces[i].toString();
            }
            res+= " / ";
        }
        return res;
    } 


    /**
     * Vérifie si un numéro le numéro de place du parking demander est valide.
     * @param numPlace Le numéro de la place à vérifier.
     * @throws ArrayIndexOutOfBoundsException Si le numéro n'est pas entre 1 et NB_PLACES.
     */
    private void numeroValide (int numPlace) throws ArrayIndexOutOfBoundsException {
        if ( numPlace < 1 || numPlace > NB_PLACES) {
            throw new ArrayIndexOutOfBoundsException ("numéro de place non valide");
        }
    }


    /**
     * Gares une voiture dans une place demander par le paramètre numPlace.
     * @param voit La voiture à garer.
     * @param numPlace Le numéro de la place choisie.
     * @throws RuntimeException Si la place est déjà occupée.
     * @throws ArrayIndexOutOfBoundsException Si le numéro de place est invalide.
     */
    public void garer (Voiture voit, int numPlace) throws RuntimeException,ArrayIndexOutOfBoundsException {
        numeroValide(numPlace);
        if (lesPlaces[numPlace] != null){
            throw new RuntimeException("place déja occupée");
        }else {
            lesPlaces[numPlace] = voit;
        }
    }


    /**
     * Retire une voiture d'une place donnée par le paramètre numPlace.
     * @param numPlace Le numéro de la place à libérer.
     * @return La voiture qui était garée à cet emplacement.
     * @throws RuntimeException Si la place indiquée est déjà vide.
     * @throws ArrayIndexOutOfBoundsException Si le numéro de place est invalide.
     */
    public Voiture sortir (int numPlace) throws RuntimeException,ArrayIndexOutOfBoundsException{
        Voiture voit;
        numeroValide(numPlace);

        if (lesPlaces[numPlace] == null){
            throw new RuntimeException("pas de voiture a cette place");
        }else {
            voit = lesPlaces[numPlace];
            lesPlaces[numPlace] = null;
        }

        return voit ;
    }

}
