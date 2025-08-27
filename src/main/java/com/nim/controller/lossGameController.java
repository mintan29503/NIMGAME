package main.java.com.nim.controller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import main.java.com.nim.model.AudioManager;
import main.java.com.nim.model.changeViewController;

public class lossGameController implements Initializable{
	@FXML
	Label lbWin;
	
	@FXML
	Button btnMenu;
	
	@FXML
	Button btnPlayAgain;
	
	@FXML
	Button btnExit;
	
    @FXML
    AnchorPane scenePane;
    
    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();
    
	Stage stage;
	public void menu(ActionEvent e) {
		audioManager.playButtonEffect();
        audioManager.changeToBackgroundMusic();
		
		changeViewController changeViewController = new changeViewController();
		stage = (Stage)((Button)e.getSource()).getScene().getWindow();
		changeViewController.changeScene(stage, "/main/resources/fxml/menu.fxml");
	}
	
	public void exit(ActionEvent e) throws IOException {
		audioManager.playButtonEffect();
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Exit");
        alert.setHeaderText("You are exiting");
        alert.setContentText("Do you want to exit?");
		audioManager.playButtonEffect();
        
        if (alert.showAndWait().get() == ButtonType.OK) {
    		audioManager.playButtonEffect();
            stage = (Stage) scenePane.getScene().getWindow();
            stage.close();
        } else {
    		audioManager.playButtonEffect();
        }
	}
	
	public void playAgain(ActionEvent e) {
		audioManager.playButtonEffect();
        audioManager.changeToBackgroundMusic();
		
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/chooseOption.fxml");
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
        audioManager.changeBackgroundMusic("src/main/resources/assets/sounds/lossbg.mp3");
        File filePlayer = new File("Player.txt");
        File fileState = new File("gameState.txt");
        fileState.delete();
		
	}
	
	
}
