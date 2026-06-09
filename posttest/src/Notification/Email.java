package Notification;

public class Email implements EmailNotif {
    public void sendEmail(String message) {
        System.out.println("Email: " + message);
    }
}
