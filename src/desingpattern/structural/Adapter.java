package desingpattern.structural;

public class Adapter {
}

interface MediaPlayer {
    void play(String filename);
}

class Mp3Player implements MediaPlayer {

    @Override
    public void play(String filename) {
        System.out.println("Playing" + filename);
    }
}

class Mp4Player {
    public void player(String filename) {
        System.out.println("Playing" + filename);
    }
}

class Mp4Adapter implements MediaPlayer {

    private final Mp4Player mp4Player;

    public Mp4Adapter(Mp4Player mp4Player) {
        this.mp4Player = mp4Player;
    }

    public void play(String filename) {
        mp4Player.player(filename);
    }

    public static void main(String[] args) {
        MediaPlayer mediaPlayer = new Mp4Adapter(new Mp4Player());
        mediaPlayer.play("mp4/a.wav");
    }
}