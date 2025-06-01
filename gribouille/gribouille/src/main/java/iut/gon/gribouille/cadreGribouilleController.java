package iut.gon.gribouille;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class cadreGribouilleController implements Initializable{
	
    private double prevX;
    private double prevY;
    private Dessin model;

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

    public cadreGribouilleController(Dessin model) {
    	this.model = model;
    }
    
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		canvas.heightProperty().bind(pane.heightProperty());
		canvas.widthProperty().bind(pane.widthProperty());
		canvas.heightProperty().addListener(ob -> {
			for(Figure fig : model.getFigures()) {
				redessiner();
			}
		});
		canvas.widthProperty().addListener(ob -> {
			for(Figure fig : model.getFigures()) {
				redessiner();
			}
		});
		
	}
	
	public void onMousePressed(MouseEvent evt) {
        	prevX = evt.getX();
        	prevY = evt.getY();	
        	RadioMenuItem epaisseurSelected = (RadioMenuItem) epaisseur.getSelectedToggle();
        	Trace trace = new Trace(Integer.parseInt(epaisseurSelected.getText()), colorPicker.getId(), prevX, prevY);
        	model.addFigure(trace);
	}
	
	public void onMouseDragged(MouseEvent evt) {
        	RadioMenuItem epaisseurSelected = (RadioMenuItem) epaisseur.getSelectedToggle();
			canvas.getGraphicsContext2D().strokeLine(prevX, prevY, evt.getX(), evt.getY());
			prevX = evt.getX();
			prevY = evt.getY();
			model.getFigures().get(model.getFigures().size()-1).addPoint(prevX, prevY);
		
	}
	
	public void redessiner() {
		canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		for(Figure fig : model.getFigures()) {
			prevX = fig.getPoints().get(0).getX();
			prevY = fig.getPoints().get(0).getY();
			for(Point pts : fig.getPoints()) {
				canvas.getGraphicsContext2D().strokeLine(prevX, prevY, pts.getX(), pts.getY());
				prevX = pts.getX();
				prevY = pts.getY();
			}
		}
	}
	


}
