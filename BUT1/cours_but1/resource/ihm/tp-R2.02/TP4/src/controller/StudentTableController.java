package controller;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import model.entity.Student;
import model.entity.StudentList;
import view.EvalApp;

public class StudentTableController {

    private StudentList studentList;

    @FXML
    private TableView<Student> table;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    private TableColumn<Student, String> firstNameCol;

    @FXML
    private TableColumn<Student, Float> avgCol;

    @FXML
    private TableColumn<Student, Void> actionCol;

    @FXML
    public void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        avgCol.setCellValueFactory(new PropertyValueFactory<>("average"));

        actionCol.setCellFactory(col -> new TableCell<>() {

            private final Button evalBtn = new Button("Notes");
            private final Button deleteBtn = new Button("Supprimer");
            private final HBox pane = new HBox(5, evalBtn, deleteBtn);

            {
                evalBtn.setOnAction(e -> {
                    Student student = getTableView().getItems().get(getIndex());
                    try {
                        openEvalScene(student);
                    } catch (IOException e1) {
                        e1.printStackTrace();
                    }
                });

                deleteBtn.setOnAction(e -> {
                    Student student = getTableView().getItems().get(getIndex());
                    studentList.removeStudent(student);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });

    }

    private void openEvalScene(Student student) throws IOException {
        FXMLLoader fxmlLoader = EvalApp.getFXMLLoader("eval_scene");
        // load the root parent
        Parent root = fxmlLoader.load();
        // retrieve the controller
        Object controller = fxmlLoader.getController();
        // if EvalSceneController, inject selected student in table
        if (controller instanceof EvalSceneController c) {
            c.setStudent(student);
        }
        // update the view
        EvalApp.setRoot(root);
    }

    // TODO : BONUS Exercice 4 - Q2
    public void setStudentList(StudentList studentList) {
        this.studentList = studentList;
        table.setItems(studentList.getStudents());
    }
}