package view;


import controller.Controller;
import javafx.geometry.Orientation;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import models.TimerModel;

/**
 * The FileToolBar class represents a toolbar for file-related actions. It
 * contains buttons for various file operations and provides a file chooser.
 */
public class LeftToolBar extends ToolBar {

    private TimerView timerView;
    private EventVBox eventVBox;

    /**
     * Constructor for LeftToolBar.
     *
     * @param controller The controller responsible for handling button actions.
     */
    public LeftToolBar(Controller controller, TimerModel model) {
        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.setPrefWidth(150);
        Label chronoLabel = new Label("Chronom\u00E8tre");
        chronoLabel.setFont(new Font("Arial", 20));
        timerView = new TimerView(controller, model);
        eventVBox = new EventVBox();
        vbox.getChildren().addAll(chronoLabel, timerView, new Separator(), eventVBox, new Separator());

        // Add the vbox to the FileToolBar
        this.getItems().add(vbox);
        this.setOrientation(Orientation.VERTICAL);
    }

    public TimerView getTimerView() {
        return timerView;
    }

    public EventVBox getEventVBox() {
        return eventVBox;
    }

}
