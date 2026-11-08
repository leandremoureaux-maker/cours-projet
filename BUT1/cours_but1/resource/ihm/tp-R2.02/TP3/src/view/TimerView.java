package view;


import controller.Controller;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.util.Duration;
import models.TimerModel;

/**
 * The TimerView class represents the timer view of the application, located in
 * the left toolbar
 */
public class TimerView extends FlowPane {

    private TimerModel model;

    // TODO : Exercice 3 - Q1 a)
    private Label min;
    private Label sec;

    // TODO : Exercice 3 - Q1 b)
    private Button start;
    private Button reset;

    // TODO : Exercice 3 - Q2
    private Timeline timeline;
    private KeyFrame keyFrame;

    /**
     * Constructs a TimerView object.
     *
     * @param controller The controller managing the scene's functionality
     * @param model The timer model
     */
    public TimerView(Controller controller, TimerModel model) {
        //Init model and listener
        this.model = model;

        // TODO : Exercice 3 - Q2
        // TODO : Add listeners
        
        model.getMinProperty().addListener(controller);
        model.getSecProperty().addListener(controller);

        // TODO : Exercice 3 - Q2
        // TODO : Initialize KeyFrame with the time and the controller instance
        keyFrame = new KeyFrame(Duration.seconds(1), controller);

        // TODO : Exercice 3 - Q2
        // Create a timeline for repeating action (Creates a Timeline with the provided key frames)
        timeline = new Timeline(keyFrame);
        timeline.setCycleCount(Timeline.INDEFINITE); // repeat indefinitely

        min = new Label("00");
        sec = new Label("00");

        start = new Button("Start");
        reset = new Button("Reset");

        HBox pane_timer = new HBox();
        pane_timer.setPadding(new Insets(11, 12, 13, 14));
        pane_timer.setAlignment(Pos.CENTER);

        // TODO : Exercice 3 - Q1 a)
        pane_timer.getChildren().addAll(min, new Label(":"), sec);

        GridPane pane_button = new GridPane();
        pane_button.setPadding(new Insets(11, 12, 13, 14));
        // TODO : Exercice 3 - Q1 b)
        start.setPrefWidth(60);
        // TODO : Exercice 3 - Q2
        start.setOnAction(controller);

        // TODO : Exercice 3 - Q1 b)
        reset.setPrefWidth(60);
        reset.setDisable(true);
        // TODO : Exercice 3 - Q2
        reset.setOnAction(controller);

        pane_button.add(start,1,0);
        pane_button.add(reset,1,1);

        this.getChildren().addAll(pane_timer, pane_button);
    }

    // TODO : Exercice 3 - Q1 a)
    public Label getMin(){
        return this.min;
    }

    public Label getSec(){
        return this.sec;
    }

    // TODO : Exercice 3 - Q1 b)
    public Button getStart(){
        return this.start;
    }

    public Button getRestart(){
        return this.reset;
    }

    // TODO : Exercice 3 - Q2
    

    public KeyFrame getKeyFrame(){
        return this.keyFrame;
    }

    public Timeline getTimeline(){
        return this.timeline;
    }


}
