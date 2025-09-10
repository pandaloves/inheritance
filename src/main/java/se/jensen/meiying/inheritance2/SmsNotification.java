package se.jensen.meiying.inheritance2;

public class SmsNotification extends Notification {
    private String senderName;

    public SmsNotification(String recipient, String subject, String message, String createdAt, String senderName) {
        super(recipient, subject, message, createdAt);
        this.senderName = senderName;
    }

    public String getSenderName() {
        return senderName;
    }

    @Override
    public void send() {
        System.out.println("Sending the SMS from:" + getRecipient() +
                "; Subject: " + getSubject() +
                "; Message: " + getMessage() +
                "; Tiden: " + getCreatedAt());
    }
}
