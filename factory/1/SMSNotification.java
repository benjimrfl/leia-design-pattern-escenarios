public class SMSNotification extends Notification {
    public SMSNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean send() {
        String phoneNumber = sanitizePhoneNumber(recipient);
        String smsPayload = "[SMS] " + message;
        return SmsGateway.sendSms(phoneNumber, smsPayload);
    }

    private String sanitizePhoneNumber(String number) {
        return number.replaceAll("[^\\d+]", "");
    }
}
