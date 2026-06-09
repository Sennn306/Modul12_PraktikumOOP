package Notification;

public class SMS implements SMSNotif {
    public void sendSMS(String message) {
        System.out.println("SMS: " + message);
    }
}
