package controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import model.entity.Student;
import model.entity.StudentList;

public class StudentFormController {

    private StudentList studentList;

    @FXML
    private TextField nameTF;

    @FXML
    private TextField firstNameTF;

    @FXML
    private void handleAdd() {
        String lastname = nameTF.getText();
        String firstname = firstNameTF.getText();
        if (!(lastname.isEmpty() && firstname.isEmpty())) {
            studentList.addStudent(new Student(lastname, firstname));
            handleCancel();
        }
    }

    @FXML
    private void handleCancel() {
        nameTF.clear();
        firstNameTF.clear();
    }

    public void setStudentList(StudentList studentList) {
        this.studentList = studentList;
    }
}