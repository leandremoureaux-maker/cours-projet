package controller;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import model.entity.Student;
import view.EvalApp;

public class EvalSceneController {

    @FXML
    private Label studentNameLabel;

    @FXML
    private EvalTableController evalTableIncludeController;
    @FXML
    private EvalFormController evalFormIncludeController;

    private Student student;

    @FXML
    private void handleBack() throws IOException {
        FXMLLoader fxmlLoader = EvalApp.getFXMLLoader("student_scene");
        EvalApp.loadFXML(fxmlLoader);
    }

    public void setStudent(Student student) {
        this.student = student;
        studentNameLabel.setText("Notes de "+student.getFirstName() + " " + student.getName());
        evalTableIncludeController.setStudent(student);
        evalFormIncludeController.setStudent(student);
    }
}