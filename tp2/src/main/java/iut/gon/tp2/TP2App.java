package iut.gon.tp2;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class TP2App extends Application {

  private BorderPane contenu;
  private ListView<String> gauche;
  private ListView<String> droite;
  private Button versGauche;
  private Button versDroite;
  private Button retireTout;
  private Button ajouteTout;

  @Override
  public void start(Stage stage) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(TP2App.class.getResource("Tp2.fxml"));
    contenu = fxmlLoader.load();
    Scene scene = new Scene(contenu);
    extraitIds(scene);

    prepareMenus((MenuBar) scene.lookup("#menus"));
    prepareListe();
    prepareBoutons();
    prepareFermeture(stage);

    stage.setTitle("Gestion de groupe");
    stage.setScene(scene);
    stage.show();
  }

  /** Prépare la fenêtre pour demander confirmation avant fermeture */
  private void prepareFermeture(Stage stage) {
	Alert alert = new Alert( Alert.AlertType.CONFIRMATION, "Voulez vous fermer l'application ?", ButtonType.YES, ButtonType.NO);
    stage.setOnCloseRequest(event -> {
    	if(alert.showAndWait().orElse(ButtonType.NO)!=ButtonType.YES) {
    		event.consume();
    	}
    });
  }

  /** Prépare les actions des boutons */
  private void prepareBoutons() {
    ajouteTout.setOnAction(this::onAjouteTout);
    retireTout.setOnAction(this::onRetireTout);
    versDroite.addEventHandler(ActionEvent.ACTION, (event) -> {
    	if(gauche.getSelectionModel().getSelectedIndex() != -1) {
    		String s = gauche.getItems().remove(gauche.getSelectionModel().getSelectedIndex());
    		droite.getItems().add(s);
    		
    		gauche.getSelectionModel().clearSelection();
    		
    	}
    });
    versGauche.addEventHandler(ActionEvent.ACTION, (event) -> {
    	if(droite.getSelectionModel().getSelectedIndex() != -1) {
    		String s = droite.getItems().remove(droite.getSelectionModel().getSelectedIndex());
    		gauche.getItems().add(s);
    		
    		droite.getSelectionModel().clearSelection();
    		
    	}
    });
    // TODO actions des deux boutons centraux
  }

  /** Ajoute tous les éléments de gauche dans la liste de droite
   Active le bouton "Retirer tout" et désactive le bouton "Ajouter tout" */
  private void onAjouteTout(ActionEvent actionEvent) {
    droite.getItems().addAll(gauche.getItems());
    gauche.getItems().clear();
    ajouteTout.setDisable(true);
    retireTout.setDisable(false);
    //TODO active/désactive les boutons
  }

  /** Ajoute tous les éléments de droite dans la liste de gauche
   Active le bouton "Ajouter tout" et désactive le bouton "Retirer tout" */
  private void onRetireTout(ActionEvent actionEvent) {
	    gauche.getItems().addAll(droite.getItems());
	    droite.getItems().clear();
	    retireTout.setDisable(true);
	    ajouteTout.setDisable(false);
  }

  /** Prépare les menus et leurs événements */
  private void prepareMenus(MenuBar menus) {
	  Menu menuFichier = new Menu("_Fichiers");
	  Menu menuAide = new Menu("_Aide");
	  menus.getMenus().addAll(menuFichier, menuAide);
	  MenuItem itemQuitter = new MenuItem("Quitter");
	  MenuItem itemAPropos = new MenuItem("A propos");
	  menuFichier.getItems().add(itemQuitter);
	  menuAide.getItems().add(itemAPropos);
	  
	  itemQuitter.addEventHandler(ActionEvent.ACTION, (event) -> Platform.exit());
	  
	  Alert alerteAPropos = new Alert(Alert.AlertType.NONE, "Fait par... vous !", ButtonType.CLOSE);
	  
	  itemAPropos.addEventFilter(ActionEvent.ACTION, (event) -> alerteAPropos.show());
 
  }

  /**
   Remplit la liste de gauche avec des valeurs
   Active le bouton "Ajouter tout"
   */
  private void prepareListe() {
	  String s1 = "camcam";
	  String s2 = "mimi";
	  String s3= "zoralex";
	  String s4 = "leZ";
	  gauche.getItems().addAll(s1,s2,s3,s4);
	  ajouteTout.setDisable(false);

  }

  private void extraitIds(Scene scene) {
    gauche = (ListView<String>) scene.lookup("#gauche");
    droite = (ListView<String>) scene.lookup("#droite");
    versGauche = (Button) scene.lookup("#versGauche");
    versDroite = (Button) scene.lookup("#versDroite");
    retireTout = (Button) scene.lookup("#retireTout");
    ajouteTout = (Button) scene.lookup("#ajouteTout");
  }

  public static void main(String[] args) {
    launch();
  }
}
