public class VolumeControl {

    private double volume = 0.5; // default 50%

    public void setVolume(double volume) {
        if (volume >= 0 && volume <= 1) {
            this.volume = volume;
        }
    }

    public double getVolume() {
        return volume;
    }
}