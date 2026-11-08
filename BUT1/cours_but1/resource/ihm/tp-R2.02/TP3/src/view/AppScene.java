package view;

import controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.layout.BorderPane;
import models.Calendar;
import models.TimerModel;

/**
 * The AppScene class represents the main scene of the application,
 * containing a calendar scene in center, a left toolbar and a top toolbar.
 */
public class AppScene extends BorderPane {

    private CalendarScene calendarScene;
    private LeftToolBar leftToolBar;
    private TopToolBar topToolBar;

    /**
     * Constructs a AppScene object.
     *
     * @param controller        The controller managing the scene's functionality
     * @param calendarModel     The calendar object for calendar data
     * @param timerModel        The timer object for timer data
     */
    public AppScene(Controller controller, Calendar calendarModel, TimerModel timerModel) {

        // Initialize calendar scene, left toolbar and top toolbar.
        this.calendarScene = new CalendarScene(calendarModel);
        this.leftToolBar = new LeftToolBar(controller, timerModel);
        this.topToolBar = new TopToolBar(controller, calendarModel);

        // Set margins and positions for the components within the border pane
        this.setTop(topToolBar);
        
        
        this.setCenter(calendarScene);
        BorderPane.setMargin(calendarScene, new Insets(50, 50, 50, 50));

        this.setLeft(leftToolBar);
    }

    /**
     * Retrieves the left toolbar
     *
     * @return The left toolbar
     */
    public LeftToolBar getLeftToolBar() {
        return leftToolBar;
    }

    /**
     * Retrieves the calendar scene
     *
     * @return The calendar scene
     */
    public CalendarScene getCalendarScene() {
        return calendarScene;
    }

    /**
     * Retrieves the top toolbar
     *
     * @return The top toolbar
     */
    public TopToolBar getTopToolBar() {
        return topToolBar;
    }
}
