
abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRental(int days);

    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}

class Car extends Vehicle {

    Car(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days;
    }
}

class Bike extends Vehicle {

    Bike(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return (rentalRate * days) + 100;
    }
}

public class vehManag {
    public static void main(String[] args) {

        Car c = new Car("TN38AB1234", 2000);

        Bike b = new Bike("TN38CD5678", 500);

        System.out.println("Car Details");
        c.displayDetails();
        System.out.println("Rental Amount: " + c.calculateRental(3));

        System.out.println("\nBike Details");
        b.displayDetails();
        System.out.println("Rental Amount: " + b.calculateRental(3));
    }
}
