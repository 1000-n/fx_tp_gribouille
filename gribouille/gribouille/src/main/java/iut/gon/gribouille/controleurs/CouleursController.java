package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ColorPicker;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class CouleursController implements Initializable{
	
	public Rectangle prevRec;
	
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
    
    @FXML
    public VBox colorBox;
    
    private Controleur controleur;
    
	public void setControleur(Controleur controleur) {
		this.controleur = controleur;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		colorBox.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
			if(e.getTarget().getClass().equals(Rectangle.class)) {
				Rectangle recSelectionne = (Rectangle) e.getTarget();
				controleur.setCouleur(Color.valueOf(recSelectionne.getFill().toString()));
				recSelectionne.setArcWidth(10);
				recSelectionne.setArcHeight(10);
				recSelectionne.setStrokeWidth(5);
				
				if(!(prevRec == null)&&!prevRec.equals(recSelectionne)) {
					prevRec.setArcWidth(5);
					prevRec.setArcHeight(5);
					prevRec.setStrokeWidth(1);
				}
				prevRec = recSelectionne;
				
			}
			else {
				e.consume();
			}
		});
		
	}
	
	
	
}
