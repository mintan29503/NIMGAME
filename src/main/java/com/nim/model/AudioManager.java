package main.java.com.nim.model;

import javafx.animation.PauseTransition;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class AudioManager {
    private static AudioManager instance; // Singleton instance
    private MediaPlayer backgroundMusicPlayer;
    private MediaPlayer buttonEffectPlayer;
    private MediaPlayer clickEffectPlayer;
    private MediaPlayer errorEffectPlayer;
    private MediaPlayer reviewMusicPlayer;
    private double backgroundMusicPosition; // Vị trí hiện tại của nhạc nền khi tạm dừng

    private String backgroundMusic;
    private String buttonEffect;
    private String clickEffect;
    private String errorEffect;
    
    //Cưa hàng nhạc nền
 // Phương thức tạm dừng nhạc nền và lưu lại vị trí
    public void pauseBackgroundMusic() {
        if (backgroundMusicPlayer != null) {
            backgroundMusicPosition = backgroundMusicPlayer.getCurrentTime().toMillis();
            backgroundMusicPlayer.pause();
        }
    }

    // Phương thức tiếp tục nhạc nền từ vị trí bị tạm dừng
    public void resumeBackgroundMusic() {
        if (backgroundMusicPlayer != null) {
            backgroundMusicPlayer.setStartTime(Duration.millis(backgroundMusicPosition));
            backgroundMusicPlayer.play();
        }
    }

    // Phương thức phát nhạc review trong 10 giây
    public void playReviewMusic(String musicPath) {
        pauseBackgroundMusic(); // Tạm dừng nhạc nền
        
        if (reviewMusicPlayer != null) {
            reviewMusicPlayer.stop();
        }
        
        Media reviewMusic = new Media(new File(musicPath).toURI().toString());
        reviewMusicPlayer = new MediaPlayer(reviewMusic);
        reviewMusicPlayer.play();

        // Dừng nhạc review sau 10 giây và tiếp tục nhạc nền
        reviewMusicPlayer.setOnEndOfMedia(this::resumeBackgroundMusic);
        new Timeline(new KeyFrame(Duration.seconds(10), e -> {
            reviewMusicPlayer.stop();
            resumeBackgroundMusic();
        })).play();
    }
    
    public String loadSelectedMusicLink(){
        String imageLink = null;
        BufferedReader reader = null;
		try {
			reader = new BufferedReader(new FileReader("SelectedMusic.txt"));
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
                try {
					imageLink = reader.readLine();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
        return imageLink; // Trả về đường link ở dòng thứ 9
    }
    
    // Private constructor to prevent instantiation
    private AudioManager() {
        backgroundMusic = loadSelectedMusicLink();
        buttonEffect = "src/main/resources/assets/sounds/click.wav";
        clickEffect = "src/main/resources/assets/sounds/coin.wav";
        errorEffect = "src/main/resources/assets/sounds/error.wav";
    }

    // Method to get the singleton instance
    public static AudioManager getInstance() {
        if (instance == null) {
            instance = new AudioManager();
        }
        return instance;
    }

    // Phương thức khởi tạo và phát nhạc nền
    public void playBackgroundMusic() {
        if (backgroundMusicPlayer != null) {
            backgroundMusicPlayer.stop();
        }
        Media backgroundMusic = new Media(new File(this.backgroundMusic).toURI().toString());
        backgroundMusicPlayer = new MediaPlayer(backgroundMusic);
        backgroundMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        backgroundMusicPlayer.play();
    }
    
    public void changeBackgroundMusic(String path) {
        if (reviewMusicPlayer != null) {
            reviewMusicPlayer.stop();
        }
        this.backgroundMusic = path;
        if (backgroundMusicPlayer != null) {
            backgroundMusicPlayer.stop();
        }
        Media backgroundMusic = new Media(new File(this.backgroundMusic).toURI().toString());
        backgroundMusicPlayer = new MediaPlayer(backgroundMusic);
        backgroundMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        backgroundMusicPlayer.play();
    }
    
    public void changeToBackgroundMusic() {
        if (reviewMusicPlayer != null) {
            reviewMusicPlayer.stop();
        }
        this.backgroundMusic = loadSelectedMusicLink();
        if (backgroundMusicPlayer != null) {
            backgroundMusicPlayer.stop();
        }
        Media backgroundMusic = new Media(new File(this.backgroundMusic).toURI().toString());
        backgroundMusicPlayer = new MediaPlayer(backgroundMusic);
        backgroundMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        backgroundMusicPlayer.play();
    }

    // Phương thức dừng nhạc nền
    public void stopBackgroundMusic() {
        if (backgroundMusicPlayer != null) {
            backgroundMusicPlayer.stop();
        }
    }

    // Phương thức phát hiệu ứng âm thanh khi nhấn nút
    public void playButtonEffect() {
        if (buttonEffectPlayer != null) {
            buttonEffectPlayer.stop();
        }
        Media sound = new Media(new File(this.buttonEffect).toURI().toString());
        buttonEffectPlayer = new MediaPlayer(sound);
        buttonEffectPlayer.play();
    }

    // Phương thức phát hiệu ứng âm thanh khi nhấn nút click
    public void playClickEffect() {
        if (clickEffectPlayer != null) {
            clickEffectPlayer.stop();
        }
        Media sound = new Media(new File(this.clickEffect).toURI().toString());
        clickEffectPlayer = new MediaPlayer(sound);
        clickEffectPlayer.play();
    }

    // Phương thức phát hiệu ứng âm thanh lỗi
    public void playErrorEffect() {
        if (errorEffectPlayer != null) {
            errorEffectPlayer.stop();
        }
        Media sound = new Media(new File(this.errorEffect).toURI().toString());
        errorEffectPlayer = new MediaPlayer(sound);
        errorEffectPlayer.setVolume(0.7);
        errorEffectPlayer.play();
    }

    // Phương thức điều chỉnh âm lượng nhạc nền
    public void setBackgroundMusicVolume(double volume) {
        if (backgroundMusicPlayer != null) {
            backgroundMusicPlayer.setVolume(volume);
        }
    }

    // Phương thức điều chỉnh âm lượng hiệu ứng khi nhấn nút
    public void setButtonEffectVolume(double volume) {
        if (buttonEffectPlayer != null) {
            buttonEffectPlayer.setVolume(volume);
        }
    }

    // Phương thức điều chỉnh âm lượng hiệu ứng khi nhấn click
    public void setClickEffectVolume(double volume) {
        if (clickEffectPlayer != null) {
            clickEffectPlayer.setVolume(volume);
        }
    }

    // Phương thức điều chỉnh âm lượng hiệu ứng âm thanh lỗi
    public void setErrorEffectVolume(double volume) {
        if (errorEffectPlayer != null) {
            errorEffectPlayer.setVolume(volume);
        }
    }
}
