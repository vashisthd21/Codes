import java.util.ArrayList;
import java.util.List;

class Vehicle {
    private String make;
    private String model;
    private int year;
    private double rentalPricePerDay;

    public Vehicle(String make, String model, int year, double rentalPricePerDay) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setRentalPricePerDay(double rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public void displayDetails() {
        System.out.println("Make: " + make + ", Model: " + model + ", Year: " + year + ", Price per day: $" + rentalPricePerDay);
    }
}

class Car extends Vehicle {
    private int numDoors;

    public Car(String make, String model, int year, double rentalPricePerDay, int numDoors) {
        super(make, model, year, rentalPricePerDay);
        this.numDoors = numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    public void setNumDoors(int numDoors) {
        this.numDoors = numDoors;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Doors: " + numDoors);
    }
}

class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String make, String model, int year, double rentalPricePerDay, boolean hasSidecar) {
        super(make, model, year, rentalPricePerDay);
        this.hasSidecar = hasSidecar;
    }

    public boolean isHasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Has Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }
}

class RentalService {
    private List<Vehicle> availableVehicles;

    public RentalService() {
        availableVehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        availableVehicles.add(vehicle);
    }

    public void removeVehicle(String model) {
        availableVehicles.removeIf(vehicle -> vehicle.getModel().equals(model));
    }

    public void displayAvailableVehicles() {
        if (availableVehicles.isEmpty()) {
            System.out.println("No vehicles available.");
        } else {
            for (Vehicle vehicle : availableVehicles) {
                vehicle.displayDetails();
                System.out.println();
            }
        }
    }
}

public class test2 {
    public static void main(String[] args) {
        RentalService rentalService = new RentalService();

        Car car1 = new Car("Toyota", "random1", 2020, 50.0, 4);
        Motorcycle motorcycle1 = new Motorcycle("Pulsor", "Random2", 2022, 75.0, true);

        rentalService.addVehicle(car1);
        rentalService.addVehicle(motorcycle1);

        rentalService.displayAvailableVehicles();

        rentalService.removeVehicle("Random2");

        System.out.println("After removing Camry:");
        rentalService.displayAvailableVehicles();
    }
}
