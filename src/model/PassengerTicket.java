package model;

public class PassengerTicket extends FerryTicket {
    public PassengerTicket(String routeName, double basePrice) {
        super(routeName, basePrice);
    }

    public PassengerTicket(String routeName, double basePrice, String ticketClass) {
        super(routeName, basePrice, ticketClass);
    }

    @Override
    public double calculateFinalPrice() {
        return calculateBaseFare();
    }
}
