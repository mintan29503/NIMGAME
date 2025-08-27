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

public class ruleController implements Initializable{
	@FXML
	Button btnBack;
	
	@FXML
	TextArea taRule;
	
	Stage stage;
	
    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();
	
	String rule = "Welcome to the Nim game! This is a strategic game for two players.\n\n"
            + "The objective of the game is to be the player who makes the last move.\n\n"
            + "On the game board, there will be several rows containing coin. In each turn, "
            + "you and your opponent will take turns selecting a row and removing at least one coin"
            + "from that row. You can take as many coins as you like, but only from one row per turn.\n\n"
            + "The game ends when all stones have been removed, and the player who makes the last move "
            + "will be the winner.\n\n"
            + "Think carefully to gain the advantage and claim victory!";
	
	public void back(ActionEvent e) {
		audioManager.playButtonEffect();
		
		changeViewController changeViewController = new changeViewController();
		stage = (Stage)((Button)e.getSource()).getScene().getWindow();
		changeViewController.changeScene(stage, "/main/resources/fxml/menu.fxml");
	}
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// Đặt đoạn văn bản vào TextArea và vô hiệu hóa chỉnh sửa
		taRule.setText(rule);
		taRule.setWrapText(true);  // Bật chế độ xuống dòng tự động
		taRule.setEditable(false); // Không cho phép chỉnh sửa nội dung
	}
	
}
