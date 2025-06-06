package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilCrayon extends Outil{

	public OutilCrayon(Controleur controlleur) {
		super(controlleur);
	}
	
	public void onMousePress(MouseEvent evt) {
    	controlleur.prevX.set(evt.getX());
    	controlleur.prevY.set(evt.getY());	
    	Trace trace = new Trace(controlleur.epaisseur.get(), controlleur.couleur.asString().get(), controlleur.prevX.get(), controlleur.prevY.get());
    	controlleur.model.addFigure(trace);
	}
	public void onMouseDrag(MouseEvent evt) {
		controlleur.dessinController.canvas.getGraphicsContext2D().strokeLine(controlleur.prevX.get(), controlleur.prevY.get(), evt.getX(), evt.getY());
		controlleur.prevX.set(evt.getX());
		controlleur.prevY.set(evt.getY());
		controlleur.model.getFigures().get(controlleur.model.getFigures().size()-1).addPoint(controlleur.prevX.get(), controlleur.prevY.get());
	}

}
