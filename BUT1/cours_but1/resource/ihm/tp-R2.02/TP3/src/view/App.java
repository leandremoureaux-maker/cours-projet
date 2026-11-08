package view;

import controller.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.Calendar;
import models.TimerModel;

// Main application class
public class App extends Application {

    private Controller controller; // Controller instance
    private Calendar calendarModel; // Calendar model instance
    private TimerModel timerModel; // Timer model instance
    private AppScene appScene; // App scene instance

    // Start method, entry point of the JavaFX application
    @Override
    public void start(Stage stage) {
        // Initialize models
        calendarModel = new Calendar();
        timerModel = new TimerModel();

        // Initialize controller with stage, this application instance, calendar model
        // and timer model
        controller = new Controller(stage, this, calendarModel, timerModel);
        // Initialize app scene with controller, calendar model and timer model
        appScene = new AppScene(controller, calendarModel, timerModel);

        // Create a new scene with the app scene as root node, set dimensions and show
        Scene scene = new Scene(appScene, 1200, 600);
        stage.setTitle("Calendrier");
        stage.setScene(scene);
        // set the stage to the maximum size (fullScreen)
        stage.setMaximized(true);
        // stage.setResizable(false);
        stage.show();
    }

    // Getter for the app scene
    public AppScene getAppScene() {
        return appScene;
    }

    // Main method to launch the application
    public static void main(String args[]) {
        launch();
    }
}
