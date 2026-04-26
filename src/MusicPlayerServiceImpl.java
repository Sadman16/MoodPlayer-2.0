
public class MusicPlayerServiceImpl implements MusicPlayerService {

   
    private AudioEngine engine = new AudioEngine();

    //  auto-next 
    @Override
    public void play(Song song, Runnable onEnd) {

       
        engine.play(song, onEnd);
    }

    // oause  song
    @Override
    public void pause() {

        // pause  to AudioEngine
        engine.pause();
    }

    //  Stopsong
    @Override
    public void stop() {

        // stop to AudioEngine
        engine.stop();
    }

    // volume
    @Override
    public void setVolume(double v) {

        // volume control to AudioEngine
        engine.setVolume(v);
    }

  // this is  auto-generated 
    @Override
    public void play(Song s) {

       
        throw new UnsupportedOperationException("Not supported yet.");
    }//unimplemented method only for thius
}