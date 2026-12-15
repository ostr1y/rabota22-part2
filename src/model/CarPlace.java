package model;

public class CarPlace {
    private final String vehicleType;
    private double baseCost;

    public CarPlace(String vehicleType, double baseCost) {
        this.vehicleType = vehicleType.toLowerCase();
        setBaseCost(baseCost);
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public void setBaseCost(double baseCost) {
        if (baseCost >= 0) {
            this.baseCost = baseCost;
        } else {
            this.baseCost = 0;
        }
    }
}
