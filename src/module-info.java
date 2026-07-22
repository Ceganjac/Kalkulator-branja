module KalkulatorBranja {
	requires javafx.controls;
	requires javafx.graphics;
	requires javafx.fxml;
	requires java.desktop;
	requires javafx.base;
	
	opens controller to javafx.graphics, javafx.fxml;
	opens ui to javafx.graphics, javafx.fxml;

}
