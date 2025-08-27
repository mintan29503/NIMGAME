package main.java.com.nim.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import main.java.com.nim.model.AudioManager;
import main.java.com.nim.model.changeViewController;

import java.io.*;
import java.net.URL;
import java.util.ResourceBundle;

public class storeMusicController implements Initializable {
    @FXML
    Button btnBack;
    
    @FXML
    Button btnIcon;
    
    @FXML
    Label lbPoint;

    @FXML
    Label lbError;

    @FXML
    Button btnItem1, btnItem2, btnItem3, btnItem4, btnItem5, btnItem6, btnItem7, btnItem8;

    @FXML
    Label lbItem1, lbItem2, lbItem3, lbItem4, lbItem5, lbItem6, lbItem7, lbItem8;
    
    @FXML
    Button itemMusic1, itemMusic2, itemMusic3, itemMusic4, itemMusic5, itemMusic6, itemMusic7, itemMusic8;
    
    Stage stage;
    AudioManager audioManager = AudioManager.getInstance();
    int point;
    int[] itemStates = new int[8];
    int[] itemPrices = {50, 50, 50, 50, 50, 50, 50, 50}; // Giá của các item
    boolean statusReviewMusic;

    private final String[] musicPaths = {
            "src/main/resources/assets/sounds/bgms1.mp3",
            "src/main/resources/assets/sounds/bgms2.mp3",
            "src/main/resources/assets/sounds/bgms3.mp3",
            "src/main/resources/assets/sounds/bgms4.mp3",
            "src/main/resources/assets/sounds/bgms5.mp3",
            "src/main/resources/assets/sounds/bgms6.mp3",
            "src/main/resources/assets/sounds/bgms7.mp3",
            "src/main/resources/assets/sounds/bgms8.mp3"
        };
    
    //Phat nhac
    // Gọi nhạc review khi nhấn vào nút tương ứng
    public void playPreview(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        int itemIndex = getButtonReviewIndex(clickedButton);

        if (itemIndex != -1) {
            audioManager.playReviewMusic(musicPaths[itemIndex]);
        }
    }

    // Cập nhật phương thức getButtonIndex để trả về itemIndex tương ứng với từng Button
    private int getButtonReviewIndex(Button button) {
        return switch (button.getId()) {
            case "itemMusic1" -> 0;
            case "itemMusic2" -> 1;
            case "itemMusic3" -> 2;
            case "itemMusic4" -> 3;
            case "itemMusic5" -> 4;
            case "itemMusic6" -> 5;
            case "itemMusic7" -> 6;
            case "itemMusic8" -> 7;
            default -> -1;
        };
    }


    public void back(ActionEvent e) {
        audioManager.playButtonEffect();
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/menu.fxml");
    }
    
    public void icon(ActionEvent e) {
        audioManager.playButtonEffect();
        changeViewController changeViewController = new changeViewController();
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        changeViewController.changeScene(stage, "/main/resources/fxml/store.fxml");
    } 

    public void loadPoint() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("Point.txt"))) {
            String point = reader.readLine();
            this.point = Integer.parseInt(point);
            lbPoint.setText(point + "PT");
        }
    }

    public void loadButtonItem() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("StoreMusic.txt"))) {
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("StoreMusic.txt"))) {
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

        if (itemStates[itemIndex] == 0 && point >= itemPrices[itemIndex]) { 
            // Nếu trạng thái là "BUY" và đủ điểm
            audioManager.playButtonEffect();
            point -= itemPrices[itemIndex]; 
            lbPoint.setText(point + "PT");
            itemStates[itemIndex] = 1; // Chuyển sang "CHOOSE"
            lbError.setText("");
        } else if (itemStates[itemIndex] == 1) { 
            // Nếu trạng thái là "CHOOSE"
            audioManager.playButtonEffect();
            resetSelected(); 
            itemStates[itemIndex] = 2; // Chuyển sang "SELECTED"
            lbError.setText("");

            // Phát nhạc nền ngay lập tức khi chọn
            String selectedMusicPath = musicPaths[itemIndex];
            audioManager.changeBackgroundMusic(selectedMusicPath);

            // Lưu lại link ảnh của item được chọn vào file riêng
            saveSelectedImage(selectedMusicPath);
        }

        if (itemStates[itemIndex] == 0 && point < itemPrices[itemIndex]) {
            lbError.setText("You don't have enough points");
            audioManager.playErrorEffect();
        }

        updateButtonStates();

        try {
            saveButtonStates();
            savePoint(); 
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("SelectedMusic.txt"))) {
            writer.write(imagePath);
        }
    }

    // Tải ảnh đã chọn từ file `SelectedImage.txt`
    private void loadSelectedImage() throws IOException {
        File file = new File("SelectedMusic.txt");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String selectedImage = reader.readLine();
                // Xử lý ảnh đã tải, ví dụ: hiển thị hoặc lưu lại vào biến nếu cần
            }
        }
    }
}
