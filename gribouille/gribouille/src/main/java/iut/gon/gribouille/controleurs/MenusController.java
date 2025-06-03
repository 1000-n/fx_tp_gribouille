package iut.gon.gribouille.controleurs;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.MenuBar;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;

public class MenusController {
	public @FXML MenuBar menu;
	
	@FXML
	public ToggleGroup epaisseur;
	
    @FXML
    public ToggleGroup outils;
    
    private Controleur controleur;
    
	public void setControleur(Controleur controleur) {
		this.controleur = controleur;
	}
	
	public void onQuitte() {
		if(controleur.onQuitter()) {
			Platform.exit();
		};
	}
}
