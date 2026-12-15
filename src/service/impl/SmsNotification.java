package service.impl;

import service.NotificationService;

public class SmsNotification implements NotificationService {
    @Override
    public void sendNotification(String message, String recipient) {
        if (recipient != null && recipient.matches("(?:\\+7|8)[0-9]{10}")) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.printf("[SMS] на номер %s отправлено сообщение: %s%n", recipient, message);
        } else {
            System.out.println("[SMS] некорректный номер: " + recipient);
        }
    }
}
