public class AudioStreamWithEffects implements AudioStream {
    private String trackName;
    private boolean echoEnabled;
    private boolean reverbEnabled;
    private boolean distortionEnabled;

    public AudioStreamWithEffects(String trackName, boolean echo, boolean reverb, boolean distortion) {
        this.trackName = trackName;
        this.echoEnabled = echo;
        this.reverbEnabled = reverb;
        this.distortionEnabled = distortion;
    }

    @Override
    public void play() {
        System.out.print("Playing: " + trackName);

        if (echoEnabled) {
            System.out.print(" [Echo]");
        }

        if (reverbEnabled) {
            System.out.print(" [Reverb]");
        }

        if (distortionEnabled) {
            System.out.print(" [Distortion]");
        }

        System.out.println();
    }
}
