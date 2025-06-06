package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.Outil;
import iut.gon.gribouille.OutilCrayon;
import iut.gon.gribouille.OutilEtoile;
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
    public Outil outil = new OutilCrayon(this);
    
    @FXML
    private MenusController menusController;

    @FXML
    private StatutController statutController;

    @FXML
    private CouleursController couleursController;

    @FXML
	public DessinController dessinController;
    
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
	
	public void onCrayon() {
		 this.outil = new OutilCrayon(this);
		 statutController.labelOutil.setText("Crayon");
	}
	
	public void onEtoile() {
		 this.outil = new OutilEtoile(this);
		 statutController.labelOutil.setText("Etoile");

	}
	
	public void onMousePressed(MouseEvent evt) {
		double x = evt.getX();
		double y = evt.getY();
    	dessinController.setEpaisseur(epaisseur.get());
    	dessinController.setCouleur(couleur.get());
		outil.onMousePress(x, y);
	}

	public void onMouseDragged(MouseEvent evt, Canvas canvas) {
		double x = evt.getX();
		double y = evt.getY();
		outil.onMouseDrag(x, y);
	}
	
	
	public void redessiner(Canvas canvas) {
		canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

		for(Figure fig : model.getFigures()) {
			prevX.set(fig.getPoints().get(0).getX());
			prevY.set(fig.getPoints().get(0).getY());
			for(Point pts : fig.getPoints()) {
		    	dessinController.setEpaisseur(fig.getEpaisseur());

				canvas.getGraphicsContext2D().strokeLine(prevX.get(), prevY.get(), pts.getX(), pts.getY());
				prevX.set(pts.getX());
				prevY.set(pts.getY());
			}
		}
	}
	
	public void setEpaisseur(int epaisseur) {
		this.epaisseur.set(epaisseur);
	}
	
	public void setCouleur(Color couleur) {
		this.couleur.set(couleur);
	}
	
	public void onKeyPressed(String text) {
		switch(text) {
		case "&":
			setEpaisseur(1);
			break;
		case "é":
			setEpaisseur(2);
			break;
		case "\"":
			setEpaisseur(3);
			break;
		case "'":
			setEpaisseur(4);
			break;
		case "(":
			setEpaisseur(5);
			break;
		case "-":
			setEpaisseur(6);
			break;
		case "è":
			setEpaisseur(7);
			break;
		case "_":
			setEpaisseur(8);
			break;
		case "ç":
			setEpaisseur(9);
			break;
		case "c":
			outil = new OutilCrayon(this);
			break;
		case "e":
			outil = new OutilEtoile(this);
			break;
		case "1":
			setCouleur(Color.valueOf(couleursController.rectangle1.getFill().toString()));
			break;
		case "2":
			setCouleur(Color.valueOf(couleursController.rectangle2.getFill().toString()));
			break;
		case "3":
			setCouleur(Color.valueOf(couleursController.rectangle3.getFill().toString()));
			break;
		case "4":
			setCouleur(Color.valueOf(couleursController.rectangle4.getFill().toString()));
			break;
		case "5":
			setCouleur(Color.valueOf(couleursController.rectangle5.getFill().toString()));
			break;
		case "6":
			setCouleur(Color.valueOf(couleursController.rectangle6.getFill().toString()));
			break;
		case "7":
			setCouleur(Color.valueOf(couleursController.rectangle7.getFill().toString()));
			break;
		case "8":
			setCouleur(Color.valueOf(couleursController.rectangle8.getFill().toString()));
			break;
		
		
		}
		
	}
}
