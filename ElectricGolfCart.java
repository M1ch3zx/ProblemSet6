package edu.monmouth.campusvehicle;

public class ElectricGolfCart extends CampusVehicle {

    // Attribute
    private int batteryLevel;

    // Constructor
    public ElectricGolfCart(int batteryLevel, String id,
            String location, boolean available, Color color)
            throws CampusVehicleException {

        super(id, location, available, color);
        setBatteryLevel(batteryLevel);
    }

    // Battery level accessor
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // Battery level mutator
    public void setBatteryLevel(int batteryLevel)
            throws CampusVehicleException {

        if (batteryLevel < 0 || batteryLevel > 100) {

            throw new CampusVehicleException(
                    "Battery level must be between 0 and 100: "
                    + batteryLevel);
        }

        this.batteryLevel = batteryLevel;
    }

    // Check out only if available and battery level is greater than 20
    @Override
    public void checkOut() throws CampusVehicleException {

        if (!isAvailable()) {

            throw new CampusVehicleException(
                    "Vehicle " + getId() + " is not available.");
        }

        if (batteryLevel <=
                CampusVehicleConstants.MIN_CHECKOUT_BATTERY) {

            throw new CampusVehicleException(
                    "Insufficient battery for " + getId()
                    + ": battery level must be greater than "
                    + CampusVehicleConstants.MIN_CHECKOUT_BATTERY
                    + ".");
        }

        super.checkOut();
    }

    // Return all attributes
    @Override
    public String toString() {

        return "ElectricGolfCart\n" + super.toString()
                + "\nBattery Level: " + batteryLevel;
    }
}
