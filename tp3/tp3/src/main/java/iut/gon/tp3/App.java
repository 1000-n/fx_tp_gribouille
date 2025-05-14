package iut.gon.tp3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
   

        stage.setScene(scene);
        stage.setTitle("Tp3!");
        stage.show();

        model.remplirGrille();

    }

    public static void main(String[] args) {
        launch();
    }

}