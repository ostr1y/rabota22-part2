package billing;

import model.FerryTicket;
import service.NotificationService;

// система учета

import java.util.Locale;

public class FerryTerminal {
    // статистика
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0;
    private final NotificationService notificationService;

    public FerryTerminal(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // оплата билета + обновление статистики
    public void processPayment(FerryTicket ticket, String contact, double finalPrice) {
        totalRevenue += finalPrice;
        totalOrdersCount++;

        String receipt = String.format(Locale.ROOT, "маршрут: %s | класс: %s | к оплате: %.2f руб.",
                ticket.getRouteName(), ticket.getTicketClass(), finalPrice);
        notificationService.sendNotification(receipt, contact);
    }

    public static void printGlobalStats() {
        System.out.println("   статистика   ");
        System.out.println("всего оформлено заказов: " + totalOrdersCount);
        System.out.printf(Locale.ROOT, "общая выручка: %.2f руб.%n", totalRevenue);
    }
}
