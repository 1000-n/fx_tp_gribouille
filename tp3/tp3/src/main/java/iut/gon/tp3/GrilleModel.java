package iut.gon.tp3;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class GrilleModel { 

	private SimpleStringProperty[][] tab = new SimpleStringProperty[][] {
		{new SimpleStringProperty(" "),new SimpleStringProperty(" "),new SimpleStringProperty(" ")},
		{new SimpleStringProperty(" "),new SimpleStringProperty(" "),new SimpleStringProperty(" ")},
		{new SimpleStringProperty(" "),new SimpleStringProperty(" "),new SimpleStringProperty(" ")}
	};

	
	public void remplirGrille() {
		int num = 1;
		for(int i = 0; i< 3; i++) {
			for(int j = 0; j < 3; j++) {
				tab[i][j].set(Integer.toString(num));
				//System.out.println(tab[i][j].toString());
				num++;
			}
		}
	}
	
	public StringProperty getCase(int lg,int col) {
		return tab[lg][col];
	}
	
	public void setCase(int lg, int col, String texte) {
		tab[lg][col].set(texte);;
	}
}
