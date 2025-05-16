package iut.gon.tp3;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

public class GrilleController implements Initializable{
	private @FXML GridPane grille;
	private Label[][] etiquettes = new Label[3][3];
	private GrilleModel model;
	
	public GrilleController(GrilleModel model) {
		this.model = model;
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		grille.setStyle("-fx-background-color: seashell");
		model.remplirGrille();
		for(int i = 0; i < 3; i++ ) {
			for(int j = 0; j < 3; j++) {
				Label lab = new Label();
				lab.textProperty().bind(model.getCase(j, i));
				int lig = i;
				int col = j;
				lab.setOnMouseClicked((MouseEvent e) -> model.setCase(col, lig, "Bonjour"));
				lab.setMaxSize(1000, 1000);
				lab.setAlignment(Pos.CENTER);
				grille.add(lab, i, j);
				etiquettes[i][j] = lab;
			}
		}
	}
}
