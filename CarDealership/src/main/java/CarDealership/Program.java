package CarDealership;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Program {

    private Dealership dealership;
    private Scanner scanner;

    public Program() {
        this.dealership = new Dealership(
                "Akatsuki Luxury Autos",
                "2314 Konoha Blvd",
                "888-515-4545"
        );
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Program app = new Program();
        app.display();
    }

    public void display() {

        while (true) {
            System.out.println("==========================================");
            System.out.println("     Welcome To " + dealership.getName());
            System.out.println("==========================================");
            System.out.println("Please choose an option below:");
            System.out.println("1. View Our Available Vehicles");
            System.out.println("2. View Vehicles Based On Price");
            System.out.println("3. View Vehicles Based On Make & Model");
            System.out.println("4. View Vehicles Based On Year");
            System.out.println("5. View Vehicles By Color");
            System.out.println("6. View Vehicles Based On Mileage");
            System.out.println("7. View Vehicles By Type");
            System.out.println("8. Add A Vehicle");
            System.out.println("9. Remove A Vehicle");
            System.out.println("10. Sell / Lease A Vehicle");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    processGetAvailableVehicles();
                    break;
                case 2:
                    processGetVehiclesByPrice();
                    break;
                case 3:
                    processGetVehiclesByMakeModel();
                    break;
                case 4:
                    processGetVehiclesByYear();
                    break;
                case 5:
                    processGetVehiclesByColor();
                    break;
                case 6:
                    processGetVehiclesByMileage();
                    break;
                case 7:
                    processGetVehiclesByType();
                    break;
                case 8:
                    dealership.addVehicle();
                    break;
                case 9:
                    processRemoveVehicle();
                    break;
                case 10:
                    processSellOrLeaseVehicle();
                    break;
                case 0:
                    System.out.println("Thank you for visiting " + dealership.getName() + ". Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void processGetAvailableVehicles() {
        List<Vehicle> availableVehicles = dealership.getAvailableVehicles();
        displayVehicles(availableVehicles);
    }

    private void processGetVehiclesByPrice() {
        System.out.print("Please enter the lowest price you'd like to search for: ");
        BigDecimal minPrice = scanner.nextBigDecimal();
        System.out.print("Please enter the highest price you'd like to search for: ");
        BigDecimal maxPrice = scanner.nextBigDecimal();
        scanner.nextLine(); // Clear newline buffer

        List<Vehicle> matchingVehicles = dealership.getVehiclesByPrice(minPrice, maxPrice);
        displayVehicles(matchingVehicles);
    }

    private void processGetVehiclesByMakeModel() {
        System.out.print("Please enter the make you'd like to search for: ");
        String make = scanner.nextLine();
        System.out.print("Please enter the model you'd like to search for: ");
        String model = scanner.nextLine();

        List<Vehicle> matchingVehicles = dealership.getVehiclesByMakeModel(make, model);
        displayVehicles(matchingVehicles);
    }

    private void processGetVehiclesByYear() {
        System.out.print("Please enter the minimum year: ");
        int minYear = scanner.nextInt();
        System.out.print("Please enter the maximum year: ");
        int maxYear = scanner.nextInt();
        scanner.nextLine(); // Clear newline buffer

        List<Vehicle> matchingVehicles = dealership.getVehiclesByYear(minYear, maxYear);
        displayVehicles(matchingVehicles);
    }

    private void processGetVehiclesByColor() {
        System.out.print("Please enter the color you'd like to search for: ");
        String color = scanner.nextLine();

        List<Vehicle> matchingVehicles = dealership.getVehiclesByColor(color);
        displayVehicles(matchingVehicles);
    }

    private void processGetVehiclesByMileage() {
        System.out.print("Please enter the minimum mileage: ");
        int minMileage = scanner.nextInt();
        System.out.print("Please enter the maximum mileage: ");
        int maxMileage = scanner.nextInt();
        scanner.nextLine(); // Clear newline buffer

        List<Vehicle> matchingVehicles = dealership.getVehiclesByMileage(minMileage, maxMileage);
        displayVehicles(matchingVehicles);
    }

    private void processGetVehiclesByType() {
        System.out.print("Please enter the vehicle type (e.g., Sedan, SUV, Truck): ");
        String vehicleType = scanner.nextLine();

        List<Vehicle> matchingVehicles = dealership.getVehiclesByType(vehicleType);
        displayVehicles(matchingVehicles);
    }

    private void processRemoveVehicle() {
        List<Vehicle> availableVehicles = dealership.getAvailableVehicles();
        displayVehicles(availableVehicles);
        System.out.print("Please enter the VIN of the vehicle to remove: ");
        int vin = scanner.nextInt();
        scanner.nextLine(); // Clear newline buffer

        dealership.removeVehicle(vin);
    }

    private void displayVehicles(List<Vehicle> vehicles) {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }
        System.out.println("--- Matching Vehicles ---");
        for (Vehicle v : vehicles) {
            System.out.println("VIN: " + v.getVin() + ", Make & Model: " + v.getMake() + " " + v.getModel() + ", Price: $" + v.getPrice());
        }
    }

    private void processSellOrLeaseVehicle() {
        System.out.print("Please enter the VIN of the vehicle: ");
        int vin = scanner.nextInt();
        scanner.nextLine(); // Clear newline buffer

        Vehicle vehicle = dealership.getVehicleByVin(vin);
        if (vehicle == null) {
            System.out.println("Vehicle not found or is no longer available.");
            return;
        }

        System.out.print("Enter contract date (YYYYMMDD): ");
        String date = scanner.nextLine();

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter customer email: ");
        String customerEmail = scanner.nextLine();

        System.out.print("Is this a (1) Sale or (2) Lease? ");
        int contractType = scanner.nextInt();
        scanner.nextLine(); // Clear newline buffer

        Contract contract = null;

        if (contractType == 1) {
            System.out.print("Would the customer like to finance? (yes/no): ");
            String financeInput = scanner.nextLine();
            boolean finance = financeInput.equalsIgnoreCase("yes");

            contract = new SalesContract(date, customerName, customerEmail, vehicle, finance);
        } else if (contractType == 2) {
            int currentYear = java.time.Year.now().getValue();
            if (currentYear - vehicle.getYear() > 3) {
                System.out.println("Sorry, vehicles over 3 years old cannot be leased.");
                return;
            }
            contract = new LeaseContract(date, customerName, customerEmail, vehicle);
        } else {
            System.out.println("Invalid contract type selected.");
            return;
        }

        // 1. Append the contract to contracts.csv
        ContractDataManager.saveContract(contract);

        // 2. Mark the vehicle as Sold and update the inventory CSV
        dealership.markVehicleSold(vehicle);

        // 3. Print confirmation summary
        System.out.println("\n--- Contract Completed ---");
        System.out.printf("Vehicle: %d %s %s (VIN: %d)%n",
                vehicle.getYear(), vehicle.getMake(), vehicle.getModel(), vehicle.getVin());
        System.out.printf("Total Price: $%,.2f%n", contract.getTotalPrice());
        System.out.printf("Monthly Payment: $%,.2f%n", contract.getMonthlyPayment());
    }
}