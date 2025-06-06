package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilCrayon extends Outil{

	public OutilCrayon(Controleur controlleur) {
		super(controlleur);
	}
	
	public void onMousePress(double x, double y) {

		controlleur.currentFig = new Trace(controlleur.epaisseur.get(), controlleur.couleur.asString().get(), x , y );
    	controlleur.model.addFigure(controlleur.currentFig);
    	controlleur.prevX.set(x);
    	controlleur.prevY.set(y);
    	controlleur.dessinController.setEpaisseur(controlleur.epaisseur.get());
    	
    	
	}
	public void onMouseDrag(double x, double y) {
		controlleur.dessinController.trace(controlleur.prevX.get(),controlleur.prevY.get(),x, y);
		controlleur.currentFig.addPoint(controlleur.prevX.get(), controlleur.prevY.get());
		controlleur.prevX.set(x);
		controlleur.prevY.set(y);
	}

}
