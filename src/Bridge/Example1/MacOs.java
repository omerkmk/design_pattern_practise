package Bridge.Example1;

public class MacOs extends Os{

    public MacOs (MediaPlayer mediaPlayer) {
        super(mediaPlayer);
    }

    @Override
    public void play() {
        mediaPlayer.play();
        System.out.println("on MacOs");

    }

}
