package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;

public class DessinController {
	 @FXML
	 public Canvas canvas;
	 
	 @FXML
	 public Pane pane;
	 
	 private Controleur controleur;
	 
		public void setControleur(Controleur controleur) {
			this.controleur = controleur;
		}
	 
}
