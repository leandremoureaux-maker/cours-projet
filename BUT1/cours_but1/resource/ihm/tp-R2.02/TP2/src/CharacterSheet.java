import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
//---------------------------------------------//
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * make a page to create a CharacterSheet and save it or load one that you have the file on you're computer
 * @author Moureaux.L
 */
public class CharacterSheet extends Application {
    /**
     * name field
     */
    private TextField nameField;
    /**
     * species field
     */
    private TextField speciesField;
    /**
     * stats fields (in a list)
     */
    private TextField[] statsFields;

    /**
     * Initializes the main layout and starts the application.
     * @param stage The primary stage for the application.
     */
    @Override
    public void start(Stage stage){
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(15));
        
        startScene(stage, bp);
        HBox top = initButtons();
        VBox center = initCenter();
        GridPane stats = initStats();
        GridPane id = initld();
        center.getChildren().addAll(stats,id);
        bp.setTop(top);
        bp.setCenter(center);
    }


    /**
     * make and return a GridPane with all the stats of the character
     * @return Grid GridPane with all the stats of the Character
     */
    private GridPane initStats (){
        String[] names = {"CON","FOR","DEX","INT","SAG","CHA"};
        GridPane grid = new GridPane();

        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10, 0, 10, 0));
        
        statsFields = new TextField[names.length];
        for (int i = 0; i < names.length; i++) {
            Label label = new Label(names[i]); 
            TextField field = new TextField(); 
            field.setPrefWidth(60);
            statsFields[i] = field; 
            int col = (i % 3) * 2;
            int row = i / 3; 
            grid.add(label, col, row); 
            grid.add(field, col + 1, row); 
        }
        return grid;
    }


    /**
     * make and return an HBox containing 2 buttons and set the action that make the buttons
     * @return pane HBox containing 2 Button
     */
    private HBox initButtons (){
        HBox pane = new HBox();
        pane.setSpacing(10);
        pane.setPadding(new Insets(0, 0, 15, 0));
        
        Button chargButton = new Button("CHARGEEEEEER!!!!");
        Button saveButton = new Button("sauvegarder");
        pane.getChildren().addAll(chargButton,saveButton);
        chargButton.setOnAction(evt -> loadCharacter());
        saveButton.setOnAction(evt -> saveCharacter());
        return pane;
    }


    /**
     * make and return a VBox that conain all the element in the center of the page
     * @return box VBox that contain all the element in the center
     */
    private VBox initCenter(){
        VBox box = new VBox();
        box.setSpacing(15);
        return box;
    }


    /**
     * make and return the GridPane for the name and the Species of the Character
     * @return grid Gripane containing the field for the name and the species
     */
    private GridPane initld (){
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        nameField = new TextField();
        speciesField = new TextField();
        Label nameLabel = new Label("name");
        Label SpeciesLabel = new Label("Species");

        grid.add(nameLabel,1,0);
        grid.add(nameField,2,0);
        grid.add(SpeciesLabel,3,0);
        grid.add(speciesField,4,0);
        
        return grid;
    } 


    /**
     * Sets up and displays the application window.
     * @param stage The main window.
     * @param bp    The layout pane containing the UI elements.
     */
    private void startScene(Stage stage, BorderPane bp){
        Scene scene = new Scene(bp, 400, 100);
        stage.setTitle("CharacterSheet");
        stage.setScene(scene);
        stage.show();
        
    }


    /**
     * méthode allowing you to load a CharacterSheet that you have the files 
     */
    private void loadCharacter() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Ouvrir un personnage");

        File file = chooser.showOpenDialog(nameField.getScene().getWindow());

        if (file != null) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                nameField.setText(reader.readLine());
                speciesField.setText(reader.readLine());
                for (int i = 0; i < statsFields.length; i++) {
                    String statValue = reader.readLine();
                    if (statValue != null) {
                        statsFields[i].setText(statValue);
                    }
                }
                System.out.println("Personnage chargé avec succès.");

            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }
    }


    /**
     * méthode allowing you to save you're CharacterSheet that you have created
     */
    private void saveCharacter() {
        String name = nameField.getText();
        String species = speciesField.getText();
        String fileName = name.toLowerCase().replaceAll("[^a-z0-9]", "_");
        if (fileName.isEmpty()) {
            fileName = "unnamed_character";
        }
        File directory = new File("../saves");
        if (!directory.exists()) {
            directory.mkdir();
        }
        File file = new File(directory, fileName + ".txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(name);
            writer.newLine();
            writer.write(species);
            writer.newLine();

            for (TextField field : statsFields) {
                writer.write(field.getText());
                writer.newLine();
            }

            System.out.println("Personnage sauvegardé");
            
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }


    /**
     * main is a method that start the application
     * @param args argument
     */
    public static void main(String[] args) {
        launch();
    }
}
