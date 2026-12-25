package hust.soict.cs.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    @FXML
    private RadioButton penButton;

    @FXML
    private RadioButton eraserButton;

    @FXML
    private ToggleGroup toolGroup;

    private Color currentColor = Color.BLACK;

    @FXML
    void initialize() {
        penButton.setSelected(true);
    }

    @FXML
    void penButtonPressed(ActionEvent event) {
        currentColor = Color.BLACK;
    }

    @FXML
    void eraserButtonPressed(ActionEvent event) {
        currentColor = Color.WHITE;
    }

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        Circle newCircle = new Circle(event.getX(), event.getY(), 4, currentColor);
        drawingAreaPane.getChildren().add(newCircle);
    }

}


