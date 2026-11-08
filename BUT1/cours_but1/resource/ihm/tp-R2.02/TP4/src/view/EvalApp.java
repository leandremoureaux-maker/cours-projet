package view;

import java.io.IOException;

import controller.StudentSceneController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import model.entity.StudentList;
import model.entity.User;

public class EvalApp extends Application {

    private static Scene scene;

    // TODO : BONUS Exercice 4 - Q2
    private static StudentList studentList;

    private User user;

    @Override
    public void start(Stage stage) throws Exception {
        user = new User();
        // TODO : BONUS Exercice 4 - Q1
        studentList = new StudentList();

        // Initiate and add the application icon
        Image icon = new Image(getClass().getResourceAsStream("/assets/images/iut-vannes-logo-2020-hd.jpg"));
        stage.getIcons().add(icon);

        // Load the FXML file and create the scene
        FXMLLoader fxmlLoader;
        if (user.getIsConnected()) {
            fxmlLoader = getFXMLLoader("student_scene");
        } else {
            fxmlLoader = getFXMLLoader("connexion_form");
        }
        scene = new Scene(fxmlLoader.load(), 1200, 600);

        // Add CSS
        scene.getStylesheets().add(getClass().getResource("/assets/style/style.css").toExternalForm());

        stage.setTitle("Evaluations");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    /**
     * Load the root parent and update the view
     * Inject studentList if needed
     * 
     * @param fxmlLoader a FXMLLoader object
     * @throws IOException
     */
    public static void loadFXML(FXMLLoader fxmlLoader) throws IOException {
        // load the root parent
        Parent root = fxmlLoader.load();
        // retrieve the controller
        Object controller = fxmlLoader.getController();
        // if StudentSceneController, inject new StudentList
        if (controller instanceof StudentSceneController c) {
            // TODO : BONUS Exercice 4 - Q2
            c.setStudentList(studentList);
        }
        // update the view
        setRoot(root);
    }

    /**
     * Update the root parent of the main scene
     * 
     * @param root
     */
    public static void setRoot(Parent root) {
        scene.setRoot(root);
    }

    /**
     * Create a new FXMLLoader object
     * 
     * @param fxml the name of the fxml file (represent the view)
     * @return FXMLLoader object
     */
    public static FXMLLoader getFXMLLoader(String fxml) {
        return new FXMLLoader(EvalApp.class.getResource("/view/" + fxml + ".fxml"));
    }

    public static void main(String[] args) {
        launch(args);
    }
}