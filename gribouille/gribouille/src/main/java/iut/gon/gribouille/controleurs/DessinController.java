package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class DessinController {
	 @FXML
	 public Canvas canvas;
	 
	 @FXML
	 public Pane dessin;
	 
	 private Controleur controleur;
	 
	 public void setControleur(Controleur controleur) {
		 this.controleur = controleur;
	 }
	 
	 public void lienCanvasPane() {
		 canvas.heightProperty().bind(dessin.heightProperty());
		 canvas.widthProperty().bind(dessin.widthProperty());
		 
	 }
	 
	 public void effacer() {
		 canvas.getGraphicsContext2D().clearRect(0,0,canvas.getHeight(), canvas.getWidth());
	 }
	 
	 public void trace(double x1, double y1, double x2, double y2) {
		 canvas.getGraphicsContext2D().strokeLine(x1, y1, x2, y2);
	 }
	 
	 public void onMousePress(MouseEvent evt) {
		 
		 controleur.onMousePressed(evt);
	 }
	 
	 public void onMouseDrag(MouseEvent evt) {
		 controleur.onMouseDragged(evt, this.canvas);
	 }
	 
	 public void setEpaisseur(int epaisseur) {
		 canvas.getGraphicsContext2D().setLineWidth(epaisseur);
	 }
	 
	 public void setCouleur(Color c) {
		 canvas.getGraphicsContext2D().setStroke(c);
	 }
}
