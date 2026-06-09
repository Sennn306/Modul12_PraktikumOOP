package Notification;

public class WhatsApp implements WhatsAppNotif {
    public void sendWhatsApp(String message) {
        System.out.println("WhatsApp: " + message);
    }
}
