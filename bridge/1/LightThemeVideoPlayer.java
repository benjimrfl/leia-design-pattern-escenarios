public class LightThemeVideoPlayer {
    public void play(String videoPath) {
        System.out.println("Playing video in light theme: " + videoPath);
    }

    public void toggleSubtitles(boolean enable) {
        System.out.println("Subtitles " + (enable ? "enabled" : "disabled") + " in light theme");
    }
}
