import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class AudioEngine {

   
    private MediaPlayer player;
    private Song currentSong;

    // play
    public void play(Song song, Runnable onEnd) {
        try {
            if (player != null &&
                currentSong != null &&
                currentSong.getFilePath().equals(song.getFilePath())) {

                // resume
                if (player.getStatus() == MediaPlayer.Status.PAUSED) {
                    player.play(); 
                    return;        
                }
            }

            //stop 
            if (player != null) {
                player.stop();
            }

            //load file for engine 
            File file = new File(song.getFilePath());

// conveter path to object
            Media media = new Media(file.toURI().toString());

            // 🎧 Create MediaPlayer with that media
            player = new MediaPlayer(media);

            //store current song reference
            currentSong = song;

            // auto start
            player.setOnEndOfMedia(onEnd);

            //start playing
            player.play();

        } catch (Exception e) {

         // error handling
            ExceptionHandler.handle(e);
        }
    }

    //pause
    public void pause() {
        try {
            if (player != null) {

                // ⏸ Pause → does NOT reset time
                player.pause();
            }
        } catch (Exception e) {
            ExceptionHandler.handle(e);
        }
    }

    //stop
    public void stop() {
        try {
            if (player != null) {

                
                player.stop();

           
                currentSong = null;
            }
        } catch (Exception e) {
            ExceptionHandler.handle(e);
        }
    }

    //volume
    public void setVolume(double v) {

   
        if (player != null) {
            player.setVolume(v);
        }
    }
}