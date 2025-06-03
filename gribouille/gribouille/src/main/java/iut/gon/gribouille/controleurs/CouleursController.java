package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.shape.Rectangle;

public class CouleursController {
	@FXML
    public Rectangle rectangle1;

    @FXML
    public Rectangle rectangle2;

    @FXML
    public Rectangle rectangle3;

    @FXML
    public Rectangle rectangle4;

    @FXML
    public Rectangle rectangle5;

    @FXML
    public Rectangle rectangle6;

    @FXML
    public Rectangle rectangle7;

    @FXML
    public Rectangle rectangle8;
    
    @FXML
    public ColorPicker colorPicker;
    
    private Controleur controleur;
    
	public void setControleur(Controleur controleur) {
		this.controleur = controleur;
	}
}
