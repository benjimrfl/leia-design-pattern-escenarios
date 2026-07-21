public class NotificationManager {
    private boolean isScreenOn;
    private boolean isSilentMode;

    public NotificationManager(boolean isScreenOn, boolean isSilentMode) {
        this.isScreenOn = isScreenOn;
        this.isSilentMode = isSilentMode;
    }

    public void receiveMessage(String message) {
        if (isScreenOn) {
            System.out.println("New message: " + message);
        } else if (!isSilentMode) {
            System.out.println("Message preview: " + message.substring(0, Math.min(10, message.length())) + "...");
        } else {
            System.out.println("Message received silently.");
        }
    }

    public void setScreenOn(boolean value) {
        isScreenOn = value;
    }

    public void setSilentMode(boolean value) {
        isSilentMode = value;
    }
}
