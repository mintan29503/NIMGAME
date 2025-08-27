package main.java.com.nim.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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
import main.java.com.nim.model.Game;
import main.java.com.nim.model.NimStoneBoard;
import main.java.com.nim.model.Player;
import main.java.com.nim.model.changeViewController;

public class playGameController {
    @FXML
    Button btnMenu;

    @FXML
    private AnchorPane gamePane;

    @FXML
    private Label lbPlayer;

    @FXML
    private Label lbNotify;

    @FXML
    Button btnEndTurn;

    Stage stage;

    private int rows;
    
    private int numberPlayer;
    
    private int numberMode;
    
    private Game game;

    NimStoneBoard board;

    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();

    // Thiết lập số hàng và khởi tạo bàn chơi
    public void setRows(int rows, int countPlayer, int countMode) throws IOException { 
    	this.numberMode = countMode;
        this.rows = rows;
        initializeBoard();
        System.out.println("Count: " + countPlayer);
        if(countPlayer == 1) {
          computerMode();
        } else
        playerMode();  // Mặc định khởi tạo chế độ hai người chơi (player vs player)
        saveModePlayer(countPlayer, countMode,"Player.txt");
    }
    
    public void contineGame() throws IOException {
    	loadModePlayer("Player.txt");
        initializeBoard("continue");
        if(numberPlayer == 1) {
            computerMode();
        } else {
        	playerMode();  // Mặc định khởi tạo chế độ hai người chơi (player vs player)
        }
    }

    // Khởi tạo chế độ người chơi đấu với máy
    public void computerMode() {
        List<Player> players = new ArrayList<>();
        players.add(new Player(false));  // Người chơi là con người
        players.add(new Player(true));   // Người chơi là máy tính (AI)

        game = new Game(players, board, this);  // Khởi tạo game với board và controller hiện tại
        updatePlayerTurn();  // Cập nhật giao diện hiển thị lượt chơi
    }

    // Khởi tạo chế độ hai người chơi
    public void playerMode() {
        List<Player> players = new ArrayList<>();
        players.add(new Player(false));  // Người chơi 1 là con người
        players.add(new Player(false));  // Người chơi 2 cũng là con người

        game = new Game(players, board, this);  // Tạo game cho hai người chơi
        updatePlayerTurn();  // Cập nhật giao diện
    }

    // Khởi tạo bàn chơi dựa trên số hàng
    private void initializeBoard() throws IOException {
        // Tạo file trạng thái ban đầu cho trò chơi
        String fileName = "gameState.txt";
        board = new NimStoneBoard();  // Khởi tạo đối tượng board

        // Tạo trạng thái trò chơi ngẫu nhiên dựa trên số hàng người chơi chọn
        board.createGameFile(fileName, rows);

        // Sau đó khởi tạo bàn chơi từ file đã tạo
        board.loadGameFromFile(fileName, lbNotify);
        
//        board = new NimStoneBoard(rows, lbNotify);
        
        gamePane.getChildren().clear();  // Xóa sạch giao diện hiện tại
        gamePane.getChildren().add(board.getBoard());  // Thêm board mới vào giao diện
    }
    
    private void initializeBoard(String mode) throws IOException {
        // Tạo file trạng thái ban đầu cho trò chơi
        String fileName = "gameState.txt";
        board = new NimStoneBoard();  // Khởi tạo đối tượng board

        // Sau đó khởi tạo bàn chơi từ file đã tạo
        board.loadGameFromFile(fileName, lbNotify);
        
//        board = new NimStoneBoard(rows, lbNotify);
        
        gamePane.getChildren().clear();  // Xóa sạch giao diện hiện tại
        gamePane.getChildren().add(board.getBoard());  // Thêm board mới vào giao diện
    }

    // Cập nhật giao diện dựa trên lượt của người chơi hiện tại
    public void updatePlayerTurn() {
        int currentPlayerIndex = game.getCurrentPlayerIndex();

        // Hiển thị lượt của Player 1 hoặc Player 2
        if (currentPlayerIndex == 0) {
            lbPlayer.setText("Player 1's turn");
        } else {
            lbPlayer.setText("Player 2's turn");
        }

        // Nếu là máy, hiển thị thông báo máy tính đang di chuyển
        if (game.getCurrentPlayer().isAI()) {
            lbNotify.setText("AI is making its move...");
        }
    }

    // Hiển thị thông báo
    public void showNotification(String message) {
        Platform.runLater(() -> {
            lbNotify.setText(message);
            lbNotify.setVisible(true);  // Đảm bảo rằng thông báo được hiển thị
        });
    }

    // Lưu trạng thái trò chơi và quay về menu
    public void menu(ActionEvent e) {
		audioManager.playButtonEffect();
        // Lưu trạng thái game
        board.saveGameStateToFile("gameState.txt", game.getCurrentPlayerIndex());

        // Chuyển về menu
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/menu.fxml");
    }
    
    public void exit(ActionEvent e) {
		audioManager.playButtonEffect();
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Exit");
        alert.setHeaderText("You are exiting");
        alert.setContentText("Do you want to exit?");

        if (alert.showAndWait().get() == ButtonType.OK) {
    		audioManager.playButtonEffect();
            stage = (Stage) gamePane.getScene().getWindow();
            stage.close();
        } else {
    		audioManager.playButtonEffect();
        }
    }

    // Đặt lại bàn chơi sau khi tải lại trạng thái
    public void setBoard(NimStoneBoard board) {
        this.board = board;
        gamePane.getChildren().clear();
        gamePane.getChildren().add(board.getBoard());  // Hiển thị lại board sau khi load
        
        // Khởi tạo lại game với các người chơi từ board
        List<Player> players = new ArrayList<>();
        players.add(new Player(false));  // Player 1
        players.add(new Player(false));  // Player 2 hoặc AI nếu cần
        game = new Game(players, board, this);  // Khởi tạo game mới với board đã load
        updatePlayerTurn();  // Cập nhật lại lượt chơi
    }

    // Kết thúc lượt chơi và chuyển sang người chơi tiếp theo
    public void endTurn(ActionEvent e) {

        game.endTurn();  // Gọi phương thức endTurn() từ lớp Game
       	audioManager.playButtonEffect();
        updatePlayerTurn();  // Cập nhật lại giao diện cho lượt tiếp theo
        board.resetSelection();  // Đặt lại trạng thái hàng đã chọn khi kết thúc lượt
        if(board.isGameOver()) {
            changeViewController changeViewController = new changeViewController();
            stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
            changeViewController.changeScene(stage, "/main/resources/fxml/lossGame.fxml");
        }
    }

    public void updateWinner(int winnerIndex) throws IOException {
        if (winnerIndex == -1) {
        	changeViewController changeViewController = new changeViewController(); 
            changeViewController.changeScene(stage, "/main/resources/fxml/lossGame.fxml");
        } else {
    	    changeViewController changeViewController = new changeViewController();
    	    
    	    // Tải FXML và lấy controller của playGame
    	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/resources/fxml/winGame.fxml"));
    	    Parent root = loader.load();
    	    
    	    // Lấy controller và truyền giá trị số hàng
    	    winGameController controller = loader.getController();
    	    controller.setPlayerWin(winnerIndex);
    	    
    	    if(winnerIndex == -2) {
    	    	
    	    	try {
    	            // Đọc số nguyên từ file
    	            BufferedReader reader = new BufferedReader(new FileReader("Point.txt"));
    	            int number = Integer.parseInt(reader.readLine());
    	            reader.close();
    	            
    	            if(numberMode == 1) {
        	            // Tăng số lên 1
        	            number += 1*rows;
    	            }
    	            
    	            if(numberMode == 2) {
        	            // Tăng số lên 10
        	            number += 10*rows;
    	            }


    	            // Ghi lại số đã tăng vào file
    	            BufferedWriter writer = new BufferedWriter(new FileWriter("Point.txt"));
    	            writer.write(Integer.toString(number));
    	            writer.close();

    	            System.out.println("Giá trị trong file sau khi tăng: " + number);
    	        } catch (IOException | NumberFormatException e) {
    	            e.printStackTrace();
    	        }
    	    }
    	    
    	    loadModePlayer("Player.txt");
    	    rows++;
    	    saveModePlayer(numberPlayer, numberMode,"Player.txt");
    	    System.out.println("Chế độ chơi" + numberMode);
    	    
    	    
    	    // Chuyển scene
    	    String css = getClass().getResource("/main/resources/css/styles.css").toExternalForm();
    	    Scene scene = new Scene(root);
    	    scene.getStylesheets().add(css);
    	    stage.setScene(scene);
    	    stage.show();
        }
        btnEndTurn.setDisable(true); // Vô hiệu hóa nút End Turn khi trò chơi kết thúc
        lbNotify.setText(""); // Xóa thông báo
    }
    
    //Lưu chế độ chơi
    public void saveModePlayer(int numberPlayer,int numberMode, String fileName) throws IOException {        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(Integer.toString(numberPlayer));
            writer.newLine();
            writer.write(Integer.toString(numberMode));
            writer.newLine();
            writer.write(Integer.toString(rows));
        }
    }
    
    public void saveRows(int rows, String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.newLine();
            writer.newLine();
            writer.write(Integer.toString(rows));
        }
    }
    
    //Load chế độ chơi
    public void loadModePlayer(String fileName) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String numberPlayer = reader.readLine();
            String numberMode = reader.readLine();
            String rows = reader.readLine();
            this.numberPlayer =  Integer.parseInt(numberPlayer);
            this.numberMode = Integer.parseInt(numberMode);
            this.rows = Integer.parseInt(rows);
        }
    }
    
    public int getNumberLevel() {
    	return this.numberMode;
    }
}
