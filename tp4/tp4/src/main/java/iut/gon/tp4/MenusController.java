package iut.gon.tp4;

import java.io.IOException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.MenuBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

public class MenusController {
	
	  private GrilleModel modele;
	  private Scores table;
	  
	  private @FXML MenuBar menu;



	public void setParams(GrilleModel grille, Scores scores) {
		this.modele = grille;
		this.table = scores;
	}

	 @FXML
	  public void onMenuNouvelle(ActionEvent evt) {
	    modele.nouvellePartie();
	  }
	  @FXML
	  public void onMenuTable(ActionEvent evt) {
	    //TODO appeler la table des scores
		  

		  FXMLLoader loader = new FXMLLoader(GrilleController.class.getResource("table.fxml"));
		  
		try {
			  BorderPane nvelleRacine = loader.load();
			  TableController controller = loader.getController();  
			  controller.setScores(table); 
			  menu.getScene().setRoot(nvelleRacine);
			  
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	  }

	  @FXML
	  public void onMenuQuitter(ActionEvent evt) {
	    Platform.exit();
	  }
}
