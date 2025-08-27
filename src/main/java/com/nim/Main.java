package main.java.com.nim;


	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import main.java.com.nim.model.AudioManager;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.BorderPane;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		primaryStage.initStyle(StageStyle.UNDECORATED);
		try {
			Parent root = FXMLLoader.load(getClass().getResource("/main/resources/fxml/menu.fxml"));
			Scene scene = new Scene(root);
			String css = getClass().getResource("/main/resources/css/styles.css").toExternalForm();
	        scene.getStylesheets().add(css);
			primaryStage.setScene(scene);
			primaryStage.show();
			AudioManager audioManager = AudioManager.getInstance();
			audioManager.playBackgroundMusic();
			audioManager.setBackgroundMusicVolume(0.5);
			primaryStage.setOnCloseRequest(event -> {
				Alert alert = new Alert(AlertType.CONFIRMATION);
		        alert.setTitle("Exit");
		        alert.setHeaderText("You are exiting");
		        alert.setContentText("Do you want to exit?");
		        
		        if (alert.showAndWait().get() == ButtonType.OK) {
		    		audioManager.playButtonEffect();
		            primaryStage.close();
		        } else {
		        	audioManager.playButtonEffect();
		        	 event.consume();
		        }
	        });
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
