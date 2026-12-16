public class FerryTicket {
    private final String routeName;
    private final double basePrice;
    private final String ticketClass; // класс билета: эконом, обычный, комфорт

    // добавленный транспорт (по умолчанию отсутствует)
    private CarPlace appliedCarPlace = null;

    // конструктор по умолчанию (класс "обычный")
    public FerryTicket(String routeName, double basePrice) {
        this(routeName, basePrice, "обычный");
    }

    // основной конструктор
    public FerryTicket(String routeName, double basePrice, String ticketClass) {
        this.routeName = routeName;
        this.basePrice = basePrice;
        this.ticketClass = ticketClass.toLowerCase();
    }

    // расчет чистой стоимости билета (без транспорта)
    public double calculateFinalPrice() {
        final double classModifier = switch (ticketClass) {
            case "эконом" -> 1.0;
            case "обычный" -> 1.2;
            case "комфорт" -> 1.5;
            default -> {
                System.out.println("применен базовый коэффициент.");
                yield 1.0;
            }
        };

        double finalPrice = basePrice * classModifier;
        return Math.round(finalPrice * 100.0) / 100.0;
    }

    // расчет цены с фиксированной стоимостью транспорта
    public double calculateFinalPrice(CarPlace carPlace) {
        this.appliedCarPlace = carPlace;
        double priceBeforeAddition = calculateFinalPrice();
        double finalPrice = priceBeforeAddition + carPlace.getBaseCost();
        return Math.round(finalPrice * 100.0) / 100.0;
    }

    // расчет с процентной надбавкой за транспорт
    public double addVehicle(CarPlace c) {
        this.appliedCarPlace = c;
        double baseTicketCost = calculateFinalPrice();

        // множитель в зависимости от типа транспорта
        final double vehicleMultiplier = switch (c.getVehicleType()) {
            case "nothing" -> 0.0;     // 0%
            case "motorcycle" -> 1.0;  // +100%
            case "car" -> 2.5;         // +250%
            default -> 0.0;
        };

        double finalPrice = baseTicketCost + (baseTicketCost * vehicleMultiplier);
        return Math.round(finalPrice * 100.0) / 100.0;
    }

    // расчет с учетом длины (для длинных авто)
    public double addVehicle(CarPlace c, double length) {
        this.appliedCarPlace = c;
        double baseTicketCost = calculateFinalPrice();

        // базовый множитель для авто (+250%)
        double vehicleMultiplier = 2.5;

        // если длина > 6, умножаем на 1.5
        if (length > 6.0) {
            vehicleMultiplier *= 1.5;
        }

        double finalPrice = baseTicketCost + (baseTicketCost * vehicleMultiplier);
        return Math.round(finalPrice * 100.0) / 100.0;
    }

    // геттеры
    public String getRouteName() { return routeName; }
    public double getBasePrice() { return basePrice; }
    public String getTicketClass() { return ticketClass; }
    public CarPlace getAppliedCarPlace() { return appliedCarPlace; }
}
