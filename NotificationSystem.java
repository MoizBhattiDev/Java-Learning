class Notification {
    private String message;
    Notification(String message){
        this.message = message;
    }
    public String getMessage(){
        return this.message;
    }
    public void send(){
        System.out.println("Sending notifications");
    }
}

class EmailNotifications extends Notification {
    EmailNotifications(String message){
        super(message);
    }
    @Override
    public void send(){
        System.out.println("Email " + getMessage());
    }
}

class SMSNotifications extends Notification {
    SMSNotifications(String message){
        super(message);
    }
    @Override
    public void send(){
        System.out.println("SMS: " + getMessage());
    }
}

class PushNotifications extends Notification {
    PushNotifications(String message){
        super(message);
    }
    @Override
    public void send(){
        System.out.println("Push: " + getMessage());
    }
}

public class NotificationSystem {


    public static void main(String[] args) {
        Notification n1 = new EmailNotifications("Welcome!");
        Notification n2 = new SMSNotifications("Your code is 1234");
        Notification n3 = new PushNotifications("New update available");

        notifyUser(n1);
        notifyUser(n2);
        notifyUser(n3);
    }
    public static void notifyUser(Notification noti){
        noti.send();
    }
}
