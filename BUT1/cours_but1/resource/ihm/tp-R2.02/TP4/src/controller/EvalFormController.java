package controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import model.entity.Evaluation;
import model.entity.Student;

public class EvalFormController {

    @FXML
    private TextField scoreTF;

    @FXML
    private TextField coeffTF;

    private Student student;

    public void setStudent(Student student) {
        this.student = student;
    }

    @FXML
    public void initialize() {
        // Validation NOTE
        scoreTF.setTextFormatter(new TextFormatter<>(change -> {
            String text = change.getControlNewText();
            if (text.matches("([0-1]?[0-9]?|20)(\\.[0-9]*)?")) {
                return change;
            }
            return null;
        }));

        // Validation COEFF
        coeffTF.setTextFormatter(new TextFormatter<>(change -> {
            String text = change.getControlNewText();
            if (text.matches("0*([1-9]?|10)")) {
                return change;
            }
            return null;
        }));
    }

    @FXML
    private void handleAdd() {
        float score = Float.parseFloat(scoreTF.getText());
        int coeff = Integer.parseInt(coeffTF.getText());
        student.add(new Evaluation(score, coeff));
        handleCancel();
    }

    @FXML
    private void handleCancel() {
        scoreTF.clear();
        coeffTF.clear();
    }
}