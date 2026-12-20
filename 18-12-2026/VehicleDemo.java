
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle starting");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine started");
    }

    @Override
    public double calculateMileage() {
        return 20.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 8.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Hybrid engine activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

class VehicleDemo {

    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        v = new ElectricCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        v = new HybridCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
    }
}
