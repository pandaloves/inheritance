package se.jensen.meiying.inheritance2;

public class EmailNotification extends Notification {
    private String fromAddress;

    public EmailNotification(String recipient, String subject, String message, String createdAt, String fromAddress) {
        super(recipient, subject, message, createdAt);
        this.fromAddress = fromAddress;
    }

    public String getFromAddress() {
        return fromAddress;
    }

    @Override
    public void send() {
        System.out.println("Sending the email from:" + getRecipient() +
                "; Subject: " + getSubject() +
                "; Message: " + getMessage() +
                "; Tiden: " + getCreatedAt());
    }
}
