package FactoryPattern;

public class OrderService {
    public void order(){
        System.out.println("Placed order");
        Notification notification = NotificationFactory.getNotification("EMAIL");
        notification.send();
    }
}
