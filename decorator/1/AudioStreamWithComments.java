public class AudioStreamWithComments implements AudioStream {
    private String trackName;
    private String authorComment;

    public AudioStreamWithComments(String trackName, String authorComment) {
        this.trackName = trackName;
        this.authorComment = authorComment;
    }

    @Override
    public void play() {
        System.out.println("Playing: " + trackName + " [Comment: " + authorComment + "]");
    }
}
