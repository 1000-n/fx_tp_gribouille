package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuBar;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;

public class MenusController implements Initializable {
	public @FXML MenuBar menu;
	
	@FXML
	public ToggleGroup epaisseur;
	
    @FXML
    public ToggleGroup outils;
    
    @FXML
	public RadioMenuItem radioMenuCrayon;
	
    @FXML
	public RadioMenuItem radioMenuEtoile;
    
    private Controleur controleur;
    
	public void setControleur(Controleur controleur) {
		this.controleur = controleur;
	}
	
	public void onQuitte() {
		if(controleur.onQuitter()) {
			Platform.exit();
		};
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		outils.selectedToggleProperty().addListener((ob, oldV, newV) ->{
			if(newV == radioMenuEtoile) {
				controleur.onEtoile();
			}
			else {
				controleur.onCrayon();
			}
			
		});
		
		
		epaisseur.selectedToggleProperty().addListener((ob, oldV, newV) -> {
			controleur.epaisseur.set(Integer.parseInt(((RadioMenuItem) newV).getText()));
		});
	}
	
}
