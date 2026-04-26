import java.util.*;

public class Library {


    private List<Song> songs = new ArrayList<>();

    
    // add to libary
    public void addSong(Song s) {

       // add to list
        songs.add(s);
    }

    // get song to libary
    public List<Song> getSongs() {
        return songs;
    }
}