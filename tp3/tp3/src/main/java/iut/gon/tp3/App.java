package iut.gon.tp3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {


    @Override
    public void start(Stage stage) throws IOException {
    	
        FXMLLoader loader = new FXMLLoader(getClass().getResource("grille.fxml"));
    	
        GrilleModel model  = new GrilleModel();
        GrilleController controller = new GrilleController(model);
        loader.setController(controller);
        Scene scene = new Scene(loader.load(), 640, 480);
        
        stage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
        	switch (event.getText()) {
        	case "1" : model.setCase(2,0, "Touche"); break;
        	case "2" : model.setCase(2,1, "Touche"); break;
        	case "3" : model.setCase(2,3, "Touche"); break;
        	case "4" : model.setCase(1,0, "Touche"); break;
        	case "5" : model.setCase(1,1, "Touche"); break;
        	case "6" : model.setCase(1,2, "Touche"); break;
        	case "7" : model.setCase(0,0, "Touche"); break;
        	case "8" : model.setCase(0,1, "Touche"); break;
        	case "9" : model.setCase(0,2, "Touche"); break;
        	
        	}
        });

        stage.setScene(scene);
        stage.setTitle("Tp3!");
        stage.show();


    }

    public static void main(String[] args) {
        launch();
    }

}