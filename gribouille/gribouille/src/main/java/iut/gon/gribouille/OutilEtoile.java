package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.modele.Etoile;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilEtoile extends Outil{
	
	private double centreX;
	private double centreY;

	public OutilEtoile(Controleur controlleur) {
		super(controlleur);

	}
	public void onMousePress(double x, double y) {
		this.centreX = x;
        this.centreY = y;
        controlleur.currentFig = new Trace(controlleur.epaisseur.get(), controlleur.couleur.asString().get(),x, y );
        controlleur.model.addFigure(controlleur.currentFig);
    	controlleur.dessinController.setEpaisseur(controlleur.epaisseur.get());

	}
	
	
	public void onMouseDrag(double x, double y) {
		
        controlleur.dessinController.trace(centreX, centreY, x, y);
        controlleur.currentFig.addPoint(centreX, centreY);
        controlleur.currentFig.addPoint(x, y);
        
	}

}