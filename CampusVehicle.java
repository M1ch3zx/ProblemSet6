package edu.monmouth.campusvehicle;

public class CampusVehicle {

    // Attributes
    private String id;
    private String location;
    private Color color;
    private boolean available;

    // Default constructor
    public CampusVehicle() throws CampusVehicleException {
        this(null, null, CampusVehicleConstants.DEFAULT_AVAILABLE);
    }

    // Three-parameter constructor
    public CampusVehicle(String id, String location, boolean available)
            throws CampusVehicleException {

        this(id, location, available,
                CampusVehicleConstants.DEFAULT_COLOR);
    }

    // Four-parameter constructor
    public CampusVehicle(String id, String location,
            boolean available, Color color)
            throws CampusVehicleException {

        setId(id);
        setLocation(location);
        setAvailable(available);
        setColor(color);
    }

    // ID accessor
    public String getId() {
        return id;
    }

    // ID mutator
    public void setId(String id) throws CampusVehicleException {

        if (id == null) {
            throw new CampusVehicleException("ID cannot be null.");
        }

        if (id.length() < CampusVehicleConstants.MIN_ID_LENGTH
                || id.length() > CampusVehicleConstants.MAX_ID_LENGTH) {

            throw new CampusVehicleException(
                    "ID must contain between "
                    + CampusVehicleConstants.MIN_ID_LENGTH
                    + " and "
                    + CampusVehicleConstants.MAX_ID_LENGTH
                    + " characters.");
        }

        if (!id.substring(0,
                CampusVehicleConstants.ID_PREFIX.length())
                .equalsIgnoreCase(CampusVehicleConstants.ID_PREFIX)) {

            throw new CampusVehicleException(
                    "ID must begin with "
                    + CampusVehicleConstants.ID_PREFIX
                    + ": " + id);
        }

        this.id = id.toLowerCase();
    }

    // Location accessor
    public String getLocation() {
        return location;
    }

    // Location mutator
    public void setLocation(String location)
            throws CampusVehicleException {

        if (location == null) {
            throw new CampusVehicleException(
                    "Location cannot be null.");
        }

        for (int i = 0;
                i < CampusVehicleConstants.VALID_LOCATIONS.length;
                i++) {

            if (location.equalsIgnoreCase(
                    CampusVehicleConstants.VALID_LOCATIONS[i])) {

                this.location = location.toLowerCase();
                return;
            }
        }

        throw new CampusVehicleException(
                "Invalid campus location: '" + location + "'.");
    }

    // Availability accessor
    public boolean isAvailable() {
        return available;
    }

    // Availability mutator
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Color accessor
    public Color getColor() {
        return color;
    }

    // Color mutator
    public void setColor(Color color) {

        if (color == null) {
            this.color = CampusVehicleConstants.DEFAULT_COLOR;
        } else {
            this.color = color;
        }
    }

    // Check out only if available
    public void checkOut() throws CampusVehicleException {

        if (!isAvailable()) {
            throw new CampusVehicleException(
                    "Vehicle " + id + " is not available.");
        }

        setAvailable(false);
    }

    // Keep the old method name from Problem Set 2
    public void checkout() throws CampusVehicleException {
        checkOut();
    }

    // Return a vehicle
    public void returnVehicle() {
        setAvailable(true);
    }

    // Return all vehicle attributes
    @Override
    public String toString() {

        return "ID: " + id
                + "\nLocation: " + location
                + "\nAvailable: " + available
                + "\nColor: " + color;
    }
}
