import java.util.Scanner;
public class DaysWorking {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int day=0;
        System.out.println("Enter the day of the week :");
        day=sc.nextInt();
        switch(day){
            case 1:
            case 2:
            case 3: 
            case 4: 
            case 5:
                System.out.println("9 hours");
                break;
            case 6:
                System.out.println("6 hours");
                break;
            case 7:
                System.out.println("Holiday");
                break;
                
        }
    }    
}
