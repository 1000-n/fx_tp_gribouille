package iut.gon.gribouille;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.beans.property.SimpleDoubleProperty;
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
	
    private SimpleDoubleProperty prevX = new SimpleDoubleProperty(0);
    private SimpleDoubleProperty prevY = new SimpleDoubleProperty(0);;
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
		
		labelX.textProperty().bind(prevX.asString());
		labelY.textProperty().bind(prevY.asString());

		
		
	}
	
	public void onMousePressed(MouseEvent evt) {
        	prevX.set(evt.getX());
        	prevY.set(evt.getY());	
        	RadioMenuItem epaisseurSelected = (RadioMenuItem) epaisseur.getSelectedToggle();
        	Trace trace = new Trace(Integer.parseInt(epaisseurSelected.getText()), colorPicker.getId(), prevX.get(), prevY.get());
        	model.addFigure(trace);
	}
	
	public void onMouseDragged(MouseEvent evt) {
        	RadioMenuItem epaisseurSelected = (RadioMenuItem) epaisseur.getSelectedToggle();
			canvas.getGraphicsContext2D().strokeLine(prevX.get(), prevY.get(), evt.getX(), evt.getY());
			prevX.set(evt.getX());
			prevY.set(evt.getY());
			model.getFigures().get(model.getFigures().size()-1).addPoint(prevX.get(), prevY.get());
		
	}
	
	public void redessiner() {
		canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		for(Figure fig : model.getFigures()) {
			prevX.set(fig.getPoints().get(0).getX());
			prevY.set(fig.getPoints().get(0).getY());
			for(Point pts : fig.getPoints()) {
				canvas.getGraphicsContext2D().strokeLine(prevX.get(), prevY.get(), pts.getX(), pts.getY());
				prevX.set(pts.getX());
				prevY.set(pts.getY());
			}
		}
	}
	


}
