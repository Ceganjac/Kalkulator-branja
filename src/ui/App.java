package ui;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;


public class App extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			
			Parent p = FXMLLoader.load(getClass().getResource("/ui/GlavnaForma.fxml"));
			Scene scena = new Scene(p);
			
			primaryStage.setScene(scena);
			scena.getStylesheets().add(getClass().getResource("GlavnaForma.css").toExternalForm());
			primaryStage.setMinWidth(740);
			primaryStage.setMaxWidth(900);
			primaryStage.setMinHeight(420);
			primaryStage.setMaxHeight(540);

			primaryStage.setTitle("ВИЛАМЕТ калкулатор");
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
}
