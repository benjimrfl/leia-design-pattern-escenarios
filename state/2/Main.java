public class Main {
    public static void main(String[] args) {
        NotificationManager manager = new NotificationManager(true, false);
        manager.receiveMessage("Hey, are you coming to the meeting later?");

        manager.setScreenOn(false);
        manager.receiveMessage("Reminder: send the report by 6 PM.");

        manager.setSilentMode(true);
        manager.receiveMessage("System update available.");
    }
} // As notification behavior expands (e.g., do-not-disturb, driving mode), handling state logic through conditionals becomes unmanageable.
