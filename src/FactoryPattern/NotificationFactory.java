package FactoryPattern;

public class NotificationFactory {
    public static Notification getNotification(String type) {
        if("EMAIL".equals(type)){
            return new EmailNotification();
        } else if ("SMS".equals(type)){
            return new SmsNotification();
        }
        throw new IllegalArgumentException("Invalid Type");
    }
}
