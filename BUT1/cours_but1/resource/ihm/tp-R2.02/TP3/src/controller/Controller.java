package controller;

import models.*;
import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import view.App;
import view.TimerView;
import view.TopToolBar;

/**
 * Controller class implements EventHandler to respond to UI events
 */
public class Controller implements EventHandler<ActionEvent>, InvalidationListener{

    private Calendar calendarModel;
    private TimerModel timerModel;
    private App view; // The main view of the application
    private Stage stage; // The primary stage of the application

    /**
     * Constructor initializing the controller with stage, view, calendar model
     * and timer model
     */
    public Controller(Stage stage, App view, Calendar calendarModel, TimerModel timerModel) {
        this.stage = stage;
        this.view = view;
        this.calendarModel = calendarModel;
        this.timerModel = timerModel;
    }

    /**
     * Handle method to respond to ActionEvents
     */
    public void handle(ActionEvent e) {
        TimerView timerView = view.getAppScene().getLeftToolBar().getTimerView();
        TopToolBar topToolBar = view.getAppScene().getTopToolBar();

        // TimerView events
        // TODO : Exercice 3 - Q2
        if (e.getSource() == timerView.getKeyFrame()) { // get the keyFrame from TimerView
            timerModel.next();
        } else
            
        if (e.getSource() == timerView.getStart()) { // get the start button from TimerView
            //TODO : Exercice 3 - Q2
            // Help : How to run the timer
            if (timerView.getStart().getText().equals("Start")) {
            timerView.getTimeline().play();
            timerView.getStart().setText("Stop"); 
            timerView.getRestart().setDisable(false); 
            } 

            else {
                timerView.getTimeline().pause();
                timerView.getStart().setText("Start"); 
            }

        } else if (e.getSource() == timerView.getRestart()) { // get the reset button from TimerView
            // TODO : Exercice 3 - Q2
            // TODO : action of the reset button
            timerView.getTimeline().stop();
            timerModel.res();
            timerView.getStart().setText("Start");
            timerView.getStart().setDisable(false); 
            timerView.getRestart().setDisable(true);


        } else 
        if (e.getSource() == topToolBar.getPrevButton()) { // get the left arrow button from TopToolBar
            int currentMonth = calendarModel.getMonthNumber();
                
            if (currentMonth == 1) { 
                calendarModel.setYear(calendarModel.getYear() - 1); 
                calendarModel.setMonth(12); 
            } else {
                calendarModel.setMonth(currentMonth - 1);
            }
            updateCalendarView();

        } else if (e.getSource() == topToolBar.getNextButton()) { // get the right arrow button from TopToolBar
            int currentMonth = calendarModel.getMonthNumber();
    
            if (currentMonth == 12) { 
                calendarModel.setYear(calendarModel.getYear() + 1); 
                calendarModel.setMonth(1); 
            } else {
                calendarModel.setMonth(currentMonth + 1);
            }
            updateCalendarView();
            
        } else if (e.getSource() == topToolBar.getTodayMenu()) { // get the today button from TopToolBar
            calendarModel.setYear(calendarModel.getCurrentYear());
            calendarModel.setMonth(calendarModel.getCurrentMonthNumber());


            updateCalendarView();
        }
    }

    

    /**
     * TODO : Exercice 3 - Q2
     * Called whenever the TimerModel is modified to update the TimerView.
     *
     * @param ov the Observable that has changed (expected to be the TimerModel)
     * @see javafx.beans.InvalidationListener
     */
    public void invalidated(Observable ov) {
        // TODO : Exercice 3 - Q2
        TimerView timerView = view.getAppScene().getLeftToolBar().getTimerView();
        int minutes = timerModel.getMin();
        int secondes = timerModel.getSec();
        
        timerView.getMin().setText(String.format("%02d", minutes));
        timerView.getSec().setText(String.format("%02d", secondes));

    }

    /**
     * Update the calendar view and the top toolbar (month and year label)
     */
    private void updateCalendarView() {
        view.getAppScene().getCalendarScene().getChildren().clear();
        view.getAppScene().getCalendarScene().makeCalendar();
        view.getAppScene().getTopToolBar().setMonthLabel(calendarModel.getMonthName());
        view.getAppScene().getTopToolBar().setYearLabel(String.valueOf(calendarModel.getYear()));

    }

}
