import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import java.util.List;

public class Main extends Application {


    private Library library = new Library();
    private FileManager fileManager = new FileManager();
    private MusicPlayerController controller;
    private int currentIndex = -1;
    private String currentCategory = "ALL";

    @Override
    public void start(Stage stage) {
        // file to library
        try {
            fileManager.loadSongs(library);
        } catch (Exception e) {
            ExceptionHandler.handle(e);
        }

        //Connect controller with servic
        controller = new MusicPlayerController(new MusicPlayerServiceImpl() {
            @Override
            public void play(Song s) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
        }, library);
        
        
        //home page
        // title
        Label title = new Label("MoodPlayer 2.0 🎧");
        title.setStyle(
            "-fx-text-fill:white;" +
            "-fx-font-size:28px;" +
            "-fx-font-family:'Verdana';" +
            "-fx-font-weight:bold;"
        );

        //search bar
        TextField homeSearch = new TextField();
        homeSearch.setPromptText("🔍 Search all songs...");
        homeSearch.setStyle(
            "-fx-background-color:#181818;" +
            "-fx-text-fill:white;" +
            "-fx-prompt-text-fill:gray;"
        );

        // category buttons
        Button banglaBtn = createButton("Bangla");
        Button englishBtn = createButton("English");
        Button hindiBtn = createButton("Hindi");
        Button otherBtn = createButton("Other");

        //layout
        VBox menuLayout = new VBox(20, title, homeSearch,banglaBtn, englishBtn, hindiBtn, otherBtn);

        menuLayout.setAlignment(Pos.CENTER);
        menuLayout.setStyle("-fx-background-color:#121212;");

        // create Scene
        Scene menuScene = new Scene(menuLayout, 420, 500);

        
        
        
        
       //second page
        // it will show song list
        ListView<Song> songList = new ListView<>();

        songList.setStyle(
            "-fx-background-color:#181818;" +
            "-fx-control-inner-background:#181818;" +
            "-fx-border-color:#181818;"
        );

        // if a song not found
        songList.setPlaceholder(new Label("No songs found"));

        // highlighting the playing song
        Label nowPlaying = new Label("Select a song");
        nowPlaying.setStyle("-fx-text-fill:#b3b3b3;");

        //search  inside song page
        TextField searchField = new TextField();
        searchField.setPromptText("🔍 Search songs...");
        searchField.setStyle(
            "-fx-background-color:#181818;" +
            "-fx-text-fill:white;" +
            "-fx-prompt-text-fill:gray;"
        );

        //Volume slider
        Slider volumeSlider = new Slider(0, 1, 0.5);


        volumeSlider.valueProperty().addListener((obs, o, n) -> {
            controller.setVolume(n.doubleValue());
        });

        //control buttons
        Button prevBtn = createButton("⏮");
        Button playBtn = createButton("▶");
        Button pauseBtn = createButton("⏸");
        Button stopBtn = createButton("⏹");
        Button nextBtn = createButton("⏭");
        Button backBtn = createButton("⬅ Back");

        // buttons horizontally
        HBox controls = new HBox(10, prevBtn, playBtn, pauseBtn, stopBtn, nextBtn);
        controls.setAlignment(Pos.CENTER);

        //layout for song page
        VBox songLayout = new VBox(10, searchField, nowPlaying, songList, volumeSlider, controls, backBtn);
        songLayout.setAlignment(Pos.CENTER);
        songLayout.setStyle("-fx-background-color:#121212; -fx-padding:20;");

        // song Scene
        Scene songScene = new Scene(songLayout, 420, 500);

     
        // SEARCH LOGIC
  

        // all song search
        homeSearch.setOnAction(e -> {
            currentCategory = "ALL";

            List<Song> results = controller.search(homeSearch.getText(), "ALL");

            songList.getItems().clear();
            songList.getItems().addAll(results);

            stage.setScene(songScene);
        });

        // category base search
        searchField.setOnKeyReleased(e -> {
            List<Song> results = controller.search(searchField.getText(), currentCategory);

            songList.getItems().clear();
            songList.getItems().addAll(results);
        });
        
        
        banglaBtn.setOnAction(e -> openCategory("Bangla", songList, stage, songScene));
        englishBtn.setOnAction(e -> openCategory("English", songList, stage, songScene));
        hindiBtn.setOnAction(e -> openCategory("Hindi", songList, stage, songScene));
        otherBtn.setOnAction(e -> openCategory("Other", songList, stage, songScene));

     
        // controls
       

        //play  song
        playBtn.setOnAction(e -> {
            currentIndex = songList.getSelectionModel().getSelectedIndex();
            if (currentIndex >= 0) playSong(songList, nowPlaying, nextBtn);
        });

        //next song
        nextBtn.setOnAction(e -> {
            if (currentIndex < songList.getItems().size() - 1) {
                currentIndex++;
                songList.getSelectionModel().select(currentIndex);
                playSong(songList, nowPlaying, nextBtn);
            }
        });

        //previous song
        prevBtn.setOnAction(e -> {
            if (currentIndex > 0) {
                currentIndex--;
                songList.getSelectionModel().select(currentIndex);
                playSong(songList, nowPlaying, nextBtn);
            }
        });

        //double click play
        songList.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                currentIndex = songList.getSelectionModel().getSelectedIndex();
                if (currentIndex >= 0) playSong(songList, nowPlaying, nextBtn);
            }
        });

        //pause
        pauseBtn.setOnAction(e -> controller.pause());

        // stop
        stopBtn.setOnAction(e -> controller.stop());

        //back to home
        backBtn.setOnAction(e -> stage.setScene(menuScene));

        // highlight current playing song
        songList.setCellFactory(lv -> new ListCell<Song>() {
            @Override
            // mark the previous playing song
            
            protected void updateItem(Song item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.toString());

                    if (getIndex() == currentIndex) {
                        setStyle("-fx-background-color:#1DB954; -fx-text-fill:black;");
                    } else {
                        setStyle("-fx-background-color:#181818; -fx-text-fill:white;");
                    }
                }
            }
        });

        
        stage.setTitle("MoodPlayer 2.0");
        stage.setScene(menuScene);
        stage.show();
    }

    // selected category
    private void openCategory(String category, ListView<Song> list, Stage stage, Scene scene) {
        currentCategory = category;
        list.getItems().setAll(controller.getSongsByCategory(category));
        stage.setScene(scene);
    }

    // play selected song
    private void playSong(ListView<Song> list, Label label, Button nextBtn) {
        Song s = list.getItems().get(currentIndex);

        // play via controller
        controller.play(s, () -> Platform.runLater(nextBtn::fire));

        label.setText("▶ Playing: " + s.getTitle());
    }

    // hover effect
    private Button createButton(String text) {
        Button b = new Button(text);

        String normal ="-fx-background-color:#1DB954;" +
                       "-fx-text-fill:black;" +
                       "-fx-font-weight:bold;" +
                       "-fx-padding:8 18;" +
                       "-fx-background-radius:20;";

        String hover =
            "-fx-background-color:#1ed760;" +
            "-fx-text-fill:black;" +
            "-fx-font-weight:bold;" +
            "-fx-padding:8 18;" +
            "-fx-background-radius:20;" +
            "-fx-scale-x:1.05;" +
            "-fx-scale-y:1.05;";

        b.setStyle(normal);

        //  enter
        b.setOnMouseEntered(e -> b.setStyle(hover));

        // exit
        b.setOnMouseExited(e -> b.setStyle(normal));

        return b;
    }

    public static void main(String[] args) {
        launch();
    }
}