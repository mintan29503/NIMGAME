package main.java.com.nim.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import main.java.com.nim.model.AudioManager;
import main.java.com.nim.model.changeViewController;

public class winGameController implements Initializable{
	@FXML
	Label lbWin;
	
	@FXML
	Button btnMenu;
	
	@FXML
	Button btnPlayAgain;
	
	@FXML
	Button btnNextLevel;
	
	@FXML
	Button btnExit;
	
    @FXML
    AnchorPane scenePane;
    
    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();
    
	Stage stage;
	
	int numberPlayer;
	int numberMode;
	int rows;
	
	public void nextLevel(ActionEvent e) throws IOException {
		audioManager.playButtonEffect();
        audioManager.changeToBackgroundMusic();
		loadData("Player.txt");
	    System.out.println("numberPlayer" + numberPlayer);
	    System.out.println("numberMode" + numberMode);
	    System.out.println("rows" + rows);
	    
	    changeViewController changeViewController = new changeViewController();
	    
	    // Tải FXML và lấy controller của playGame
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/resources/fxml/playGame.fxml"));
	    Parent root = loader.load();

	    
	    
	    // Lấy controller và truyền giá trị số hàng
	    playGameController controller = loader.getController();
	    controller.setRows(rows, numberPlayer, numberMode);
	    
	    
	    // Chuyển scene
	    stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
	    String css = getClass().getResource("/main/resources/css/styles.css").toExternalForm();
	    Scene scene = new Scene(root);
	    scene.getStylesheets().add(css);
	    stage.setScene(scene);
	    stage.show();   
	}
	
	public void loadData(String fileName) throws FileNotFoundException, IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String numberPlayer = reader.readLine();
            String numberMode = reader.readLine();
            String rows = reader.readLine();
            this.numberPlayer =  Integer.parseInt(numberPlayer);
            this.numberMode = Integer.parseInt(numberMode);
            this.rows = Integer.parseInt(rows);
        }
	}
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
	
	public void setPlayerWin(int indexPlayer) {
		if(indexPlayer == 0 ) {
			lbWin.setText("PLAYER 1 WIN!!!");
			btnNextLevel.setVisible(false);
		} else if(indexPlayer == -2){
			lbWin.setText("WIN!!!");
			btnNextLevel.setVisible(true);
			btnPlayAgain.setVisible(false);
		}
		else {
			lbWin.setText("PLAYER 2 WIN!!!");
			btnNextLevel.setVisible(false);
		}
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		audioManager.changeBackgroundMusic("src/main/resources/assets/sounds/winbg.mp3");
        File filePlayer = new File("Player.txt");
        File fileState = new File("gameState.txt");
        fileState.delete();
		
	}
	
}
