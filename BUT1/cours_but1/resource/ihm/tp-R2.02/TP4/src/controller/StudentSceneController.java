package controller;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import model.entity.StudentList;
import view.EvalApp;

public class StudentSceneController {

    // TODO : BONUS Exercice 4 - Q2
    private StudentList studentList;

    @FXML
    private StudentTableController tableIncludeController;
    @FXML
    private StudentFormController formIncludeController;

    @FXML
    public void initialize() {
        System.out.println("[StudentSceneController] initialize");
    }

    @FXML
    private void disconnect() throws IOException {
        FXMLLoader fxmlLoader = EvalApp.getFXMLLoader("connexion_form");
        EvalApp.loadFXML(fxmlLoader);
    }

    @FXML
    private void handleClear() {
        this.studentList.clearList();
    }

    // TODO : BONUS Exercice 4 - Q2
    public void setStudentList(StudentList studentList) {
        this.studentList = studentList;

        tableIncludeController.setStudentList(studentList);
        formIncludeController.setStudentList(studentList);
    }
}
