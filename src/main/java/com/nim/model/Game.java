package main.java.com.nim.model;

import java.io.IOException;
import java.io.Serializable;
import java.util.List;

import javafx.application.Platform;
import main.java.com.nim.controller.menuController;
import main.java.com.nim.controller.playGameController;

public class Game implements Serializable {
    private List<Player> players;
    private int currentPlayerIndex;
    private NimStoneBoard board;
    private int numberLevel;
    private transient playGameController playGameController; // Thêm biến controller
    private transient menuController menuController;
    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();
    public Game(List<Player> players, NimStoneBoard board, playGameController playGameController) {
        this.players = players;
        this.board = board;
        this.playGameController = playGameController; // Gán controller
        this.currentPlayerIndex = board.getcurrentPlayerIndex();
        this.numberLevel = playGameController.getNumberLevel();
    }

    public Game(List<Player> players2, NimStoneBoard board2, menuController menuController) {
        this.players = players;
        this.board = board;
        this.menuController = menuController; // Gán controller
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public List<Player> getPlayers() {
        return players;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public NimStoneBoard getBoard() {
        return board;
    } 

    public void endTurn() {
        if (players.get(currentPlayerIndex).isHuman()) { 
            if (board.getSelectedRow() == -1) {  // Giả sử board có phương thức getSelectedRow() để kiểm tra hàng đã chọn
                playGameController.showNotification("You must select at least one stone before ending your turn!");
            	audioManager.playErrorEffect();
                return;  // Không cho phép kết thúc lượt nếu chưa chọn viên đá
            }
        }

        players.get(currentPlayerIndex).setTurn(false);

        // Kiểm tra xem trò chơi có kết thúc không
        if (board.isGameOver()) {
            notifyWinner();  // Gọi phương thức notifyWinner
            return;  // Kết thúc phương thức nếu trò chơi đã kết thúc
        }

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();  // Chuyển sang người chơi tiếp theo
        players.get(currentPlayerIndex).setTurn(true);

        // Nếu đến lượt AI, yêu cầu AI thực hiện nước đi
        if (players.get(currentPlayerIndex).isAI()) {
        	if(numberLevel == 1) {
                board.makeAIMoveEasyNormal();  // AI thực hiện nước đi
                System.out.println("Eassy");
        	} else {
//        		board.makeAIMoveEasyNormal(); 
        		board.makeAIMoveProNormal();
        		System.out.println("Pro");
        	}

            
            // Kiểm tra xem sau lượt AI, trò chơi có kết thúc không
            if (board.isGameOver()) {
                notifyWinner();
                return;
            }
            endTurn();  // Chuyển lượt sau khi AI đi
        }
    }

    // Thêm phương thức notifyWinner để thông báo cho playGameController
    private void notifyWinner() {
        int winnerIndex = (currentPlayerIndex + 1) % players.size(); // Người chơi trước đó là người thắng
        if(players.get(currentPlayerIndex).isAI()) {
            Platform.runLater(() -> {
                try {
					playGameController.updateWinner(-1);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}  
            });
        } else if(!players.get(currentPlayerIndex).isAI() && players.get((currentPlayerIndex + 1) % players.size()).isAI()){
            Platform.runLater(() -> {
                try {
					playGameController.updateWinner(-2);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}  
            });
        }
        else {
        	Platform.runLater(() -> {
                try {
					playGameController.updateWinner(winnerIndex);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}  // Truyền chỉ số người chơi thắng
            });
        }

    }

}
