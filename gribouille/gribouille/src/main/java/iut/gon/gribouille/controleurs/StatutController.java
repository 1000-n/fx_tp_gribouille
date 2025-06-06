package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class StatutController {
	@FXML
	public Label labelEpaisseur;
	
	@FXML
	public Label labelCouleur;
	
	@FXML
	public Label labelOutil;

    @FXML
    public Label labelX;

    @FXML
    public Label labelY;
    
    private Controleur controleur;

	public void setControleur(Controleur controleur) {
		this.controleur = controleur;
	}

}
