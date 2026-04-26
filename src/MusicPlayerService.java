    public interface MusicPlayerService {

    // to play song
    void play(Song song, Runnable onEnd);

    // it will just pause ,dont stop
    void pause();

    // it fully stop the song
    void stop();

    // controle volume
    void setVolume(double v);

    public void play(Song s);
}