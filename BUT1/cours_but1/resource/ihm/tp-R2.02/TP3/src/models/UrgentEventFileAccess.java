package models;


import java.util.ArrayList;
import java.util.List;

public class UrgentEventFileAccess {
    private List<UrgentEvent> events;

    /**
     * Constructor to initialize the list of urgent events from a binary file
     */
    public UrgentEventFileAccess(String filename) {
        events = new ArrayList<UrgentEvent>();
        // TODO : Exercice 3 - Q4 a) (BONUS)
        // TODO : Populate the list of urgent events by reading dates
        // from the binary file specified by filename
    }

    /**
     * Checks if there is an urgent event on the specified date.
     *
     * @param day   The day to check
     * @param month The month to check
     * @param year  The year to check
     * @return {@code true} if there is an urgent event on the given date,
     *         {@code false} otherwise
     */
    public boolean isThereAnEvent(int day, int month, int year) {
        for (UrgentEvent e : events) {
            if (e.getDay() == day && e.getMonth() == month && e.getYear() == year) {
                return true;
            }
        }
        return false;
    }
}
