package Bridge.Example1;

public class Main {
    public static void main(String[] args) {

        MediaPlayer video = new VideoPlayer();
        Os macOS = new MacOs(video);
        macOS.play();



    }
}
