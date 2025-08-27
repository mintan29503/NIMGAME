package main.java.com.nim.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.stage.Stage;
import main.java.com.nim.model.AudioManager;
import main.java.com.nim.model.changeViewController;

public class chooseOptionController implements Initializable{
	@FXML
	Button btnStart;
	
	@FXML
	Button btnMenu;
	
	@FXML
	RadioButton btn1Player;
	
	@FXML
	RadioButton btn2Player;
	
	@FXML
	RadioButton btnEasy;
	
	@FXML
	RadioButton btnDifficult;
	
	@FXML
	RadioButton btnCustom;
	
	@FXML
	Spinner<Integer> spinerRow;
	
	@FXML 
	Label lbRow;
	
	int crtValueSpiner = 3;
	Stage stage;
	int countPlayer = 1;
	int numberLevel = 1;
	
    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();
    
	public void getPlayer(ActionEvent e) {
		System.out.println("Count: " + countPlayer);
		if(btn1Player.isSelected()) {
			countPlayer = 1;
			btnEasy.setDisable(false);
			btnDifficult.setDisable(false);
		} else {
			countPlayer = 2;
			btnEasy.setDisable(true);
			btnDifficult.setDisable(true);
		}
	}
	
	public void getModeGame(ActionEvent e) {
		if(btnEasy.isSelected()) {
			numberLevel = 1;
		} else {
			numberLevel = 2;}
	}
	
	public void setCustom(ActionEvent e) {
		if(btnCustom.isSelected()) {
			spinerRow.setDisable(false);
		} else {
			spinerRow.setDisable(true);
		}
	}
	
	public void menu(ActionEvent e) {
		changeViewController changeViewController = new changeViewController();
		stage = (Stage)((Button)e.getSource()).getScene().getWindow();
		changeViewController.changeScene(stage, "/main/resources/fxml/menu.fxml");
		
		audioManager.playButtonEffect();
	}
	
	public void start(ActionEvent e) throws IOException {
		audioManager.playButtonEffect();
		
	    changeViewController changeViewController = new changeViewController();
	    
	    // Tải FXML và lấy controller của playGame
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/resources/fxml/playGame.fxml"));
	    Parent root = loader.load();
	    
	    // Lấy controller và truyền giá trị số hàng
	    playGameController controller = loader.getController();
	    controller.setRows(crtValueSpiner, countPlayer, numberLevel);
	    
	    
	    // Chuyển scene
	    stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
	    String css = getClass().getResource("/main/resources/css/styles.css").toExternalForm();
	    Scene scene = new Scene(root);
	    scene.getStylesheets().add(css);
	    stage.setScene(scene);
	    stage.show();   
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		
		btn1Player.setSelected(true);
		btnEasy.setSelected(true);
		spinerRow.setDisable(true);
		SpinnerValueFactory<Integer> valueSpiner = new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10);
		valueSpiner.setValue(1);
		lbRow.setText(3 + " rows");
		spinerRow.setValueFactory(valueSpiner);
		crtValueSpiner = spinerRow.getValue() + 2;
		
		spinerRow.valueProperty().addListener(new ChangeListener<Integer>() {

			@Override
			public void changed(ObservableValue<? extends Integer> arg0, Integer arg1, Integer arg2) {
				crtValueSpiner = spinerRow.getValue() + 2;
				lbRow.setText(crtValueSpiner + " rows");
			}
		});
	}
}
