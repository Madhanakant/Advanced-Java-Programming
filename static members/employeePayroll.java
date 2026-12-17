class employee{
    int employeeId;
    String name;
    Double salary;
    static int nextEmployeeId=1000;
    static int totalEmployee;
    
    employee(String name,Double salary){
        employeeId=nextEmployeeId++;

        this.name=name;
        this.salary=salary;
    }
    void display(){
        System.out.println("Employee Id "+employeeId);
        System.out.println("Employee Name "+name);
        System.out.println("Employee salary "+salary);
        System.out.println();
    }
    static int getCount(){
        return totalEmployee;
    }
}
public class employeePayroll {
    public static void main(String[] args){
        employee e1=new employee("Madhan",50000.0);
        employee e2=new employee("Akash",60000.0);
        employee e3=new employee("bharath",70000.0);
        employee e4=new employee("magesh",80000.0);
        employee e5=new employee("harish",100000.0);
        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();
        System.out.println(employee.getCount());
    }
}
