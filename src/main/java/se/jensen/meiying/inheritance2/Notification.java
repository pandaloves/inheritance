package se.jensen.meiying.inheritance2;

// Övning 5: Notifikationssystem

import java.time.LocalDateTime;

public abstract class Notification {
    private String recipient;
    private String subject;
    private String message;
    private LocalDateTime createdAt;

    public Notification(String recipient, String subject, String message, String createdAt) {
        this.recipient = recipient;
        this.subject = subject;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public String getRecipient() {
        return recipient;
    }

    public String getSubject() {
        return subject;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public abstract void send();
}
