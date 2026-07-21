public class DarkThemeVideoPlayer {
    public void play(String videoPath) {
        System.out.println("Playing video in dark theme: " + videoPath);
    }

    public void toggleSubtitles(boolean enable) {
        System.out.println("Subtitles " + (enable ? "enabled" : "disabled") + " in dark theme");
    }
} // Additional media types or themes may be supported (e.g., code diff viewers, sepia theme), requiring decoupling of abstraction and implementation.
