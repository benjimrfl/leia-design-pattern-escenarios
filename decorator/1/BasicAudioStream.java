public class BasicAudioStream implements AudioStream {
    private String trackName;

    public BasicAudioStream(String trackName) {
        this.trackName = trackName;
    }

    @Override
    public void play() {
        System.out.println("Playing: " + trackName);
    }
}
