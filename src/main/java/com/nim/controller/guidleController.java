package main.java.com.nim.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import main.java.com.nim.model.AudioManager;
import main.java.com.nim.model.changeViewController;

public class guidleController implements Initializable{
	@FXML
	Button btnBack;
	
	@FXML
	TextArea taGuidle;
	Stage stage;
	
    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();
	
	String guidle = "Welcome to the Nim game! This is a strategic game for two players.\n\n"
            + "The objective of the game is to be the player who makes the last move.\n\n"
            + "On the game board, there will be several rows containing stones. In each turn, "
            + "you and your opponent will take turns selecting a row and removing at least one stone "
            + "from that row. You can take as many stones as you like, but only from one row per turn.\n\n"
            + "The game ends when all stones have been removed, and the player who makes the last move "
            + "will be the winner.\n\n"
            + "Think carefully to gain the advantage and claim victory!\n\n"
            + "Instructions for using the game:\n"
            + "Select the 'New Game' button to start a new game and you will be taken to the game "
            + "screen setup interface where you can choose the number of players and the number of coin rows. "
            + "After setting the necessary options, press the start button to proceed with the game.\n\n"
            + "At the main game interface, the player will left-click on the coin they want to select "
            + "to remove and press 'End turn' to end the turn.\n\n"
            + "Select the 'Continue' button to continue the unfinished level. The button cannot be pressed "
            + "if the game has been completed or there are no saved levels.\n\n"
            + "Select the 'Rule' button to receive instructions on the game's rules.\n\n"
            + "Select the 'Exit' button to exit the game.";
	
	public void back(ActionEvent e) {
		changeViewController changeViewController = new changeViewController();
		stage = (Stage)((Button)e.getSource()).getScene().getWindow();
		changeViewController.changeScene(stage, "/main/resources/fxml/menu.fxml");
		
		audioManager.playButtonEffect();
	}
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		taGuidle.setText(guidle);
		taGuidle.setWrapText(true);  // Bật chế độ xuống dòng tự động
		taGuidle.setEditable(false); // Không cho phép chỉnh sửa nội dung
		
	}
}
