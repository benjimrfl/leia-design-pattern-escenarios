public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean send() {
        String token = SessionManager.getPushTokenForUser(recipient);
        NotificationPayload payload = new NotificationPayload(token, message);
        return PushService.send(payload);
    }
}
