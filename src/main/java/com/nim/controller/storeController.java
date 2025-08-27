package main.java.com.nim.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import main.java.com.nim.model.AudioManager;
import main.java.com.nim.model.changeViewController;

import java.io.*;
import java.net.URL;
import java.util.ResourceBundle;

public class storeController implements Initializable {
    @FXML
    Button btnBack;
    
    @FXML
    Button btnMusic;
    
    @FXML
    Label lbPoint;

    @FXML
    Label lbError;

    @FXML
    Button btnItem1, btnItem2, btnItem3, btnItem4, btnItem5, btnItem6, btnItem7, btnItem8;

    @FXML
    Label lbItem1, lbItem2, lbItem3, lbItem4, lbItem5, lbItem6, lbItem7, lbItem8;

    Stage stage;
    AudioManager audioManager = AudioManager.getInstance();
    int point;
    int[] itemStates = new int[8];
    int[] itemPrices = {0, 50, 50, 80, 80, 100, 100, 120}; // Giá của các item

    // Danh sách link ảnh cho mỗi item
    String[] itemImages = {
        "/main/resources/assets/images/item1.png",
        "/main/resources/assets/images/item2.png",
        "/main/resources/assets/images/item3.png",
        "/main/resources/assets/images/item4.png",
        "/main/resources/assets/images/item5.png",
        "/main/resources/assets/images/item6.png",
        "/main/resources/assets/images/item7.png",
        "/main/resources/assets/images/item8.png"
    };

    public void back(ActionEvent e) {
        audioManager.playButtonEffect();
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/menu.fxml");
    }
    
    public void music(ActionEvent e) {
        audioManager.playButtonEffect();
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/storeMusic.fxml");
    }

    public void loadPoint() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("Point.txt"))) {
            String point = reader.readLine();
            this.point = Integer.parseInt(point);
            lbPoint.setText(point + "PT");
        }
    }

    public void loadButtonItem() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("Store.txt"))) {
            for (int i = 0; i < itemStates.length; i++) {
                itemStates[i] = Integer.parseInt(reader.readLine());
            }
            updateButtonStates();
        }
    }

    private void updateButtonStates() {
        setButtonState(btnItem1, itemStates[0]);
        setButtonState(btnItem2, itemStates[1]);
        setButtonState(btnItem3, itemStates[2]);
        setButtonState(btnItem4, itemStates[3]);
        setButtonState(btnItem5, itemStates[4]);
        setButtonState(btnItem6, itemStates[5]);
        setButtonState(btnItem7, itemStates[6]);
        setButtonState(btnItem8, itemStates[7]);

        updateItemPriceVisibility();
    }

    private void updateItemPriceVisibility() {
        lbItem1.setVisible(itemStates[0] == 0);
        lbItem2.setVisible(itemStates[1] == 0);
        lbItem3.setVisible(itemStates[2] == 0);
        lbItem4.setVisible(itemStates[3] == 0);
        lbItem5.setVisible(itemStates[4] == 0);
        lbItem6.setVisible(itemStates[5] == 0);
        lbItem7.setVisible(itemStates[6] == 0);
        lbItem8.setVisible(itemStates[7] == 0);
    }

    private void setButtonState(Button button, int state) {
        switch (state) {
            case 0 -> button.setText("BUY");
            case 1 -> button.setText("CHOOSE");
            case 2 -> button.setText("SELECTED");
        }
    }

    public void saveButtonStates() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Store.txt"))) {
            for (int state : itemStates) {
                writer.write(state + "\n");
            }
        }
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        try {
            loadPoint();
            loadButtonItem();
            loadSelectedImage(); // Tải ảnh của sản phẩm đã chọn khi khởi tạo

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void handleItemClick(ActionEvent e) throws IOException {
        Button clickedButton = (Button) e.getSource();
        int itemIndex = getButtonIndex(clickedButton);

        if (itemStates[itemIndex] == 0 && point >= itemPrices[itemIndex]) { // Nếu trạng thái là "BUY" và đủ điểm
            audioManager.playButtonEffect();
            point -= itemPrices[itemIndex]; // Trừ điểm
            lbPoint.setText(point + "PT");
            itemStates[itemIndex] = 1; // Chuyển sang "CHOOSE"
            lbError.setText("");
        } else if (itemStates[itemIndex] == 1) { // Nếu trạng thái là "CHOOSE"
            audioManager.playButtonEffect();
            resetSelected(); // Đặt lại tất cả về "CHOOSE" trước khi chọn
            itemStates[itemIndex] = 2; // Chuyển sang "SELECTED"
            lbError.setText("");
            saveSelectedImage(itemImages[itemIndex]); // Lưu lại link ảnh của item được chọn vào file riêng
        }

        if (itemStates[itemIndex] == 0 && point < itemPrices[itemIndex]) {
            lbError.setText("You  don't  have  enough  points");
            audioManager.playErrorEffect();
        }

        updateButtonStates();

        try {
            saveButtonStates();
            savePoint(); // Lưu điểm sau khi trừ
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void resetSelected() {
        for (int i = 0; i < itemStates.length; i++) {
            if (itemStates[i] == 2) {
                itemStates[i] = 1; // Đặt lại về "CHOOSE" nếu đang là "SELECTED"
            }
        }
    }

    private int getButtonIndex(Button button) {
        return switch (button.getId()) {
            case "btnItem1" -> 0;
            case "btnItem2" -> 1;
            case "btnItem3" -> 2;
            case "btnItem4" -> 3;
            case "btnItem5" -> 4;
            case "btnItem6" -> 5;
            case "btnItem7" -> 6;
            case "btnItem8" -> 7;
            default -> -1;
        };
    }

    private void savePoint() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Point.txt"))) {
            writer.write(String.valueOf(point));
        }
    }

    // Lưu liên kết ảnh của item đã chọn vào một file riêng
    private void saveSelectedImage(String imagePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("SelectedImage.txt"))) {
            writer.write(imagePath);
        }
    }

    // Tải ảnh đã chọn từ file `SelectedImage.txt`
    private void loadSelectedImage() throws IOException {
        File file = new File("SelectedImage.txt");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String selectedImage = reader.readLine();
                // Xử lý ảnh đã tải, ví dụ: hiển thị hoặc lưu lại vào biến nếu cần
            }
        }
    }
}
