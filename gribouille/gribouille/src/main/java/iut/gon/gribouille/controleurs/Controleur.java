package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class Controleur implements Initializable {
	public final SimpleDoubleProperty prevX = new SimpleDoubleProperty(0);
	public final SimpleDoubleProperty prevY = new SimpleDoubleProperty(0);
	public Dessin model;
    public Figure currentFig;
    public final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<Color>(Color.BLACK);
    public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);
    
    @FXML
    private MenusController menusController;

    @FXML
    private StatutController statutController;

    @FXML
    private CouleursController couleursController;

    @FXML
    private DessinController dessinController;
    
    public Controleur(Dessin model) {
    	this.model = model;
    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {

		menusController.setControleur(this);
		statutController.setControleur(this);
		couleursController.setControleur(this);
		dessinController.setControleur(this);
		
		dessinController.canvas.heightProperty().bind(dessinController.dessin.heightProperty());
		dessinController.canvas.widthProperty().bind(dessinController.dessin.widthProperty());
		dessinController.canvas.heightProperty().addListener(ob -> {
			redessiner(dessinController.canvas);
		});
		dessinController.canvas.widthProperty().addListener(ob -> {
			redessiner(dessinController.canvas);
		});
		
		statutController.labelX.textProperty().bind(prevX.asString());
		statutController.labelY.textProperty().bind(prevY.asString());
		
		statutController.labelEpaisseur.textProperty().bind(epaisseur.asString());
		statutController.labelCouleur.textProperty().bind(couleur.asString());
		
	}
    
	public boolean onQuitter() {
		if(!Dialogues.confirmation()) {
    		return false;
    	}
    	else return true;
	}
	
	public void onMousePressed(MouseEvent evt) {
    	prevX.set(evt.getX());
    	prevY.set(evt.getY());	
    	Trace trace = new Trace(epaisseur.get(), couleur.asString().get(), prevX.get(), prevY.get());
    	model.addFigure(trace);
	}

	public void onMouseDragged(MouseEvent evt, Canvas canvas) {
		canvas.getGraphicsContext2D().strokeLine(prevX.get(), prevY.get(), evt.getX(), evt.getY());
		prevX.set(evt.getX());
		prevY.set(evt.getY());
		model.getFigures().get(model.getFigures().size()-1).addPoint(prevX.get(), prevY.get());
	}
	
	
	public void redessiner(Canvas canvas) {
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
