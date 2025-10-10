import java.util.ArrayList;
import java.util.Scanner;

// Car class using OOP concepts
class Car {
    private String model;
    private int seats;
    private String fuelType;
    private double price;
    private int quantity;

    public Car(String model, int seats, String fuelType, double price, int quantity) {
        this.model = model;
        this.seats = seats;
        this.fuelType = fuelType;
        this.price = price;
        this.quantity = quantity;
    }

    public String getModel() { return model; }
    public int getSeats() { return seats; }
    public String getFuelType() { return fuelType; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setSeats(int seats) { this.seats = seats; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }
    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void displayCar() {
        System.out.println("----------------------------------------------------");
        System.out.printf("| Model: %-10s | Seats: %-2d | Fuel: %-6s | Price: $%-6.2f | Available: %-2d |\n",
                          model, seats, fuelType, price, quantity);
        System.out.println("----------------------------------------------------");
    }

    public boolean purchaseCar() {
        if(quantity > 0) {
            quantity--;
            return true;
        } else {
            return false;
        }
    }
}

// Car Management class
class CarManager {
    private ArrayList<Car> carList = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Preload some cars
    public void preloadCars() {
        carList.add(new Car("Swift", 5, "Petrol", 700000, 5));
        carList.add(new Car("Alto", 4, "Petrol", 600000, 8));
        carList.add(new Car("Omni", 7, "Diesel", 900000, 3));
        carList.add(new Car("Baleno", 5, "Petrol", 1000000, 4));
        carList.add(new Car("Ertiga", 7, "Diesel", 1200000, 2));
    }

    // View all cars and count available models
    public void viewCars() {
        if(carList.isEmpty()) {
            System.out.println("No cars available.");
            return;
        }
        System.out.println("\n**** Available Cars ****");
        int availableModels = 0;
        for(Car car : carList) {
            car.displayCar();
            if(car.getQuantity() > 0) {
                availableModels++;
            }
        }
        System.out.println("Total car models available in showroom: " + availableModels);
    }

    // Add a new car
    public void addCar() {
        System.out.print("Enter Model: ");
        String model = sc.nextLine();
        System.out.print("Enter Seats: ");
        int seats = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Fuel Type: ");
        String fuelType = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        carList.add(new Car(model, seats, fuelType, price, quantity));
        System.out.println("Car added successfully!");
    }

    // Purchase a car
    public void purchaseCar() {
        System.out.print("Enter the Model to Purchase: ");
        String model = sc.nextLine();
        for(Car car : carList) {
            if(car.getModel().equalsIgnoreCase(model)) {
                if(car.purchaseCar()) {
                    System.out.println("Car purchased successfully for $" + car.getPrice());
                } else {
                    System.out.println("Sorry! This car is out of stock.");
                }
                return;
            }
        }
        System.out.println("Car model not found.");
    }

    // Search cars
    public void searchCar() {
        System.out.println("Search by: 1. Model 2. Fuel Type 3. Price Range");
        int option = sc.nextInt();
        sc.nextLine();
        switch(option) {
            case 1:
                System.out.print("Enter Model Name: ");
                String model = sc.nextLine();
                for(Car car : carList) {
                    if(car.getModel().equalsIgnoreCase(model)) car.displayCar();
                }
                break;
            case 2:
                System.out.print("Enter Fuel Type: ");
                String fuel = sc.nextLine();
                for(Car car : carList) {
                    if(car.getFuelType().equalsIgnoreCase(fuel)) car.displayCar();
                }
                break;
            case 3:
                System.out.print("Enter Min Price: ");
                double min = sc.nextDouble();
                System.out.print("Enter Max Price: ");
                double max = sc.nextDouble();
                for(Car car : carList) {
                    if(car.getPrice() >= min && car.getPrice() <= max) car.displayCar();
                }
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    // Update car details
    public void updateCar() {
        System.out.print("Enter the Model to Update: ");
        String model = sc.nextLine();
        for(Car car : carList) {
            if(car.getModel().equalsIgnoreCase(model)) {
                System.out.print("Enter new Seats: ");
                car.setSeats(sc.nextInt());
                sc.nextLine();
                System.out.print("Enter new Fuel Type: ");
                car.setFuelType(sc.nextLine());
                System.out.print("Enter new Price: ");
                car.setPrice(sc.nextDouble());
                System.out.print("Enter new Quantity: ");
                car.setQuantity(sc.nextInt());
                sc.nextLine();
                System.out.println("Car details updated successfully!");
                return;
            }
        }
        System.out.println("Car model not found.");
    }

    // Delete car
    public void deleteCar() {
        System.out.print("Enter the Model to Delete: ");
        String model = sc.nextLine();
        for(int i = 0; i < carList.size(); i++) {
            if(carList.get(i).getModel().equalsIgnoreCase(model)) {
                carList.remove(i);
                System.out.println("Car deleted successfully!");
                return;
            }
        }
        System.out.println("Car model not found.");
    }
}

// Main Class
public class CarPurchaseSystem {
    public static void main(String[] args) {
        CarManager manager = new CarManager();
        manager.preloadCars();

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n**** Car Purchase System ****");
            System.out.println("1. View Cars");
            System.out.println("2. Add Car");
            System.out.println("3. Purchase Car");
            System.out.println("4. Search Car");
            System.out.println("5. Update Car Details");
            System.out.println("6. Delete Car");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1: manager.viewCars(); break;
                case 2: manager.addCar(); break;
                case 3: manager.purchaseCar(); break;
                case 4: manager.searchCar(); break;
                case 5: manager.updateCar(); break;
                case 6: manager.deleteCar(); break;
                case 7: System.out.println("Exiting system. Thank you!"); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while(choice != 7);
    }
}
