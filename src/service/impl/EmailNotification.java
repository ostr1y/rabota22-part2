package service.impl;

import service.NotificationService;

public class EmailNotification implements NotificationService {
    @Override
    public void sendNotification(String message, String recipient) {
        if (recipient != null && recipient.contains("@") && recipient.contains(".")) {
            System.out.printf("[EMAIL] на адрес %s отправлено письмо: %s%n", recipient, message);
        } else {
            System.out.println("[EMAIL] некорректный адрес: " + recipient);
        }
    }
}
