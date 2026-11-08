package view;


import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import models.Calendar;
import models.UrgentEventFileAccess;

/**
 * The CalendarScene class represents the calendar view of the application,
 * which contains a grid of days for the month. The first row displays the names
 * of the days.
 */
public class CalendarScene extends GridPane {

    private Calendar model;
    private UrgentEventFileAccess urgent;

    /**
     * Constructs a CalendarScene object.
     *
     * @param model The calendar model
     */
    public CalendarScene(Calendar model) {
        this.model = model;

        // Initialize dynamic constraints for design
        for (int i = 0; i < 7; i++) {
            ColumnConstraints colConstraints = new ColumnConstraints();
            colConstraints.setPercentWidth(100.0 / 7);
            this.getColumnConstraints().add(colConstraints);
        }

        for (int i = 0; i < 6; i++) { // max 6 rows per month
            RowConstraints rowConstraints = new RowConstraints();
            rowConstraints.setPercentHeight(100.0 / 6);
            this.getRowConstraints().add(rowConstraints);
        }

        makeCalendar();

    }

    /**
     * Display the calendar
     */
    public void makeCalendar() {
        // Initialize first row of the grid with days names
        int colIndex = 0;
        for (String elem : model.getDaysNames()) {
            this.add(new Label(elem), colIndex++, 0);
        }

        // Initialize others rows with days numbers
        int firstDayOfMonth = model.firstDayOfMonth(model.getMonthNumber(), model.getYear());
        int col = firstDayOfMonth;
        int rowIndex = 1;
        int lastDay = model.lastDay(model.getMonthNumber(), model.getYear());
        for (int day = 1; day <= lastDay; day++) {
            Label dayLabel = new Label(String.valueOf(day));
            // ex2) Q1)
            // vérifie la date avec le mois et le jour
            int currentDay = model.getDayNumber();
            int CurrentMonth = model.getCurrentMonthNumber();
            if ((day == currentDay && CurrentMonth == model.getMonthNumber() )){
                dayLabel.setStyle("-fx-border-color: gray; -fx-border-width: 1px; -fx-padding: 5px;");
            }
            
            
            // TODO : Exercice 3 - Q4 b) (BONUS)
            // TODO: Mark days of urgent events with red background
            
            
            this.add(dayLabel, col, rowIndex);
            col++; // next column
            // if this is the end of the week
            if (col > 6) {
                col = 0; // go back to the first column (monday)
                rowIndex++; // go to the next row
            }
        }

    }

}
