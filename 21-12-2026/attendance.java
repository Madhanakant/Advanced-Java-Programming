
abstract class Employee {

    final String policyCode;
    String name;
    int totalDays;
    int presentDays;

    Employee(String policyCode, String name,
             int totalDays, int presentDays) {
        this.policyCode = policyCode;
        this.name = name;
        this.totalDays = totalDays;
        this.presentDays = presentDays;
    }

    void recordAttendance(int presentDays) {
        this.presentDays = presentDays;
        System.out.println("Attendance recorded");
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Employee Name: " + name);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + (totalDays - presentDays));
        System.out.println("Salary Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String code, String name,
                      int total, int present) {
        super(code, name, total, present);
    }

    @Override
    double calculateDeduction() {
        int absent = totalDays - presentDays;
        return absent * 500;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String code, String name,
                     int total, int present) {
        super(code, name, total, present);
    }

    @Override
    double calculateDeduction() {
        int absent = totalDays - presentDays;
        return absent * 300;
    }
}

public class attendance {
    public static void main(String[] args) {

        PermanentEmployee p =
            new PermanentEmployee("P101", "Arun", 30, 27);

        ContractEmployee c =
            new ContractEmployee("C101", "Kumar", 30, 25);

        System.out.println("Permanent Employee");
        p.generateReport();

        System.out.println("\nContract Employee");
        c.generateReport();
    }
}
