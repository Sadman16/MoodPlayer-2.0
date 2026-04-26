import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;

public class FileManager {

    public void loadSongs(Library library) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("songs.txt"));
            String line;

            while ((line = br.readLine()) != null) {

                // empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                // split into 4 parts
                String[] parts = line.split(",");

                // format (title, artist, path, category)
                if (parts.length < 4) {
                    System.out.println("Invalid line skipped: " + line);
                    continue;
                }

                //trim values
                String title = parts[0].trim();
                String artist = parts[1].trim();
                String path = parts[2].trim();
                String category = parts[3].trim();

               
                Song song = new Song(title, artist, path, category);

                // add to library
                library.addSong(song);
            }

            br.close();

        } 
        catch (Exception e) {
    ExceptionHandler.handle(e);
}

        
        System.out.println("Looking for file at: " + new File("songs.txt").getAbsolutePath());
    }
}