package main.java.com.nim.model;

import java.io.IOException;
import java.util.Objects;

import com.sun.tools.javac.Main;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class changeViewController {
	public void changeScene(Stage stage, String fxmlFilePath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFilePath));
            Parent root = loader.load();
            
            Scene newScene = new Scene(root);
            String css = getClass().getResource("/main/resources/css/styles.css").toExternalForm();
            newScene.getStylesheets().add(css);
            stage.setScene(newScene);
            stage.show(); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
