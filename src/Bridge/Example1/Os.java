package Bridge.Example1;

public abstract class Os {
    protected MediaPlayer mediaPlayer;

    public Os(MediaPlayer mediaPlayer) {
        this.mediaPlayer = mediaPlayer;
    }

    abstract public void play();

}
