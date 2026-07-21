public class ThirdPartyMetricsRecorder {
    public void record(String tag, String data, int severity) {
        System.out.println("METRIC[" + severity + "] " + tag + " -> " + data);
    }
}
