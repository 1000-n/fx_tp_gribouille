package iut.gon.gribouille;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;


import java.io.IOException;

import iut.gon.gribouille.modele.Dessin;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private double prevX;
    private double prevY;

    @Override
    public void start(Stage stage) throws IOException {
    	
    	FXMLLoader loader = new FXMLLoader(getClass().getResource("cadreGribouille.fxml"));
    	Dessin dessin = new Dessin();
        cadreGribouilleController controller = new cadreGribouilleController(dessin);
        loader.setController(controller);
        scene = new Scene(loader.load(), 640, 480);
        
        stage.titleProperty().bind(dessin.nomDuFichierProperty());
        
        stage.setScene(scene);
        stage.show();
        stage.addEventFilter(javafx.stage.WindowEvent.WINDOW_CLOSE_REQUEST, e -> {
        	if(!Dialogues.confirmation()) {
        		e.consume();
        	}
        	else Platform.exit();
        });
        
    }

    public static void main(String[] args) {
        launch();
    }

}