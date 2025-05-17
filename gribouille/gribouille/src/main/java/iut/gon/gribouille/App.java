package iut.gon.gribouille;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private double prevX;
    private double prevY;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("cadreGribouille"), 640, 480);
        stage.setScene(scene);
        stage.show();
        stage.addEventFilter(javafx.stage.WindowEvent.WINDOW_CLOSE_REQUEST, e -> {
        	if(!Dialogues.confirmation()) {
        		e.consume();
        	}
        	else Platform.exit();
        });
        
        Canvas dessin = (Canvas) scene.lookup("Canvas");
        dessin.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> {
        	prevX = e.getX();
        	prevY = e.getY();
        });
        dessin.addEventHandler(MouseEvent.MOUSE_DRAGGED, e -> {
        	prevX = e.getX();
        	prevY = e.getY();
        	dessin.getGraphicsContext2D().strokeLine(prevX, prevY, e.getX(), e.getY());
        });
        
        Pane pane = (Pane) dessin.getParent();
        
        pane.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> {
        	if(e.getButton() == MouseButton.SECONDARY) {
        		Circle circle = new Circle(e.getX(), e.getY(), 5);
        		circle.setMouseTransparent(true);
            	pane.getChildren().add(circle);
        	}
        	else e.consume();
        });
        
        
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}