package fleet;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FleetApp {

    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner ( System.in) ;

    public void run() {
        int choice;

        do {
            System.out.println("\nFleet Management System");
            System.out.println("1. Print all vehicles");
            System.out.println("2. Add new car");
            System.out.println("3. Add new bus");
            System.out.println("4. Show total yearly insurance fee ");
            System.out.println("5. Show vehicles older than N years");
            System.out.println("6. Perform service for all vehicles");
            System.out.println("7. Quit");

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> printVehicle();
                case 2 -> addCar();
                case 3 -> addBus();
                case 4 -> showTotalInsurance();
                case 5 -> showOrderVehicles();
                case 6 -> serviceALL();
                case 7 ->  System.out.println("Existing ..");
                default -> System.out.println("Invalid choice");
            }
        }while (choice != 7);
    }

    public void printVehicle() {
        if(vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");
            return;
        }
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    private void addCar() {
        System.out.println("Model: ");
        String model = scanner.next();
        System.out.println("Year: ");
        int year = scanner.nextInt();
        System.out.println("Base Price: ");
        double price = scanner.nextDouble();
        System.out.println("Number of doors: ");
        int doors = scanner.nextInt();

        vehicles.add(new Car(model ,year, price, doors));
    }

    private void addBus() {
        System.out.println("Model: ");
        String model = scanner.next();
        System.out.println("Year: ");
        int year = scanner.nextInt();
        System.out.println("Base Price: ");
        double price = scanner.nextDouble();
        System.out.println("Passenger capacity: ");
        int cap = scanner.nextInt();

        vehicles.add(new Bus(model, year, price, cap));
    }

    private void showTotalInsurance() {
        double total = 0;
        for(Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.println("Total insurance fee: " + total);
    }

    private void showOrderVehicles() {
        System.out.println("Current year: ");
        int currentYear = scanner.nextInt();
        System.out.println("Older than N years: ");
        int n = scanner.nextInt();

        for (Vehicle v : vehicles) {
            if (v.getAge(currentYear) > n ){
                System.out.println(v);
            }
        }
    }

    private void serviceALL() {
        for (Vehicle v : vehicles) {
            v.performService();
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}
