package edu.monmouth.problemset6;

import java.time.LocalDate;
import edu.monmouth.campusvehicle.*;

public class ProblemSet6 {

    public static void main(String[] args) {

        // Declare references to different types of CampusVehicles
        CampusVehicle golfCart1 = null,
                golfCart2 = null,
                golfCart3 = null,
                maintenanceTruck1 = null,
                maintenanceTruck2 = null,
                maintenanceTruck3 = null,
                bicycle = null;

        System.out.println("PROBLEM SET 6 - EXCEPTION HANDLING");
        System.out.println("Test date: " + LocalDate.now());

        System.out.println(
                "\nTEST 1: VALID CONSTRUCTORS AND FIRST CHECKOUT");

        // Check that the professor's dates are still valid
        LocalDate today = LocalDate.now();
        LocalDate recentCheckUp = LocalDate.of(2026, 12, 7);

        if (recentCheckUp.isAfter(today)
                || !recentCheckUp.isAfter(
                    today.minusDays(
                        CampusVehicleConstants.MAX_CHECKUP_DAYS))) {

            recentCheckUp = today.minusDays(6);
        }

        LocalDate futureCheckUp = LocalDate.of(2027, 1, 1);

        if (!futureCheckUp.isAfter(today)) {
            futureCheckUp = today.plusDays(1);
        }

        // CampusVehicles instantiated here should succeed
        try {

            golfCart1 = new ElectricGolfCart(
                    90, "muGolf Cart 1", "University Bluffs",
                    true, Color.BLACK);

            golfCart2 = new ElectricGolfCart(
                    80, "muGolf Cart 2", "Library",
                    true, Color.GREEN);

            golfCart3 = new ElectricGolfCart(
                    85, "muGolf Cart 3", "Library",
                    true, Color.GREEN);

            maintenanceTruck1 = new MaintenanceTruck(
                    LocalDate.now(), "muTruck 1",
                    "Laurel Hall", true, Color.WHITE);

            maintenanceTruck2 = new MaintenanceTruck(
                    recentCheckUp, "muTruck 2",
                    "Laurel Hall", true, Color.WHITE);

            maintenanceTruck3 = new MaintenanceTruck(
                    recentCheckUp, "muTruck 3",
                    "Laurel Hall", true, Color.WHITE);

            bicycle = new CampusVehicle(
                    "muVehicle 1", "University Bluffs",
                    true, Color.GREEN);

            CampusVehicle[] campusVehicles = {
                golfCart1,
                golfCart2,
                golfCart3,
                maintenanceTruck1,
                maintenanceTruck2,
                maintenanceTruck3,
                bicycle
            };

            // Print all CampusVehicles
            for (int i = 0; i < campusVehicles.length; i++) {

                System.out.println(campusVehicles[i]);
                System.out.println();
            }

            // Attempt to check out each CampusVehicle
            // All checkout attempts should succeed
            for (int i = 0; i < campusVehicles.length; i++) {

                campusVehicles[i].checkout();

                System.out.println(
                        campusVehicles[i].getId()
                        + ": Available after checkout: "
                        + campusVehicles[i].isAvailable());
            }

        } catch (CampusVehicleException e) {

            System.err.println(
                    "UNEXPECTED: Cannot create or check out "
                    + "a Campus Vehicle: " + e.getMessage());

            return;
        }

        // Attempt to check out each vehicle again
        // Each vehicle should generate an exception

        System.out.println("\nTEST 2: SECOND CHECKOUT ATTEMPTS");

        System.out.println("golfCart1");

        try {
            golfCart1.checkout();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("golfCart2");

        try {
            golfCart2.checkout();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("golfCart3");

        try {
            golfCart3.checkout();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("maintenanceTruck1");

        try {
            maintenanceTruck1.checkout();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("maintenanceTruck2");

        try {
            maintenanceTruck2.checkout();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("maintenanceTruck3");

        try {
            maintenanceTruck3.checkout();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("bicycle");

        try {
            bicycle.checkout();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        // Verify exceptions generated by invalid constructor arguments

        System.out.println("TEST 3: INVALID CONSTRUCTORS");

        CampusVehicle failureUseCase = null;

        System.out.println("Null ID");

        try {

            failureUseCase = new CampusVehicle(
                    null, "Campus Police", true, Color.GREEN);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Empty ID");

        try {

            failureUseCase = new CampusVehicle(
                    "", "Campus Police", true, Color.GREEN);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Invalid ID prefix and null location");

        try {

            failureUseCase = new CampusVehicle(
                    "vehicle", null, true, Color.WHITE);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Empty location");

        try {

            failureUseCase = new CampusVehicle(
                    "muVehicle", "", true, Color.WHITE);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Battery above 100");

        try {

            failureUseCase = new ElectricGolfCart(
                    101, "muGolf Cart 1", "University Bluffs",
                    true, Color.BLACK);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Negative battery");

        try {

            failureUseCase = new ElectricGolfCart(
                    -9, "muGolf Cart 1", "University Bluffs",
                    true, Color.BLACK);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Golf cart ID without MU prefix");

        try {

            failureUseCase = new ElectricGolfCart(
                    90, "Golf Cart 1", "University Bluffs",
                    true, Color.BLACK);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Golf cart with empty ID");

        try {

            failureUseCase = new ElectricGolfCart(
                    90, "", "University Bluffs",
                    true, Color.BLACK);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Null checkup date");

        try {

            failureUseCase = new MaintenanceTruck(
                    null, "muTruck", "Laurel Hall",
                    true, Color.WHITE);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println("Future checkup date");

        try {

            failureUseCase = new MaintenanceTruck(
                    futureCheckUp, "muTruck", "Laurel Hall",
                    true, Color.WHITE);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        // Verify the default constructor

        System.out.println("Default CampusVehicle constructor");

        try {

            failureUseCase = new CampusVehicle();

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        // Verify the three-parameter constructor

        System.out.println(
                "Three-parameter constructor with invalid location");

        try {

            failureUseCase = new CampusVehicle(
                    "muBike", "Campus Police", true);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        System.out.println(
                "Four-parameter constructor with valid ID and null location");

        try {

            failureUseCase = new CampusVehicle(
                    "muBike", null, true, Color.WHITE);

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Cannot instantiate: " + e.getMessage());
        }

        // Verify valid constructors and mutators

        System.out.println(
                "TEST 4: VALID MUTATORS AND CONSTRUCTORS");

        CampusVehicleException defaultException =
                new CampusVehicleException();

        CampusVehicleException messageException =
                new CampusVehicleException("Test message");

        System.out.println(
                "Default exception message: "
                + defaultException.getMessage());

        System.out.println(
                "Custom exception message: "
                + messageException.getMessage());

        ElectricGolfCart cart = (ElectricGolfCart) golfCart1;

        MaintenanceTruck truck =
                (MaintenanceTruck) maintenanceTruck1;

        try {

            CampusVehicle vehicle = new CampusVehicle(
                    "muBike", "Library", true);

            System.out.println(
                    "Three-parameter constructor color: "
                    + vehicle.getColor());

            bicycle.setId("MU1234");

            System.out.println(
                    "Minimum ID length: " + bicycle.getId());

            bicycle.setId("MU1234567890123456");

            System.out.println(
                    "Maximum ID length: " + bicycle.getId());

            bicycle.setLocation("pArKiNg LoT");

            System.out.println(
                    "Updated location: " + bicycle.getLocation());

            bicycle.setColor(Color.RED);

            System.out.println(
                    "Updated color: " + bicycle.getColor());

            bicycle.setColor(null);

            System.out.println(
                    "Default color after null: "
                    + bicycle.getColor());

            bicycle.setAvailable(false);

            System.out.println(
                    "Availability after setAvailable(false): "
                    + bicycle.isAvailable());

            bicycle.setAvailable(true);

            System.out.println(
                    "Availability after setAvailable(true): "
                    + bicycle.isAvailable());

            bicycle.checkout();
            bicycle.returnVehicle();

            System.out.println(
                    "Availability after returnVehicle(): "
                    + bicycle.isAvailable());

            cart.setBatteryLevel(0);

            System.out.println(
                    "Minimum battery level: "
                    + cart.getBatteryLevel());

            cart.setBatteryLevel(100);

            System.out.println(
                    "Maximum battery level: "
                    + cart.getBatteryLevel());

            truck.setLastCheckUp(
                    LocalDate.now().minusDays(1));

            System.out.println(
                    "Updated checkup: " + truck.getLastCheckUp());

        } catch (CampusVehicleException e) {

            System.err.println(
                    "UNEXPECTED: " + e.getMessage());
        }

        // Verify invalid mutator arguments

        System.out.println("\nTEST 5: INVALID MUTATORS");

        System.out.println("Null ID");

        try {
            bicycle.setId(null);
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Empty ID");

        try {
            bicycle.setId("");
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("ID below minimum length");

        try {
            bicycle.setId("MU123");
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("ID above maximum length");

        try {
            bicycle.setId("MU12345678901234567");
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Wrong ID prefix");

        try {
            bicycle.setId("XX1234");
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Null location");

        try {
            bicycle.setLocation(null);
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Empty location");

        try {
            bicycle.setLocation("");
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Unknown location");

        try {
            bicycle.setLocation("Campus Police");
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Negative battery");

        try {
            cart.setBatteryLevel(-1);
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Battery above 100");

        try {
            cart.setBatteryLevel(101);
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Null checkup");

        try {
            truck.setLastCheckUp(null);
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println("Future checkup");

        try {
            truck.setLastCheckUp(
                    LocalDate.now().plusDays(1));

            System.err.println(
                    "UNEXPECTED: No exception was thrown.");

        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        // Verify that invalid updates did not change valid values

        System.out.println(
                "ID after invalid updates: " + bicycle.getId());

        System.out.println(
                "Location after invalid updates: "
                + bicycle.getLocation());

        System.out.println(
                "Battery after invalid updates: "
                + cart.getBatteryLevel());

        System.out.println(
                "Checkup after invalid updates: "
                + truck.getLastCheckUp());

        // Verify checkout requirements

        System.out.println(
                "\nTEST 6: CHECKOUT WITH LOW BATTERY OR OLD CHECKUP");

        try {

            cart.returnVehicle();

            cart.setBatteryLevel(
                    CampusVehicleConstants.MIN_CHECKOUT_BATTERY);

            truck.returnVehicle();

            truck.setLastCheckUp(
                    LocalDate.now().minusDays(
                        CampusVehicleConstants.MAX_CHECKUP_DAYS));

        } catch (CampusVehicleException e) {

            System.err.println(
                    "UNEXPECTED: " + e.getMessage());

            return;
        }

        System.out.println("Golf cart with battery level 20");

        try {
            cart.checkout();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println(
                "Cart available after failed checkout: "
                + cart.isAvailable());

        System.out.println(
                "Truck with checkup exactly 10 days ago");

        try {
            truck.checkOut();
            System.err.println(
                    "UNEXPECTED: No exception was thrown.");
        } catch (CampusVehicleException e) {
            System.err.println(
                    "Expected exception: " + e.getMessage());
        }

        System.out.println(
                "Truck available after failed checkout: "
                + truck.isAvailable());

        // Verify successful checkout after correcting the problems

        try {

            cart.setBatteryLevel(
                    CampusVehicleConstants.MIN_CHECKOUT_BATTERY + 1);

            cart.checkOut();

            System.out.println(
                    "Cart available after charging to 21: "
                    + cart.isAvailable());

            truck.setLastCheckUp(
                    LocalDate.now().minusDays(
                        CampusVehicleConstants.MAX_CHECKUP_DAYS - 1));

            truck.checkout();

            System.out.println(
                    "Truck available after checkup 9 days ago: "
                    + truck.isAvailable());

        } catch (CampusVehicleException e) {

            System.err.println(
                    "UNEXPECTED: " + e.getMessage());
        }
    }
}
