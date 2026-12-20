class Employee{
    int empId;
    String empName;
    Employee(int empId,String empName){
        this.empId=empId;
        this.empName=empName;

    }
    protected double calculateSalary(){
        return 0;
    }
}
class PermanentEmployee extends Employee{
    double basicSalary;
    PermanentEmployee(int empId,String empName,double basicSalary) {
      super(empId,empName) ;
      this.basicSalary=basicSalary;
    }
    protected double calculateSalary(){
        System.out.println("Permanent employee Name :"+empName);

        return basicSalary+(basicSalary*0.30);
    }


}
class ContractEmployee extends Employee{
int NoDays;
Double dailyWage;
ContractEmployee(int empId,String empName,int NoDays,Double dailyWage) {
      super(empId,empName);
      this.NoDays=NoDays;
      this.dailyWage=dailyWage; 
    }
    protected double calculateSalary(){
        System.out.println("Contract employee Name :"+empName);

     return NoDays*dailyWage;
}
}
class Intern extends Employee{
    double stiphend;
    Intern(int empId,String empName,double stiphend) {
      super(empId,empName); 
      this.stiphend=stiphend;
    }
protected double calculateSalary(){
    System.out.println("Intern Name :"+empName);
   
    return stiphend;
}
}
public class EmpManagement {
    public static void main(String[] args){
        Employee e1=new PermanentEmployee(1,"Madhan",70000);
        Employee e2=new ContractEmployee(2,"Akash",30,1500.0);
        Employee e3=new Intern(3,"barath",12000.0);
        System.out.println(e1.calculateSalary());
        System.out.println(e2.calculateSalary());
        System.out.println(e3.calculateSalary());


    }
}
