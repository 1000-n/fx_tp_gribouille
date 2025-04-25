package iut.gon.tp3;

public class GrilleModel {
	String[][] tab = new String[3][3];
	
	public void remplirGrille() {
		int num = 1;
		for(int i = 0; i< 3; i++) {
			for(int j = 0; j < 3; j++) {
				tab[i][j]= Integer.toString(num);
				num++;
			}
		}
	}
	
	public String getCase(int lg,int col) {
		return tab[lg][col];
	}
	
	public void setCase(int lg, int col, String texte) {
		tab[lg][col] = texte;
	}
}
