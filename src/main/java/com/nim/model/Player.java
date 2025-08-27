package main.java.com.nim.model;

import java.io.Serializable;

public class Player implements Serializable{
    private boolean isTurn;
    private boolean isAI; // Xác định đây là máy tính hay không

    public Player(boolean isAI) {
        this.isAI = isAI;
        this.isTurn = false;
    }

    public boolean isTurn() {
        return isTurn;
    }

    public void setTurn(boolean isTurn) {
        this.isTurn = isTurn;
    }

    public boolean isAI() {
        return isAI; // Trả về true nếu đây là AI
    }

    public boolean isHuman() {
        return !isAI; // Xác định người chơi có phải là người hay không
    }
}
