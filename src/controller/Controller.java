package controller;

import java.io.IOException;

import javax.swing.JOptionPane;

import domen.Branje;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import logic.Kalkulacija;

public class Controller {

	@FXML
	private AnchorPane anchorPane;

	@FXML
	private Button btnIzracunaj;

	@FXML
	private RadioButton rbtn1;

	@FXML
	private RadioButton rbtn2;

	@FXML
	private TextField txtBruto;

	@FXML
	private TextField txtCena;

	@FXML
	private TextField txtIzlaz;

	@FXML
	private TextField txtIznos;

	@FXML
	private TextField txtNeto;

	@FXML
	private TextField txtTara;

	@FXML
	private TextField txtUlaz;

	@FXML
	private void obradaIzracunaj(ActionEvent event) {
		
		// provera podataka
		if(txtUlaz.getText().equals("")) {
			Alert greska = new Alert(Alert.AlertType.WARNING);
			greska.setTitle("UPOZORENJE");
			greska.setContentText("Morate uneti ulaz !");
			greska.show();
			return;
		}
		
		if(txtBruto.getText().equals("")) {
			Alert greska = new Alert(Alert.AlertType.WARNING);
			greska.setTitle("UPOZORENJE");
			greska.setContentText("Morate uneti bruto !");
			greska.show();
			return;
		}
		
		if(txtCena.getText().equals("")) {
			Alert greska = new Alert(Alert.AlertType.WARNING);
			greska.setTitle("UPOZORENJE");
			greska.setContentText("Morate uneti cenu !");
			greska.show();
			return;
		}
		
		if(rbtn1.isSelected() == false && rbtn1.isSelected() == false) {
			Alert greska = new Alert(Alert.AlertType.WARNING);
			greska.setTitle("UPOZORENJE");
			greska.setContentText("Morate odabrati masu !");
			greska.show();
			return;
		}

		// uzimanje podataka
		int ulaz = Integer.parseInt(txtUlaz.getText());
		float bruto = Float.parseFloat(txtBruto.getText());
		float cena = Float.parseFloat(txtCena.getText());
		float masaGajbice = 0;
		
		if (rbtn1.isSelected() == true) {
			masaGajbice = (float) 0.4;
		}
		if (rbtn2.isSelected() == true) {
			masaGajbice = (float) 0.5;
		}
		
		// pakovanje u objekat Branje
		Branje pocBranje = new Branje();
		pocBranje.setUlaz(ulaz);
		pocBranje.setBruto(bruto);
		pocBranje.setCena(cena);
		pocBranje.setMasaGajbice(masaGajbice);
		
		// pozivanje kalkulacije
		Branje rezBranje = Kalkulacija.obradiBranje(pocBranje);

		// postavljanje rezultata
		txtTara.setText(""+rezBranje.getTara());
		txtNeto.setText(""+rezBranje.getNeto());
		txtIznos.setText(""+rezBranje.getIznos());
		
	}
	
	@FXML
	private void obradaUnesiMasu() throws IOException {
		
		Parent p = FXMLLoader.load(getClass().getResource("/ui/UnosMase.fxml"));
		Scene scena = new Scene(p);
		scena.getStylesheets().add(getClass().getResource("/ui/UnosMase.css").toExternalForm());
		
		Stage stage = new Stage();
		stage.setScene(scena);
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.show();
		
	}
}
