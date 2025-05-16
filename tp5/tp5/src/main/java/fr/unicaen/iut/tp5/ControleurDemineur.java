package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;


import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class ControleurDemineur implements Initializable{
	private ModeleDemineur modele;
	private @FXML ToggleGroup difficulte;
	private @FXML TextField tfNbInconnues;
	private @FXML TextField tfNbMarques;
	private @FXML GridPane gridPane;
	
	public ControleurDemineur() {
	}
	
	public ControleurDemineur(ModeleDemineur modele) {
		this.modele = modele;
	}
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		tfNbInconnues.textProperty().bind(modele.nbInconnuesProperty().asString());
		tfNbMarques.textProperty().bind(modele.nbMarquesProperty().asString());
		difficulte.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
			initGrille(difficulte.getSelectedToggle().getUserData().toString());
		});


	}


	private void initGrille(String userData) {
		gridPane.getRowConstraints().clear();
		gridPane.getColumnConstraints().clear();
		int[] tab = ModeleDemineur.parseUserData(userData);
		this.modele.setTaille(tab[0],tab[1],tab[2]);
		for(int i = 0; i< tab[0]; i++) {
			gridPane.getColumnConstraints().add(new ColumnConstraints(32));
		}
		for(int i = 0; i< tab[1]; i++) {
			gridPane.getRowConstraints().add(new RowConstraints(32));
		}
		
	}

}
