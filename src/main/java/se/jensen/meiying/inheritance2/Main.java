package se.jensen.meiying.inheritance2;

public class Main {
    public static void main(String[] args) {
        EmailNotification emailNotification = new EmailNotification("Amy", "Test1", "Hej!", "2025-09-09", "amy@example.com");
        emailNotification.send();

        SmsNotification smsNotification = new SmsNotification("Karl", "Test2", "Hej!!!", "2025-09-10", "karl@example.com");
        smsNotification.send();

        PushNotification pushNotification = new PushNotification("Bill", "test3", "Hej!!", "2025-09-09", "0102");
        pushNotification.send();
    }
}
