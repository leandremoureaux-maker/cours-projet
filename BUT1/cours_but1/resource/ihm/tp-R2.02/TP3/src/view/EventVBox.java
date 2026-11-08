package view;


import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class EventVBox extends VBox {

    public EventVBox() {
        this.setSpacing(10);
        this.setPrefWidth(150);

        Label eventLabel = new Label("\u00C9v\u00E9nement");
        eventLabel.setFont(new Font("Arial", 20));

        CheckBox cbx1 = new CheckBox("Famille");
        cbx1.setSelected(true);
        cbx1.setStyle("-fx-base:rgb(237, 227, 85)");
        CheckBox cbx2 = new CheckBox("Travail");
        cbx2.setSelected(true);
        cbx2.setStyle("-fx-base:rgb(143, 143, 138)");
        CheckBox cbx3 = new CheckBox("Sport");
        cbx3.setSelected(true);
        cbx3.setStyle("-fx-base:rgb(14, 176, 79)");
        CheckBox cbx4 = new CheckBox("D\u00E9tente");
        cbx4.setSelected(true);
        cbx4.setStyle("-fx-base:rgb(232, 20, 207)");
        CheckBox cbx5 = new CheckBox("Urgent");
        cbx5.setSelected(true);
        cbx5.setStyle("-fx-base: #e74034");

        this.getChildren().addAll(eventLabel, cbx1, cbx2, cbx3, cbx4, cbx5);
    }

}
