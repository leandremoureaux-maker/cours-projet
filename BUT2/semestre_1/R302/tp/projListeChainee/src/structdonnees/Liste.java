package structdonnees;

/**
 * Interface définissant les comportements de base pour la gestion d'une liste de données.
 * Elle permet d'insérer, de supprimer, de modifier et de rechercher des éléments,
 * tout en gardant la trace d'une position courante (curseur).
 */
public interface Liste {

    /**
     * Insère une nouvelle donnée dans la liste.
     * 
     * @param data La donnée que l'on souhaite insérer dans la liste
     */
    void inserer(Object data);

    /**
     * Supprime l'élément courant de la liste.
     * 
     * @return true si la suppression a réussi, false si la liste était vide et que la suppression est impossible
     */
    boolean supprimer();

    /**
     * Vérifie si la liste contient une donnée spécifique.
     * 
     * @param data La donnée à rechercher à l'intérieur de la liste
     * @return true si l'élément est trouvé, false dans le cas contraire
     */
    boolean contient(Object data);

    /**
     * Ajoute une nouvelle donnée à un index spécifique dans la liste.
     * 
     * @param index La position à laquelle insérer la nouvelle donnée
     * @param data La donnée à ajouter dans la liste
     */
    void ajouter(int index, Object data);

    /**
     * Récupère la valeur de l'élément actuellement pointé par le curseur courant.
     * 
     * @return L'objet stocké à la position courante de la liste
     */
    Object obtenirValeur();

    /**
     * Remplace la valeur de l'élément courant par une nouvelle donnée.
     * 
     * @param newData La nouvelle donnée à stocker à la place de l'ancienne
     */
    void changerValeur(Object newData);

    /**
     * Vérifie si la liste ne contient aucun élément.
     * 
     * @return true si la liste est vide (taille égale à 0), false sinon
     */
    boolean estVide();

    /**
     * Retourne le nombre total d'éléments actuellement stockés dans la liste.
     * 
     * @return Un entier représentant la taille de la liste
     */
    int obtenirTaille();
}