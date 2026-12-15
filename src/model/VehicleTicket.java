package model;

public class VehicleTicket extends FerryTicket {
    private CarPlace appliedCarPlace;
    private final int vehicleCount;

    public VehicleTicket(String routeName, double basePrice, String ticketClass,
                         CarPlace carPlace, int vehicleCount) {
        super(routeName, basePrice, ticketClass);
        this.appliedCarPlace = carPlace;
        if (vehicleCount < 1) {
            System.out.println("число машин должно быть не меньше 1, установлено 1.");
            this.vehicleCount = 1;
        } else {
            this.vehicleCount = vehicleCount;
        }
    }

    @Override
    public double calculateFinalPrice() {
        return addVehicle(appliedCarPlace);
    }

    // расчет цены с фиксированной стоимостью транспорта
    public double calculateFinalPrice(CarPlace carPlace) {
        appliedCarPlace = carPlace;
        double finalPrice = (calculateBaseFare() + carPlace.getBaseCost()) * vehicleCount;
        return Math.round(finalPrice * 100.0) / 100.0;
    }

    // расчет с процентной надбавкой за транспорт
    public double addVehicle(CarPlace carPlace) {
        return addVehicle(carPlace, 8.0);
    }

    // расчет с учетом длины (для длинных авто)
    public double addVehicle(CarPlace carPlace, double length) {
        appliedCarPlace = carPlace;
        double vehicleMultiplier = switch (carPlace.getVehicleType()) {
            case "nothing" -> 0.0;     // 0%
            case "motorcycle" -> 1.0;  // +100%
            case "car" -> length > 6.0 ? 2.5 * 1.5 : 2.5; // +250%, для длинных авто больше
            default -> {
                System.out.println("неизвестный тип транспорта: " + carPlace.getVehicleType()
                        + ". надбавка не применена.");
                yield 0.0;
            }
        };

        double baseTicketCost = calculateBaseFare();
        double finalPrice = (baseTicketCost + baseTicketCost * vehicleMultiplier) * vehicleCount;
        return Math.round(finalPrice * 100.0) / 100.0;
    }
}
