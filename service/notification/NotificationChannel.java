package service.notification;

public interface NotificationChannel {
    void send(NotificationMessage message);
}