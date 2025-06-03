package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.Initializable;
import javafx.scene.paint.Color;

public class Controleur implements Initializable {
	public final SimpleDoubleProperty prevX = new SimpleDoubleProperty(0);
	public final SimpleDoubleProperty prevY = new SimpleDoubleProperty(0);
	public final Dessin model;
    public Figure currentFig;
    public final SimpleObjectProperty<Color> couleur = new SimpleObjectProperty<Color>(Color.BLACK);
    public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);
    
    public Controleur(Dessin model) {
    	this.model = model;
    }

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		MenusController menus = new MenusController();
		menus.setControleur(this);
		
		StatutController statut = new StatutController();
		statut.setControleur(this);
		
		CouleursController couleurs = new CouleursController();
		couleurs.setControleur(this);
		
		DessinController dessin = new DessinController();
		dessin.setControleur(this);
	}
    
	public boolean onQuitter() {
		if(!Dialogues.confirmation()) {
    		return false;
    	}
    	else return true;
	}
}
