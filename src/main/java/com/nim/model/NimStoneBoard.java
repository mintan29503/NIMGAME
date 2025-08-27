package main.java.com.nim.model;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Circle;
import javafx.stage.Screen;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import javafx.scene.Node;

public class NimStoneBoard implements Serializable{
    private transient  GridPane gridPane;
    private int selectedRow = -1; // Để theo dõi hàng đã được chọn, ban đầu chưa chọn hàng nào
    private int stoneCount = 0;  // Đếm số lượng viên đá còn lại
    private int currentPlayerIndex = 0;
    private transient  Label lbNotify;
    private List<Integer> stonesPerRow;
    private int rowOfBord;
    private int colOfBord;
    //Sound effect
    AudioManager audioManager = AudioManager.getInstance();
    public GridPane getGridPane() {
		return gridPane;
	}

    public int getcurrentPlayerIndex() {
    	return currentPlayerIndex;
    }

	public void setGridPane(GridPane gridPane) {
		this.gridPane = gridPane;
	}



	public int getSelectedRow() {
		return selectedRow;
	}



	public void setSelectedRow(int selectedRow) {
		this.selectedRow = selectedRow;
	}



	public int getStoneCount() {
		return stoneCount;
	}



	public void setStoneCount(int stoneCount) {
		this.stoneCount = stoneCount;
	}



	public Label getLbNotify() {
		return lbNotify;
	}



	public void setLbNotify(Label lbNotify) {
		this.lbNotify = lbNotify;
	}


	public NimStoneBoard() {
		
	}
	
	// CREATE NIMGAME
    public void createGameFile(String fileName, int numberOfRows) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            // Ghi thông tin người chơi hiện tại (giả sử bắt đầu với người chơi 1)
            writer.write("0");  // 0 là người chơi 1, 1 là người chơi 2
            writer.newLine();

            // Ghi trạng thái hàng đang chọn (-1 là chưa chọn hàng nào)
            writer.write("-1");
            writer.newLine();

            // Ghi trạng thái của từng hàng
            Random random = new Random();
            int stonesInPreviousRow = 0;
            int stonesInThisRow = 0;
            for (int row = 0; row < numberOfRows; row++) {
                stonesInThisRow = stonesInPreviousRow + random.nextInt(2) + 1; // Ngẫu nhiên, lớn hơn hàng trước
                StringBuilder rowState = new StringBuilder();
                for (int col = 0; col < stonesInThisRow; col++) {
                    rowState.append("1");  // Ban đầu tất cả các viên đá đều hiển thị
                }
                writer.write(rowState.toString());
                writer.newLine();
                stonesInPreviousRow = stonesInThisRow;
            }
            writer.write(numberOfRows + "");
            rowOfBord = numberOfRows;
            writer.newLine();
            
            writer.write(stonesInThisRow + "");
            colOfBord = stonesInThisRow;
            writer.newLine();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // LOAD GAME
    public void loadGameFromFile(String fileName, Label lbNotify) throws IOException {
    	stoneCount = 0;
        this.lbNotify = lbNotify; // Khôi phục lbNotify
        gridPane = new GridPane(); // Khởi tạo lại GridPane sau khi tải file

        List<String> lines = new ArrayList<>();

        // Đọc toàn bộ nội dung file vào danh sách
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);  // Thêm từng dòng vào danh sách
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Kiểm tra xem danh sách có ít nhất 2 dòng không
        if (lines.size() < 2) {
            System.out.println("File không đủ thông tin cần thiết.");
            return;
        }

        // Đọc 2 dòng cuối cùng để lấy số hàng và số cột
        int numberOfRows = Integer.parseInt(lines.get(lines.size() - 2));  // Dòng thứ 2 từ cuối là số hàng
        int maxColumns = Integer.parseInt(lines.get(lines.size() - 1));    // Dòng cuối là số cột

        // Lấy kích thước màn hình 
        double screenHeight = 569;
        double screenWidth = 979;

        // Tính toán kích thước viên đá dựa trên số lượng hàng và cột
        double stoneSize = Math.min(screenWidth / maxColumns, screenHeight / numberOfRows);  // Lấy kích thước nhỏ hơn giữa chiều rộng và chiều cao
        rowOfBord = numberOfRows;
        colOfBord = maxColumns;
        System.out.println(screenWidth);
        System.out.println(maxColumns);
        System.out.println(screenHeight);
        System.out.println(numberOfRows);
        // Xóa bảng hiện tại
        gridPane.getChildren().clear();

        // Đọc thông tin người chơi và hàng đang chọn từ dòng đầu tiên
        currentPlayerIndex = Integer.parseInt(lines.get(0));  // Người chơi hiện tại là dòng đầu tiên
        selectedRow = Integer.parseInt(lines.get(1));  // Hàng đang chọn là dòng thứ hai
        
        
        
        // Tạo hình ảnh viên đá
        Image stoneImage = new Image(getClass().getResourceAsStream(loadSelectedImageLink()));

        // Đọc và tạo các viên đá từ trạng thái của từng hàng (bắt đầu từ dòng thứ 3 đến dòng thứ n-2)
        for (int rowIndex = 2; rowIndex < lines.size() - 2; rowIndex++) {
            String rowState = lines.get(rowIndex);  // Lấy trạng thái của hàng từ file
            int stonesInThisRow = rowState.length();

            for (int col = 0; col < stonesInThisRow; col++) {
                ImageView stone = new ImageView(stoneImage);
                stone.setFitWidth(stoneSize * 0.9);  // Giảm kích thước một chút để tạo khoảng cách
                stone.setFitHeight(stoneSize * 0.9); // Tương tự cho chiều cao
                boolean isVisible = rowState.charAt(col) == '1';  // Check the stone state
        		stone.setVisible(isVisible);  // Đặt trạng thái hiển thị của viên đá	 
                if(isVisible) {

                    	stoneCount++;
                    	System.out.println(stoneCount);
                	}
                

                final int currentRow = rowIndex - 2;  // Điều chỉnh lại chỉ số hàng
                stone.setOnMouseClicked(event -> {
                    if (selectedRow == -1 || selectedRow == currentRow) {
                    	audioManager.playClickEffect();
                        stone.setVisible(false);  // Ẩn viên đá khi nhấn
                        stoneCount--;
                        System.out.println(stoneCount);
                        selectedRow = currentRow;
                        lbNotify.setText("");  // Đặt lại thông báo
                    } else {
                    	audioManager.playErrorEffect();
                        lbNotify.setText("Only select stones in the same row!");
                    }
                });

                gridPane.add(stone, col, currentRow);
            }
        }

        // Thiết lập khoảng cách giữa các viên đá trong lưới
        gridPane.setHgap(stoneSize * 0.1);  // Khoảng cách ngang giữa các viên đá (10% kích thước viên đá)
        gridPane.setVgap(stoneSize * 0.1);  // Khoảng cách dọc giữa các viên đá (10% kích thước viên đá)
    }
    
    //loadImage 
    public String loadSelectedImageLink() throws IOException {
        String imageLink = null;
        try (BufferedReader reader = new BufferedReader(new FileReader("SelectedImage.txt"))) {
                imageLink = reader.readLine();
        }
        return imageLink; // Trả về đường link ở dòng thứ 9
    }


// SAVE GAME
// Save file
    public void saveGameStateToFile(String fileName, int currentPlayerIndex) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            // Lưu thông tin về người chơi hiện tại
            writer.write(String.valueOf(currentPlayerIndex)); // 0 hoặc 1
            writer.newLine();

            // Lưu số hàng đang chọn (đã được chọn)
            writer.write(String.valueOf(selectedRow)); // Hàng đã chọn
            writer.newLine();

            // Lưu trạng thái viên đá (0 hoặc 1 cho từng viên đá)
            for (int row = 0; row < rowOfBord; row++) {
                final int currentRow = row; // Declare currentRow as final for lambda
                StringBuilder stoneState = new StringBuilder();
                
                for (int col = 0; col < colOfBord; col++) {
                    final int currentCol = col; // Declare col as final
                    if (gridPane == null || gridPane.getChildren().isEmpty()) {
                        System.out.println("GridPane is not initialized or has no children.");
                        return;
                    } else {
                        Optional<javafx.scene.Node> optionalNode = gridPane.getChildren().stream()
                            .filter(node -> GridPane.getRowIndex(node) == currentRow && GridPane.getColumnIndex(node) == currentCol)
                            .findFirst();
                        
                        boolean isVisible = optionalNode.map(javafx.scene.Node::isVisible).orElse(false);  // Lấy trạng thái của viên đá
                        stoneState.append(isVisible ? "1" : "0");
                    }
                }
                
                writer.write(stoneState.toString()); // Lưu trạng thái từng hàng
                writer.newLine();
            }
            writer.write(String.valueOf(rowOfBord));
            writer.newLine();
            
            writer.write(String.valueOf(colOfBord));
            writer.newLine();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void resetSelection() {
        selectedRow = -1;  // Đặt lại hàng đã chọn sau khi kết thúc lượt
        lbNotify.setText("");  // Đặt lại thông báo khi bắt đầu lượt mới
    }
    
    public boolean isGameOver() {
        return stoneCount == 0;  // Kiểm tra xem còn viên đá nào không
    }
    
    public GridPane getBoard() {
        return gridPane;
    }
    
    // Logic cho AIProNormal (máy tính) để đưa ra nước đi (Người lấy que cuối là người chiến thắng)
    public void makeAIMoveProNormal() {
        if (stoneCount > 0) {
            int nimSum = calculateNimSum();  // Tính Nim-Sum của tất cả các hàng

            // Nếu Nim-Sum khác 0, AI có thể thực hiện nước đi để tạo lợi thế
            if (nimSum != 0) {
                for (int row = 0; row < gridPane.getRowCount(); row++) {
                    final int currentRow = row;
                    int stonesInRow = (int) gridPane.getChildren().stream()
                        .filter(node -> GridPane.getRowIndex(node) == currentRow && node.isVisible())
                        .count();

                    // Kiểm tra nếu hàng hiện tại có thể thay đổi để Nim-Sum bằng 0
                    int targetStones = stonesInRow ^ nimSum;  // Tính số viên đá cần giữ lại
                    if (targetStones < stonesInRow) {
                        // Xóa đi (stonesInRow - targetStones) viên đá
                        int stonesToRemove = stonesInRow - targetStones;
                        removeStonesFromRow(currentRow, stonesToRemove);
                        return;
                    }
                }
            }
            // Nếu Nim-Sum bằng 0, chọn ngẫu nhiên một hàng và bỏ ít nhất 1 viên đá
            makeRandomMove();
        }
    }
    
    private int calculateNimSum() {
        int nimSum = 0;
        for (int row = 0; row < gridPane.getRowCount(); row++) {
            final int currentRow = row;
            int stonesInRow = (int) gridPane.getChildren().stream()
                .filter(node -> GridPane.getRowIndex(node) == currentRow && node.isVisible())
                .count();
            nimSum ^= stonesInRow;  // Tính XOR của tất cả các hàng
        }
        return nimSum;
    }

    private void removeStonesFromRow(int row, int stonesToRemove) {
        final int currentRow = row;
        gridPane.getChildren().stream()
            .filter(node -> GridPane.getRowIndex(node) == currentRow && node.isVisible())
            .limit(stonesToRemove)  // Lấy số lượng viên đá cần xóa
            .forEach(node -> {
                node.setVisible(false);  // Ẩn viên đá
                stoneCount--;
            });

        this.selectedRow = currentRow;  // Cập nhật hàng đã chọn
        resetSelection();  // Đặt lại hàng đã chọn
    }

    private void makeRandomMove() {
        Random random = new Random();
        int row = -1;
        int stonesInRow = 0;

        // Tìm một hàng còn đá
        while (stonesInRow == 0) {
            row = random.nextInt(gridPane.getRowCount());
            final int currentRow = row;

            stonesInRow = (int) gridPane.getChildren().stream()
                .filter(node -> GridPane.getRowIndex(node) == currentRow && node.isVisible())
                .count();
        }

        final int selectedRow = row;
        gridPane.getChildren().stream()
            .filter(node -> GridPane.getRowIndex(node) == selectedRow && node.isVisible())
            .findFirst()
            .ifPresent(node -> {
                node.setVisible(false);  // Ẩn viên đá
                stoneCount--;
                this.selectedRow = selectedRow;  // Cập nhật hàng đã chọn
            });

        resetSelection();  // Đặt lại hàng đã chọn
    }   
    
    public void makeAIMoveEasyNormal() {
        if (stoneCount > 0) {
            Random random = new Random();
            // Tạo một số ngẫu nhiên từ 0 đến 1
            double chance = random.nextDouble();

            // Nếu số ngẫu nhiên nhỏ hơn hoặc bằng 0.5, AI sẽ chơi tối ưu
            if (chance <= 0.5) {
                int nimSum = calculateNimSum();  // Tính Nim-Sum của tất cả các hàng

                // Nếu Nim-Sum khác 0, AI có thể thực hiện nước đi để tạo lợi thế
                if (nimSum != 0) {
                    for (int row = 0; row < gridPane.getRowCount(); row++) {
                        final int currentRow = row;
                        int stonesInRow = (int) gridPane.getChildren().stream()
                            .filter(node -> GridPane.getRowIndex(node) == currentRow && node.isVisible())
                            .count();

                        // Kiểm tra nếu hàng hiện tại có thể thay đổi để Nim-Sum bằng 0
                        int targetStones = stonesInRow ^ nimSum;  // Tính số viên đá cần giữ lại
                        if (targetStones < stonesInRow) {
                            // Xóa đi (stonesInRow - targetStones) viên đá
                            int stonesToRemove = stonesInRow - targetStones;
                            removeStonesFromRow(currentRow, stonesToRemove);
                            return;
                        }
                    }
                }
                // Nếu Nim-Sum bằng 0, chọn ngẫu nhiên một hàng và bỏ ít nhất 1 viên đá
                makeRandomMove();
            } else {
                // Nếu số ngẫu nhiên lớn hơn 0.5, chọn ngẫu nhiên một hàng và bỏ ít nhất 1 viên đá
                makeRandomMove();
            }
        }
    }

}
