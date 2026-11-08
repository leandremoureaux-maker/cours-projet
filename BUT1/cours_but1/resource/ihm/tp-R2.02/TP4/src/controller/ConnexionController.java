package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import model.dao.UserDAO;
import view.EvalApp;

public class ConnexionController {

    @FXML
    private TextField emailField;

    @FXML
    private Label infoLabel;

    @FXML
    private Button connectBtn;

    @FXML
    private PasswordField passwordField;

    @FXML
    public void initialize() {
        System.out.println("[ConnexionController] initialize");
        connectBtn.disableProperty().bind(
                emailField.textProperty().isEmpty()
                        .or(passwordField.textProperty().isEmpty()));
    }

    @FXML
    private void connect() throws IOException, SQLException {
        String email = emailField.getText();
        String password = passwordField.getText();

        boolean valid = true;
        // TODO: Exercice 3 - Q3
        // Vérification e-mail valide
        // valid &= validateField(emailField);

        if (valid) {
            UserDAO userDAO = new UserDAO();
            // TODO : Exercice 2 - Q3
            Connection con = userDAO.isConnected();
            
            if (con != null) {
                System.out.println("Connexion reussie vers la bdd !");
                // TODO : Exercice 2 - Q3
                // Retrieve the fxml file - TODO : need to go to the list of Student view
                FXMLLoader fxmlLoader = EvalApp.getFXMLLoader("student_form");
                // Update the scene with the 
                EvalApp.loadFXML(fxmlLoader);
            } else {
                infoLabel.setText("E-mail ou mot de passe incorrect !");
                setError(emailField);
                setError(passwordField);
            }
        }
    }

    private boolean validateField(TextInputControl field) {
        if (field.getText().isEmpty()) {
            setError(field);
            return false;
        } else {
            setSuccess(field);
            return true;
        }
    }

    private void setError(Control field) {
        field.setStyle("-fx-border-color: red;");
    }

    private void setSuccess(Control field) {
        field.setStyle("-fx-border-color: green;");
    }
}