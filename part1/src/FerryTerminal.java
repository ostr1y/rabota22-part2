// система учета и точка входа

public class FerryTerminal {
    // статистика
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0;

    // оплата билета + обновление статистики
    public static void processPayment(FerryTicket ticket, double finalPrice) {
        totalRevenue += finalPrice;
        totalOrdersCount++;

        System.out.printf("Маршрут: %s | Класс: %s | К оплате: %.2f руб.%n",
                ticket.getRouteName(), ticket.getTicketClass(), finalPrice);

        if (ticket.getAppliedCarPlace() != null) {
            System.out.printf("(+)Добавлен транспорт: %s (Стоимость места: %.2f руб.)%n",
                    ticket.getAppliedCarPlace().getVehicleType(),
                    ticket.getAppliedCarPlace().getBaseCost());
        }
    }

    public static void printGlobalStats() {
        System.out.println("   СТАТИСТИКА   ");
        System.out.println("Всего оформлено билетов: " + totalOrdersCount);
        System.out.println("Общая выручка: " + Math.round(totalRevenue * 100.0) / 100.0 + " руб.");
        System.out.println("==================================================");
    }

    public static void main(String[] args) {
        System.out.println("старт\n");

        // создаем транспорт
        CarPlace standardCar = new CarPlace("car", -50.0);
        CarPlace motorcycle = new CarPlace("motorcycle", 20.0);
        CarPlace nothing = new CarPlace("nothing", 0.0);

        // билет 1: обычный, чистая цена
        FerryTicket ticket1 = new FerryTicket("Маршрут 1", 100.0);
        double price1 = ticket1.calculateFinalPrice();
        processPayment(ticket1, price1);

        System.out.println();

        // билет 2: комфорт, + стоимость машины
        FerryTicket ticket2 = new FerryTicket("Маршрут 2", 150.0, "комфорт");
        double price2 = ticket2.calculateFinalPrice(standardCar);
        processPayment(ticket2, price2);

        System.out.println();

        // билет 3: эконом, пешеход (0%)
        FerryTicket ticket3 = new FerryTicket("Маршрут 3", 200.0, "эконом");
        double price3 = ticket3.addVehicle(nothing);
        processPayment(ticket3, price3);

        System.out.println();

        // билет 4: обычный, мотоцикл (+100%)
        FerryTicket ticket4 = new FerryTicket("Маршрут 4", 120.0);
        double price4 = ticket4.addVehicle(motorcycle);
        processPayment(ticket4, price4);

        System.out.println();

        // билет 5: обычный, длинная машина (x1.5)
        FerryTicket ticket5 = new FerryTicket("Маршрут 5", 180.0);
        double price5 = ticket5.addVehicle(standardCar, 8.0);
        processPayment(ticket5, price5);

        // вывод итогов
        printGlobalStats();
    }
}
