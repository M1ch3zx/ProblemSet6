package edu.monmouth.campusvehicle;

import java.time.LocalDate;

public class MaintenanceTruck extends CampusVehicle {

    // Attribute
    private LocalDate lastCheckUp;

    // Constructor
    public MaintenanceTruck(LocalDate lastCheckUp, String id,
            String location, boolean available, Color color)
            throws CampusVehicleException {

        super(id, location, available, color);
        setLastCheckUp(lastCheckUp);
    }

    // Last checkup accessor
    public LocalDate getLastCheckUp() {
        return lastCheckUp;
    }

    // Last checkup mutator
    public void setLastCheckUp(LocalDate lastCheckUp)
            throws CampusVehicleException {

        if (lastCheckUp == null) {

            throw new CampusVehicleException(
                    "Last checkup cannot be null.");
        }

        if (lastCheckUp.isAfter(LocalDate.now())) {

            throw new CampusVehicleException(
                    "Last checkup cannot be in the future: "
                    + lastCheckUp);
        }

        this.lastCheckUp = lastCheckUp;
    }

    // Check out only if available and inspected less than 10 days ago
    @Override
    public void checkOut() throws CampusVehicleException {

        LocalDate today = LocalDate.now();

        if (!isAvailable()) {

            throw new CampusVehicleException(
                    "Vehicle " + getId() + " is not available.");
        }

        if (lastCheckUp == null
                || lastCheckUp.isAfter(today)
                || !lastCheckUp.isAfter(
                    today.minusDays(
                        CampusVehicleConstants.MAX_CHECKUP_DAYS))) {

            throw new CampusVehicleException(
                    "Checkup required for " + getId()
                    + ": last checkup must be less than "
                    + CampusVehicleConstants.MAX_CHECKUP_DAYS
                    + " days ago.");
        }

        super.checkOut();
    }

    // Return all attributes
    @Override
    public String toString() {

        return "MaintenanceTruck\n" + super.toString()
                + "\nLast Check Up: " + lastCheckUp;
    }
}
