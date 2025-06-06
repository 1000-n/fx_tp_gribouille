package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import javafx.scene.input.MouseEvent;

public abstract class Outil {
	
	protected Controleur controlleur;
	
	public Outil(Controleur controlleur) {
		this.controlleur = controlleur;
	}
	
	public void onMousePress(MouseEvent evt) {};
	public void onMouseDrag(MouseEvent evt) {};
}
