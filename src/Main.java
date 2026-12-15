import billing.FerryTerminal;
import model.CarPlace;
import model.FerryTicket;
import model.PassengerTicket;
import model.VehicleTicket;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class Main {
    public static void main(String[] args) {
        FerryTerminal smsTerminal = new FerryTerminal(new SmsNotification());
        FerryTerminal emailTerminal = new FerryTerminal(new EmailNotification());

        // билет 1: пешеход
        FerryTicket passenger = new PassengerTicket("маршрут 1", 100.0);
        smsTerminal.processPayment(passenger, "+7000000", passenger.calculateFinalPrice());

        // билет 2: перевозка пяти автомобилей
        CarPlace standardCar = new CarPlace("car", 50.0);
        FerryTicket vehicle = new VehicleTicket("маршрут 2", 180.0, "обычный", standardCar, 5);
        emailTerminal.processPayment(vehicle, "zzzzzzzpleom", vehicle.calculateFinalPrice());

        // вывод итогов
        FerryTerminal.printGlobalStats();
    }
}
