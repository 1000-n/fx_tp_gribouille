package iut.gon.gribouille;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;


import java.io.IOException;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.modele.Dessin;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
    	
    	FXMLLoader loader = new FXMLLoader(getClass().getResource("cadreGribouille.fxml"));
    	Dessin dessin = new Dessin();
        Controleur controller = new Controleur(dessin);
        loader.setController(controller);
        scene = new Scene(loader.load(), 640, 480);
        
        stage.titleProperty().bind(dessin.nomDuFichierProperty());
        
        stage.setScene(scene);
        stage.show();
        
        stage.addEventFilter(javafx.stage.WindowEvent.WINDOW_CLOSE_REQUEST, e -> {
        	if (controller.onQuitter()) {
        		Platform.exit();
        	}
        	else e.consume();
        });
        
        stage.addEventHandler(KeyEvent.KEY_PRESSED, e -> {
        	controller.onKeyPressed(e.getText());
        });
        
    }

    public static void main(String[] args) {
        launch();
    }

}