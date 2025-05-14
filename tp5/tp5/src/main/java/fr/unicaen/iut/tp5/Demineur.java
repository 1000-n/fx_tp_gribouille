package fr.unicaen.iut.tp5;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Demineur extends Application{
	private ModeleDemineur modele = new ModeleDemineur(0, 0, 0);

	@Override
	public void start(Stage stage) throws IOException {
		stage.setTitle("demineur");
		
		FXMLLoader fxmlLoader = new FXMLLoader(Demineur.class.getResource("vue_app.fxml"));
		
	    ControleurDemineur controller = new ControleurDemineur(modele);
	    fxmlLoader.setController(controller);

		Scene scene = new Scene(fxmlLoader.load(), 800, 600);
	    stage.setScene(scene);
	    
	    stage.show();
		
	}
	
	public static void main(String[] args) {
	    launch();
	}

}
