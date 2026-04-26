import java.util.ArrayList;
import java.util.List;

public class SearchEngine {

   // start search method
    public List<Song> search(List<Song> songs, String keyword, String category) {

       
        List<Song> startsWith = new ArrayList<Song>();
        List<Song> wordMatch = new ArrayList<Song>();
        List<Song> contains = new ArrayList<Song>();

                if (keyword == null) {
                    keyword = "";
        }

        //convert all key word to lowercase
        keyword = keyword.toLowerCase();

       
        for (Song s : songs) {

          
            boolean matchCategory = category.equals("ALL") ||
                    s.getCategory().equalsIgnoreCase(category);

            
            if (!matchCategory) continue;

            //convert all title to lowercase
            String title = s.getTitle().toLowerCase();

            //give the best 
            if (title.startsWith(keyword)) {
                startsWith.add(s);
            }

           //give the second best
            else {
               // cut the title into split
                String[] words = title.split(" ");

                boolean found = false;

                
                for (int i = 0; i < words.length; i++) {

             
                    if (words[i].startsWith(keyword)) {
                        found = true;
                        break;
                    }
                }

                //give third best
                if (found) {
                    wordMatch.add(s);
                }

              //give the 4th best
                else if (title.contains(keyword)) {
                    contains.add(s);
                }
            }
        }

        
        List<Song> result = new ArrayList<Song>();

        result.addAll(startsWith);
        result.addAll(wordMatch);
        result.addAll(contains);

      
        return result;
    }
}