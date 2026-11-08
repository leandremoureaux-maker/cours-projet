package models;

/**
 * Représente un événement urgent avec une date (jour, mois, année).
 * Cette classe peut être utilisée pour gérer des événements nécessitant une attention rapide,
 * comme une urgence ou une affectation prioritaire.
 * 
 * @author Abdelbadie Belmouhcine
 */
public class UrgentEvent {

    private int day;
    private int month;
    private int year;

    /**
     * Construit un nouvel événement urgent à une date donnée.
     *
     * @param day   Le jour de l'événement (1-31 selon le mois)
     * @param month Le mois de l'événement (1-12)
     * @param year  L'année de l'événement
     */
    public UrgentEvent(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    /**
     * Retourne le jour de l'événement.
     *
     * @return Le jour de l'événement
     */
    public int getDay() {
        return day;
    }

    /**
     * Définit le jour de l'événement.
     *
     * @param day Le jour à définir
     */
    public void setDay(int day) {
        this.day = day;
    }

    /**
     * Retourne le mois de l'événement.
     *
     * @return Le mois de l'événement
     */
    public int getMonth() {
        return month;
    }

    /**
     * Définit le mois de l'événement.
     *
     * @param month Le mois à définir
     */
    public void setMonth(int month) {
        this.month = month;
    }

    /**
     * Retourne l'année de l'événement.
     *
     * @return L'année de l'événement
     */
    public int getYear() {
        return year;
    }

    /**
     * Définit l'année de l'événement.
     *
     * @param year L'année à définir
     */
    public void setYear(int year) {
        this.year = year;
    }
}
