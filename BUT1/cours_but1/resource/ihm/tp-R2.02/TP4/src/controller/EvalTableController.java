package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import model.entity.Evaluation;
import model.entity.Student;

public class EvalTableController {

    @FXML
    private TableView<Evaluation> table;

    @FXML
    private TableColumn<Evaluation, Float> noteCol;

    @FXML
    private TableColumn<Evaluation, Integer> coeffCol;

    @FXML
    private TableColumn<Evaluation, Void> actionCol;

    private Student student;

    public void setStudent(Student student) {
        this.student = student;
        table.setItems(student.getEvaluations());
    }

    @FXML
    public void initialize() {

        noteCol.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getScore()));

        coeffCol.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getCoefficient()));

        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button deleteBtn = new Button("Supprimer");
            private final HBox pane = new HBox(deleteBtn);

            {
                deleteBtn.setOnAction(e -> {
                    Evaluation eval = getTableView().getItems().get(getIndex());
                    student.remove(eval);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }
}