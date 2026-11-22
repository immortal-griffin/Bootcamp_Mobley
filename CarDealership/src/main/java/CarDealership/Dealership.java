package CarDealership;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Dealership {

    private String name;
    private String address;
    private String phone;
    private List<Vehicle> inventory;

    public Dealership(String name, String address, String phone) {

        this.name = name;
        this.address = address;
        this.phone = phone;
        this.inventory = DealershipFileManager.readVehicles();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> availableVehicles = new ArrayList<>();
        for (Vehicle vehicle : inventory) {
            if ("Available".equalsIgnoreCase(vehicle.getStatus())) {
                availableVehicles.add(vehicle);
            }
        }
        return availableVehicles;
    }

    public List<Vehicle> getVehiclesByPrice(BigDecimal min, BigDecimal max) {
        List<Vehicle> matchingVehicles = new ArrayList<>();
        for (Vehicle vehicle : getAvailableVehicles()) {
            if (vehicle.getPrice().compareTo(min) >= 0 && vehicle.getPrice().compareTo(max) <= 0) {
                matchingVehicles.add(vehicle);
            }
        }
        return matchingVehicles;
    }

    public List<Vehicle> getVehiclesByMakeModel(String make, String model) {
        List<Vehicle> matchingVehicles = new ArrayList<>();
        for (Vehicle vehicle : getAvailableVehicles()) {
            if (vehicle.getMake().equalsIgnoreCase(make) && vehicle.getModel().equalsIgnoreCase(model)) {
                matchingVehicles.add(vehicle);
            }
        }
        return matchingVehicles;
    }

    public List<Vehicle> getVehiclesByYear(int min, int max) {
        List<Vehicle> matchingVehicles = new ArrayList<>();
        for (Vehicle vehicle : getAvailableVehicles()) {
            if (vehicle.getYear() >= min && vehicle.getYear() <= max) {
                matchingVehicles.add(vehicle);
            }
        }
        return matchingVehicles;
    }

    public List<Vehicle> getVehiclesByColor(String color) {
        List<Vehicle> matchingVehicles = new ArrayList<>();
        for (Vehicle vehicle : getAvailableVehicles()) {
            if (vehicle.getColor().equalsIgnoreCase(color)) {
                matchingVehicles.add(vehicle);
            }
        }
        return matchingVehicles;
    }

    public List<Vehicle> getVehiclesByMileage(int min, int max) {
        List<Vehicle> matchingVehicles = new ArrayList<>();
        for (Vehicle vehicle : getAvailableVehicles()) {
            if (vehicle.getOdometer() >= min && vehicle.getOdometer() <= max) {
                matchingVehicles.add(vehicle);
            }
        }
        return matchingVehicles;
    }

    public List<Vehicle> getVehiclesByType(String vehicleType) {
        List<Vehicle> matchingVehicles = new ArrayList<>();
        for (Vehicle vehicle : getAvailableVehicles()) {
            if (vehicle.getVehicleType().equalsIgnoreCase(vehicleType)) {
                matchingVehicles.add(vehicle);
            }
        }
        return matchingVehicles;
    }

    public void addVehicle() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("VIN?");
        int vin = scanner.nextInt();
        System.out.println("Year?");
        int year = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Make?");
        String make = scanner.nextLine();
        System.out.println("Model?");
        String model = scanner.nextLine();
        System.out.println("Vehicle Type?");
        String vehicleType = scanner.nextLine();
        System.out.println("Color?");
        String color = scanner.nextLine();
        System.out.println("Odometer?");
        int odometer = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Price?");
        BigDecimal price = scanner.nextBigDecimal();
        String status = "Available";

        Vehicle vehicle = new Vehicle(vin, year, make, model, vehicleType, color, odometer, price, status);

        inventory.add(vehicle);
        DealershipFileManager.writeVehicle(vehicle);
    }

    public void removeVehicle(int vin) {
        for (int i = 0; i < inventory.size(); i++) {
            Vehicle v = inventory.get(i);
            if (v.getVin() == vin) {
                inventory.remove(i);
                DealershipFileManager.saveVehicles(inventory);

                System.out.println("Vehicle successfully removed.");
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }

    public List<Vehicle> getAllVehicles() {
        return inventory;
    }


    public void printInventory() {
        for (Vehicle vehicle: inventory) {
            System.out.println(
                    vehicle.getVin() + "|" +
                    vehicle.getYear() + "|" +
                    vehicle.getMake() + "|" +
                    vehicle.getModel() + "|" +
                    vehicle.getVehicleType() + "|" +
                    vehicle.getColor() + "|" +
                    vehicle.getOdometer() + "|" +
                    vehicle.getPrice()
            );
        }
    }

    public Vehicle getVehicleByVin(int vin) {
        for (Vehicle vehicle : getAvailableVehicles()) {
            if (vehicle.getVin() == vin) {
                return vehicle;
            }
        }
        return null;
    }

    public void markVehicleSold(Vehicle vehicle) {
        vehicle.setStatus("Sold");
        DealershipFileManager.saveVehicles(inventory);
    }
}
