package fr.iutgon.tp6;

import fr.iutgon.tp6.modele.FabriqueProduits;
import fr.iutgon.tp6.modele.Ligne;
import fr.iutgon.tp6.modele.Produit;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.binding.NumberBinding;
import javafx.beans.binding.NumberExpression;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.ChoiceBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.paint.Color;
import javafx.util.Callback;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class FactureController implements Initializable {
  public TableView<Ligne> table;
  public TableColumn<Ligne, Integer> qte;
  public TableColumn<Ligne, Produit> produit;
  public TableColumn<Ligne, Number> prixUnitaire;
  public TableColumn<Ligne, Number> totalHT;
  public TableColumn<Ligne, Number> totalTTC;
  public TextField sommeFacture;
  private float total;

  /**
   Called to initialize a controller after its root element has been completely processed.

   @param location  The location used to resolve relative paths for the root object, or
   {@code null} if the location is not known.
   @param resources The resources used to localize the root object, or {@code null} if
   */
  	@Override
  	public void initialize(URL location, ResourceBundle resources) {
	  qte.setCellValueFactory(new PropertyValueFactory<>("qte"));
	  qte.setCellFactory(cell -> new TextFieldTableCell<>(new IntegerStringConverter()));
	  
	 /* qte.setCellFactory(new Callback<TableColumn<Ligne, Integer>,TableCell<Ligne, Integer>>() {
		  @Override
		    public TableCell<Ligne, Integer> call(TableColumn<Ligne, Integer> param) {
			  	return new TableCell<Ligne, Integer>(){
				  @Override
				  protected void updateItem(Integer item,boolean empty){
					  super.updateItem(item, empty);
					  setAlignment(Pos.CENTER_RIGHT);
					  	if(empty || item == null) {
					  		setGraphic(null);
					  		setText(null);
					  	}
					  	else {
					  		setText(String.format("%.2f", Float.parseFloat(getText())));
					  		if(Float.parseFloat(getText())<0){
					  			setTextFill(Color.RED);
					  		}
					  		else {
					  			setTextFill(Color.BLACK);
					  		}
					}
				
				 };
			  };
		  }
	  });
	  
	  */
	  
	  

	  produit.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Ligne,Produit>, ObservableValue<Produit>>() {
		
		@Override
		public ObservableValue<Produit> call(CellDataFeatures<Ligne, Produit> param) {
			return param.getValue().produitProperty();
		}
	});
	  
	  produit.setCellFactory(lv -> {

		  StringConverter<Produit> converter = new StringConverter<Produit>() {
			  
			  @Override
		        public String toString(Produit prod) {
		            return prod.getNom();
		        }

			  @Override
		        public Produit fromString(String string) {
				  for(Ligne ligne : table.getItems()){
					  if(ligne.getProduit().getNom().equals(string)) {
						  return ligne.getProduit();
					  }
				  }
				  return null;

		        }
		  };
		  ChoiceBoxTableCell<Ligne,Produit> cell = new ChoiceBoxTableCell<Ligne, Produit>(converter, FXCollections.observableList(FabriqueProduits.getProduits()));
		  return cell;
	  });
	  

	  prixUnitaire.setCellValueFactory( param -> param.getValue().produitProperty().get().prixProperty());
	  totalHT.setCellValueFactory( param -> param.getValue().totalHTProperty());
	  totalTTC.setCellValueFactory( param -> param.getValue().totalTTCProperty());
	  
	  	  
	  
  }

  public void onAjouter(ActionEvent actionEvent) {
	Random r = new Random();
	Ligne ligne = new Ligne(r.nextInt(10), FabriqueProduits.getProduits().get(r.nextInt(4)));
	table.getItems().add(ligne);
	total = Bindings.add(total, ligne.totalTTCProperty()).floatValue();
	sommeFacture.textProperty().set(Float.toString(total));

  }
}
