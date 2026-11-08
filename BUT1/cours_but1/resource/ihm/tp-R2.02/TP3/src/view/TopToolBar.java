package view;

import models.*;
import controller.Controller;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.text.Font;
import models.Calendar;

/**
 * The TopToolBar class represents a toolbar for file-related actions.
 */
public class TopToolBar extends ToolBar {

    private Label monthLabel;
    private Label yearLabel;
    private Button previous;
    private Button next;
    private Button today;

    /**
     * Constructor for TopToolBar.
     *
     * @param controller The controller responsible for handling button actions.
     */
    public TopToolBar(Controller controller, Calendar model) {
        // Initialize elements in the TopToolBar        
        Label title = new Label("Mon Calendrier");
        title.setFont(new Font("Arial", 24));

        HBox hbox0 = new HBox();
        HBox.setHgrow(hbox0, Priority.ALWAYS);

        today = new Button("Aujourd'hui");
        today.setOnAction(controller);
        // TODO : Exercice 2 - Q2

        Region spacer = new Region();
        spacer.setMinWidth(40);

        previous = new Button("<");
        previous.setOnAction(controller);
        // TODO : Exercice 2 - Q2

        next = new Button(">");
        next.setOnAction(controller);
        // TODO : Exercice 2 - Q2
        

        monthLabel = new Label(model.getMonthName());
        monthLabel.setFont(new Font("Arial", 18));
        yearLabel = new Label(String.valueOf(model.getYear()));
        yearLabel.setFont(new Font("Arial", 18));
        HBox monthYearBox = new HBox(6);
        monthYearBox.setAlignment(Pos.CENTER);
        monthYearBox.setMinWidth(150);
        monthYearBox.setPrefWidth(150);
        monthYearBox.getChildren().addAll(monthLabel, yearLabel);

        HBox hbox = new HBox();
        HBox.setHgrow(hbox, Priority.ALWAYS);

        Menu dayMenu = new Menu("Jour");
        dayMenu.setDisable(true);
        Menu weekMenu = new Menu("Semaine");
        weekMenu.setDisable(true);
        Menu monthMenu = new Menu("Mois");
        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().addAll(dayMenu, weekMenu, monthMenu);

        // Add elements to the TopToolBar
        this.getItems().addAll(title, hbox0, today, spacer, previous, next, monthYearBox, hbox, menuBar);
    }

    public Label getMonthLabel() {
        return monthLabel;
    }

    public void setMonthLabel(String month) {
        monthLabel.setText(month);
    }

    public Label getYearLabel() {
        return yearLabel;
    }

    public void setYearLabel(String year) {
        yearLabel.setText(year);
    }

    public Button getPrevButton() {
        return previous;
    }

    public Button getNextButton() {
        return next;
    }

    public Button getTodayMenu() {
        return today;
    }

}
