abstract class Employee {
    abstract void calculateSalary();
    void display() {
        System.out.println("Employee Details");
    }
}

class PermanentEmployee extends Employee {
    void calculateSalary() {
        System.out.println("Permanent Employee Salary: 30000");
    }
}
class ContractEmployee extends Employee {
    void calculateSalary() {
        System.out.println("Contract Employee Salary: 15000");
    }
}
public class demoAbs {
    public static void main(String[] args) {

        PermanentEmployee p = new PermanentEmployee();
        ContractEmployee c = new ContractEmployee();

        p.display();
        p.calculateSalary();

        c.display();
        c.calculateSalary();
    }
}
