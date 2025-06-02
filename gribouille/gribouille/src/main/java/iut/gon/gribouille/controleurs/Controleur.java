package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.paint.Color;

public class Controleur {
	public final SimpleDoubleProperty prevX = new SimpleDoubleProperty(0);
	public final SimpleDoubleProperty prevY = new SimpleDoubleProperty(0);
	public final Dessin model;
    public Figure currentFig;
    public final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<Color>(Color.BLACK);
    public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);
    
    public Controleur(Dessin model) {
    	this.model = model;
    }
    
}
