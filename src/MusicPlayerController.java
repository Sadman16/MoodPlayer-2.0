import java.util.ArrayList;
import java.util.List;

public class MusicPlayerController {

    private MusicPlayerService service;
    private Library library;
    private SearchEngine searchEngine; 

    public MusicPlayerController(MusicPlayerService service, Library library) {
        this.service = service;
        this.library = library;
        this.searchEngine = new SearchEngine();
    }

    // it helps to play the songs
    public void play(Song song, Runnable onEnd) {
        try {
            service.play(song, onEnd);
        } catch (Exception e) {
            ExceptionHandler.handle(e);
        }
    }

    public void pause() {
        try {
            service.pause();
        } catch (Exception e) {
            ExceptionHandler.handle(e);
        }
    }

    public void stop() {
        try {
            service.stop();
        } catch (Exception e) {
            ExceptionHandler.handle(e);
        }
    }

    public void setVolume(double v) {
        try {
            service.setVolume(v);
        } catch (Exception e) {
            ExceptionHandler.handle(e);
        }
    }

   // for categoryes such as bangla,
    public List<Song> getSongsByCategory(String category) {

        List<Song> result = new ArrayList<>();

        for (Song s : library.getSongs()) {
            if (category.equals("ALL") ||
                s.getCategory().equalsIgnoreCase(category)) {
                result.add(s);
            }
        }

        return result;
    }

    // it search songs by using searchengine
    public List<Song> search(String keyword, String category) {

        try {
            return searchEngine.search(library.getSongs(), keyword, category);
        } catch (Exception e) {
            ExceptionHandler.handle(e);
        }

        return new ArrayList<>();
    }

   
    public List<Song> getAllSongs() {
        return library.getSongs();
    }
}