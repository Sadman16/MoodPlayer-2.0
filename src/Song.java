public class Song{
     
    private String title; 
    private String artist;
    private String filePath;
    private String category;
    
    public Song(String title,String artist,String filePath, String category){
    
         this.title=title;
         this.artist=artist;
         this.filePath=filePath;
         this.category=category;
    
    }
   public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    
    @Override
   public String toString() {
    return title + "-" + artist;
}
}