
abstract class Employee {

    final int id;
    final String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {

    double basicSalary, allowance;

    TeachingStaff(int id, String name, double salary, double allowance) {
        super(id, name);
        this.basicSalary = salary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {

    double basicSalary, bonus;

    AdministrativeStaff(int id, String name, double salary, double bonus) {
        super(id, name);
        this.basicSalary = salary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

public class empManag {
    public static void main(String[] args) {

        TeachingStaff t = new TeachingStaff(101, "Arun", 40000, 5000);

        AdministrativeStaff a = new AdministrativeStaff(102, "Kumar", 25000, 3000);

        t.displayDetails();

        System.out.println();

        a.displayDetails();
    }
}
