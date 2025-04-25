package iut.gon.tp3;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class GrilleController implements Initializable{
	private @FXML GridPane grille;
	private Label[][] etiquettes = new Label[3][3];

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		grille.setStyle("-fx-background-color: hotpink");
		
		for(int i = 0; i < 3; i++ ) {
			for(int j = 0; j < 3; j++) {
				etiquettes[i][j] = new Label(String.format("L%dC%d", j, i));
				grille.add(etiquettes[i][j], i, j);
			}
		}
	}
}
