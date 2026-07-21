public class Main {
    public static void main(String[] args) {
        AudioStream track1 = new BasicAudioStream("track1.mp3");
        track1.play();

        AudioStream track2 = new AudioStreamWithEffects("track2.mp3", true, false, true);
        track2.play();

        AudioStream track3 = new AudioStreamWithComments("track3.mp3", "This track was recorded live in Berlin.");
        track3.play();
    }
} // Additional audio features (e.g., surround, compression, spatial audio) may need to be applied selectively without altering base audio classes.
