package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.modele.Etoile;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilEtoile extends Outil{

	public OutilEtoile(Controleur controlleur) {
		super(controlleur);

	}
	public void onMousePress(MouseEvent evt) {
    	controlleur.prevX.set(evt.getX());
    	controlleur.prevY.set(evt.getY());	
    	Etoile etoile = new Etoile(controlleur.epaisseur.get(), controlleur.couleur.asString().get(), controlleur.prevX.get(), controlleur.prevY.get());
    	controlleur.model.addFigure(etoile);
	}
	public void onMouseDrag(MouseEvent evt) {
		controlleur.dessinController.canvas.getGraphicsContext2D().strokeLine(controlleur.prevX.get(), controlleur.prevY.get(), evt.getX(), evt.getY());
		controlleur.prevX.set(evt.getX());
		controlleur.prevY.set(evt.getY());
		controlleur.model.getFigures().get(controlleur.model.getFigures().size()-1).addPoint(controlleur.prevX.get(), controlleur.prevY.get());
		for(int i = 0; i<5; i++) {
			
			double deltaX = evt.getX() - controlleur.prevX.get();
			double deltaY = evt.getY() - controlleur.prevY.get();
			double angle = Math.atan2(deltaY, deltaX);
			double angleSuivant = angle + Math.toRadians(60);
			double longueur = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
			double finX2 = controlleur.prevX.get() + longueur * Math.cos(angleSuivant);
		    double finY2 = controlleur.prevY.get() + longueur * Math.sin(angleSuivant);
			controlleur.model.getFigures().get(controlleur.model.getFigures().size()-1).addPoint(controlleur.prevX.get(), controlleur.prevY.get());
			controlleur.dessinController.canvas.getGraphicsContext2D().strokeLine(controlleur.prevX.get(), controlleur.prevY.get(), finX2, finY2);
		    controlleur.prevX.set(evt.getX());
		    controlleur.prevY.set(evt.getY());
			controlleur.model.getFigures().get(controlleur.model.getFigures().size()-1).addPoint(controlleur.prevX.get(), controlleur.prevY.get());

		    
		    
		}
	}

}