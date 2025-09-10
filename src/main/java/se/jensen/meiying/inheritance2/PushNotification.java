package se.jensen.meiying.inheritance2;

public class PushNotification extends Notification {
    private String deviceToken;

    public PushNotification(String recipient, String subject, String message, String createdAt, String deviceToken) {
        super(recipient, subject, message, createdAt);
        this.deviceToken = deviceToken;
    }

    public String getDeviceToken() {
        return deviceToken;
    }

    @Override
    public void send() {
        System.out.println("Pushing from:" + getRecipient() +
                "; Subject: " + getSubject() +
                "; Message: " + getMessage() +
                "; Tiden: " + getCreatedAt() +
                "; from the device: " + getDeviceToken()
        );
    }
}
