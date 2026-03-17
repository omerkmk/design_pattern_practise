package Bridge.Example1;

public class Windows extends Os{
   public Windows(MediaPlayer mediaPlayer) {
    super(mediaPlayer);
   }

    @Override
    public void play() {
       mediaPlayer.play();
        System.out.println("on Windows");
    }

}
