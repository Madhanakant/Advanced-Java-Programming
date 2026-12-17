class Vehicle{
    static int totalNoVehicle;
    int registrationNo;
    String vehicleType;
    Vehicle(int registrationNo,String vehicleType){
        this.registrationNo=registrationNo;
        this.vehicleType=vehicleType;
        totalNoVehicle++;

    }
    static boolean compareCategory(Vehicle v1,Vehicle v2){
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }
    void display(){
        System.out.println("Registration No :"+registrationNo);
        System.out.println("Vehicle Type :"+vehicleType);
    }
    static int countVehicle(){
        return totalNoVehicle;
    }
}
public class VehicleRegistered {
    public static void main(String[] args){
        Vehicle v1=new Vehicle(10,"Bike");
        v1.display();
        Vehicle v2=new Vehicle(11,"car");
        v2.display();
        Vehicle v3=new Vehicle(12,"Bike");
        v3.display();
        System.out.println(Vehicle.countVehicle());
        System.out.println("comparing result "+Vehicle.compareCategory(v1, v3));
    }
}
