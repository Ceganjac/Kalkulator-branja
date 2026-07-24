package controller;

import java.net.URL;
import java.util.ResourceBundle;

import domen.Branje;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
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
	private RadioButton rbtn3;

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
	private TextField txtMasa;

	public void initialize(URL location, ResourceBundle resources) {
		rbtn3.selectedProperty().addListener((obs, oldVal, newVal) -> {
			txtMasa.setEditable(newVal);
		});
	}
	
	@FXML
	private void obradaPromenaMase() {
		if(rbtn3.isSelected() == true) {
			txtMasa.setEditable(true);
		}
		else {
			txtMasa.setEditable(false);
			txtMasa.setText("");
		}
	}

	@FXML
	private void obradaIzracunaj(ActionEvent event) {

		// provera podataka
		if (txtUlaz.getText().equals("")) {
			Alert upozorenje = new Alert(Alert.AlertType.WARNING);
			upozorenje.setTitle("UPOZORENJE");
			upozorenje.setContentText("Morate uneti ulaz !");
			upozorenje.show();
			return;
		}

		if (txtBruto.getText().equals("")) {
			Alert upozorenje = new Alert(Alert.AlertType.WARNING);
			upozorenje.setTitle("UPOZORENJE");
			upozorenje.setContentText("Morate uneti bruto !");
			upozorenje.show();
			return;
		}

		if (txtCena.getText().equals("")) {
			Alert upozorenje = new Alert(Alert.AlertType.WARNING);
			upozorenje.setTitle("UPOZORENJE");
			upozorenje.setContentText("Morate uneti cenu !");
			upozorenje.show();
			return;
		}

		if (rbtn1.isSelected() == false && rbtn2.isSelected() == false && rbtn3.isSelected() == false) {
			Alert upozorenje = new Alert(Alert.AlertType.WARNING);
			upozorenje.setTitle("UPOZORENJE");
			upozorenje.setContentText("Morate odabrati ili uneti masu !");
			upozorenje.show();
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
		if (rbtn3.isSelected() == true) {

			if (txtMasa.getText().equals("")) {
				Alert upozorenje = new Alert(Alert.AlertType.WARNING);
				upozorenje.setTitle("UPOZORENJE");
				upozorenje.setContentText("Morate uneti masu gajbice !");
				upozorenje.show();
				return;
			}

			txtMasa.setEditable(true);
			masaGajbice = Integer.parseInt(txtMasa.getText());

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
		txtTara.setText("" + rezBranje.getTara());
		txtNeto.setText("" + rezBranje.getNeto());
		txtIznos.setText("" + rezBranje.getIznos());

	}
	
	

}
