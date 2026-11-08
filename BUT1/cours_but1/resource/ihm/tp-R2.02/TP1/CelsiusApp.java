import javafx.application.Application;
import javafx.event.Event;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * Application convertisseur de Celsius à Fahrenheit
 * 
 * @author EVENAS H.
 */
public class CelsiusApp extends Application {

    private TextField tempTextField;
    private Label celsiusLabel;
    private Button convertButton;
    private Label fahrenheitLabel;

    @Override
    public void start(Stage stage) {
        GridPane pane = getCelsiusConverterPane();
        // Creer une Scene et la placer dans le stage
        Scene scene = new Scene(pane, 400, 100);
        stage.setTitle("Convertisseur de Celsius \u00E0 Fahrenheit");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    /**
     * Initialise le panneau du convertisseur
     */
    public GridPane getCelsiusConverterPane() {
        // Créer le panneau et ses propriétés
        GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        pane.setHgap(15);
        pane.setVgap(15);
        pane.setPadding(new Insets(20));
        // Initialiser les labels, textfields, etc...
        // Saisie température
        tempTextField = new TextField();
        tempTextField.setPrefWidth(100);
        tempTextField.setPromptText("Temp\u00E9rature");
        // Label celsius
        celsiusLabel = new Label("\u00B0 C");
        // Bouton pour convertir
        convertButton = new Button("Convertir");
        convertButton.setPrefWidth(100);
        // Label fahrenheit
        fahrenheitLabel = new Label("\u00B0 F");
        // Placer les noeuds à leurs positions (colonne , ligne)
        pane.add(tempTextField, 0, 0);
        pane.add(celsiusLabel, 1, 0);
        pane.add(convertButton, 0, 1);
        pane.add(fahrenheitLabel, 1, 1);

        convertButton.setOnAction(evt -> convertAction(evt));

        // TODO : à décommenter au moment demandé dans le TP
        pane.setOnKeyPressed(evt -> convertAction(evt));

        return pane;
    }

    /**
     * Permet d'afficher le type d'événement déclenché puis converti de Celsius à
     * Fahrenheit
     * 
     * @param evt événement déclenché
     */
    private void convertAction(Event evt) {
        if (tempTextField.getLength() > 0) {
            System.out.println("[convertAction] " + evt.getEventType().getName());
            int tempFahr = (int) ((Double.parseDouble(tempTextField.getText())) * 1.8 + 32);
            fahrenheitLabel.setText(tempFahr + " \u00B0 F");
        }
    }

}
