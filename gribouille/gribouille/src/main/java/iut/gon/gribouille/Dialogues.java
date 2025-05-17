package iut.gon.gribouille;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

public class Dialogues {
	public static boolean confirmation() {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.getButtonTypes().remove(ButtonType.OK);
		alert.getButtonTypes().remove(ButtonType.CANCEL);
		alert.getButtonTypes().add(ButtonType.YES);
		alert.getButtonTypes().add(ButtonType.NO);
		alert.setTitle("Fermer Gribouille");
		alert.setContentText("Voulez vous vraiment fermer Gribouille ?");
		return (alert.showAndWait().orElse(ButtonType.NO)==ButtonType.YES);
	}
}
