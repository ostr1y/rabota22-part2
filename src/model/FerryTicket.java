package model;

import java.util.Locale;

public abstract class FerryTicket {
    private final String routeName;
    private final double basePrice;
    private final String ticketClass; // класс билета: эконом, обычный, комфорт

    // конструктор по умолчанию (класс "обычный")
    protected FerryTicket(String routeName, double basePrice) {
        this(routeName, basePrice, "обычный");
    }

    protected FerryTicket(String routeName, double basePrice, String ticketClass) {
        this.routeName = routeName;
        if (!Double.isFinite(basePrice) || basePrice <= 0) {
            System.out.println("некорректная базовая цена, установлено 100 руб.");
            this.basePrice = 100.0;
        } else {
            this.basePrice = basePrice;
        }
        this.ticketClass = ticketClass.toLowerCase(Locale.ROOT);
    }

    public abstract double calculateFinalPrice();

    // расчет чистой стоимости билета (без транспорта)
    protected double calculateBaseFare() {
        double classModifier = switch (ticketClass) {
            case "эконом" -> 1.0;
            case "обычный" -> 1.2;
            case "комфорт" -> 1.5;
            default -> {
                System.out.println("неизвестный класс билета: " + ticketClass
                        + ". применен базовый коэффициент.");
                yield 1.0;
            }
        };
        return Math.round(basePrice * classModifier * 100.0) / 100.0;
    }

    public String getRouteName() {
        return routeName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTicketClass() {
        return ticketClass;
    }
}
