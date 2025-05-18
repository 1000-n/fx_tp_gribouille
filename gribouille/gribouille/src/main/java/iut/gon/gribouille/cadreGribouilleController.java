package iut.gon.gribouille;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class cadreGribouilleController implements Initializable{

    @FXML
    private Canvas canvas;

    @FXML
    private ColorPicker colorPicker;

    @FXML
    private ToggleGroup epaisseur;

    @FXML
    private Label labelEpaisseur;

    @FXML
    private Label labelX;

    @FXML
    private Label labelY;

    @FXML
    private ToggleGroup outils;

    @FXML
    private Pane pane;

    @FXML
    private Rectangle rectangle1;

    @FXML
    private Rectangle rectangle2;

    @FXML
    private Rectangle rectangle3;

    @FXML
    private Rectangle rectangle4;

    @FXML
    private Rectangle rectangle5;

    @FXML
    private Rectangle rectangle6;

    @FXML
    private Rectangle rectangle7;

    @FXML
    private Rectangle rectangle8;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		canvas.heightProperty().bind(pane.heightProperty());
		canvas.widthProperty().bind(pane.widthProperty());
		
	}

}
