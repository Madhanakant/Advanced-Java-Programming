

class BankAccount{
    int AccNo;
    double balance;

     BankAccount(int AccNo,double balance) {
        this.AccNo=AccNo;
        this.balance=balance;
    }

    double withdraw(){
        return 0;
    }
}
class SavingsAccount extends BankAccount{
    double amt;
    SavingsAccount(int AccNo,double balance,double amt){
        super(AccNo,balance);
        this.amt=amt;
    }
    double withdraw(){
        if (balance-amt<5000) {
            System.out.println("Can't Withdraw");
            return -1;
        }
        return balance-amt;
    }
}
class CurrentAcount extends BankAccount{
    double amt;
    double overdraft=50000;
     CurrentAcount(int AccNo,double balance,double amt){
        super(AccNo,balance);
        this.amt=amt;
    }
double withdraw(){
       if(amt>balance){
        if(amt-balance>overdraft){
            System.out.println("Invalid Withdrawl");
            return -1;
        }
        else{
            balance=0;
            overdraft=overdraft-(amt-balance);
            return overdraft;
        }
       } 
       else{
        return balance-amt;
       }
    }
}
class SeniorCitAccount extends BankAccount{
    double amt;
 SeniorCitAccount(int AccNo,double balance,double amt){
        super(AccNo,balance);
        this.amt=amt;
    }
double withdraw(){
          if(amt>balance){
        if(amt-balance>2000){
            System.out.println("Invalid Withdrawl");
            return -1;
        }
        else{
            balance=0;
            return 2000-(balance-amt);
        }
       } 
       else{
        return balance-amt;
       }
    }
}
public class BnkManagement{
public static void main(String[] args) {
    BankAccount b1=new SavingsAccount(100,10000,5000);
    BankAccount b2=new CurrentAcount(101,10000,40000);
    BankAccount b3=new SavingsAccount(102,10000,11000);
    System.out.println(b1.withdraw());
    System.out.println(b2.withdraw());
    System.out.println(b3.withdraw());

}
}