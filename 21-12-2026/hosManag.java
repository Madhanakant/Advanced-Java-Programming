
abstract class Patient {

    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateCharge();

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: " + calculateCharge());
    }
}

class Inpatient extends Patient {

    double treatmentCharge;
    double roomCharge;
    int days;

    Inpatient(int id, String name, double treatment,
              double room, int days) {
        super(id, name);
        this.treatmentCharge = treatment;
        this.roomCharge = room;
        this.days = days;
    }

    @Override
    double calculateCharge() {
        return treatmentCharge + (roomCharge * days);
    }
}

class Outpatient extends Patient {

    double consultationCharge;
    double medicineCharge;

    Outpatient(int id, String name, double consultation,
               double medicine) {
        super(id, name);
        this.consultationCharge = consultation;
        this.medicineCharge = medicine;
    }

    @Override
    double calculateCharge() {
        return consultationCharge + medicineCharge;
    }
}

public class hosManag {
    public static void main(String[] args) {

        Inpatient i = new Inpatient(101, "Arun", 5000, 1000, 3);

        Outpatient o = new Outpatient(102, "Kumar", 500, 300);

        System.out.println("Inpatient Details");
        i.displayDetails();

        System.out.println("\nOutpatient Details");
        o.displayDetails();
    }
}
