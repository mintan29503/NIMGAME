package main.java.com.nim.controller;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import main.java.com.nim.model.AudioManager;
import main.java.com.nim.model.Game;
import main.java.com.nim.model.NimStoneBoard;
import main.java.com.nim.model.changeViewController;

public class menuController implements Initializable{
    @FXML
    Button btnNewGame;

    @FXML
    Button btnContinue;

    @FXML
    Button btnGuile;

    @FXML
    Button btnRule;

    @FXML
    Button btnExit;
    
    @FXML
    Button btnStore;

    @FXML
    AnchorPane scenePane;

    // Thêm một biến NimStoneBoard để lưu trạng thái bàn cờ
    private NimStoneBoard nimStoneBoard;

    Stage stage;
    
    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();

    
    // Hàm setter để truyền NimStoneBoard từ bên ngoài
    public void setNimStoneBoard(NimStoneBoard nimStoneBoard) {
        this.nimStoneBoard = nimStoneBoard;
    }
    
    public void store(ActionEvent e) {
    	audioManager.playButtonEffect();
    	
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/store.fxml");
    }
    
    public void exit(ActionEvent e) {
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

    public void guile(ActionEvent e) throws IOException {
		audioManager.playButtonEffect();
    	
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/guidle.fxml");
    }

    public void rule(ActionEvent e) throws IOException {
		audioManager.playButtonEffect();
    	
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/rule.fxml");
    }

    public void newGame(ActionEvent e) throws IOException {
        audioManager.playButtonEffect();
    	
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/chooseOption.fxml");	
    }

    public void continueGame(ActionEvent e) throws IOException {
    	audioManager.playButtonEffect();
    	
		changeViewController changeViewController = new changeViewController();
	    
	    // Tải FXML và lấy controller của playGame
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/resources/fxml/playGame.fxml"));
	    Parent root = loader.load();
	    
	    // Lấy controller và truyền giá trị số hàng
	    playGameController controller = loader.getController();
	    controller.contineGame();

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
		File file = new File("gameState.txt");
		if (!file.exists()){
			btnContinue.setDisable(true);
		} else {
			btnContinue.setDisable(false);
		}
		
	}
}
