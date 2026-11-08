//permet d'avoir au List de java
import java.util.List;
//permet d'avoir accès a la classe Application
import javafx.application.Application;
// permet d'avoir accès a la classe Scene
import javafx.scene.Scene;
// permet d'avoir accès a la classe Label
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.Priority;
// permet d'avoir accès a la classe StackPane
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
// permet d'avoir accès a la classe Stage
import javafx.stage.Stage;

// block de la class qui hérite de la classe Application de javaFX
public class HelloFX extends Application {
    
    
    // pour réecrire la fonction start de application dans notre class HelloFX
    @Override
    //fonction start de l'application
    public void start(Stage stage) {

        
        
        List<String> params = getParameters().getUnnamed();
        //q6
        /* 
        String message;
        if (!params.isEmpty()) {
            message = params.get(0);
        } else {
            message = "Aucun argument fourni";
        }
        */

        //q7
        /* 
        String texteComplet = "";

        for (String p : params) {
            texteComplet += p + "\n";
        }

        if (params.isEmpty()) {
            texteComplet = "Aucun argument fourni";
        }


        Label l = new Label(texteComplet);
        */

        //q8

        VBox vbox = new VBox();
        ListView list = new ListView();
        VBox.setVgrow(list, Priority.ALWAYS);
        vbox.getChildren().addAll(new Label("Names:"), list);


        //q5
        // version de java mises dans une variables string
        //String javaVersion = System.getProperty("java.version");
        // version de javaFX mises dans une variables string
        //String javafxVersion = System.getProperty("javafx.version");
        // implémente un label sous forme de texte qui affiche un Hellow avec la version de java et javaFX
        //Label l = new Label("Hello, JavaFX " + javafxVersion + ", running on Java " + javaVersion + ".");
        //permet de crée une page en 640 / 480
        Scene scene = new Scene(vbox, 640, 480);
        // permet de mettre en place la pages
        stage.setScene(scene);
        // permet d'afficher la pages
        stage.show();
    }

    // le main permetant de lancer la pages
    public static void main(String[] args) {
        launch(args);
    }

}
