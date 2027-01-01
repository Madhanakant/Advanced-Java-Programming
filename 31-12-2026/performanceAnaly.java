import java.util.Scanner;
public class performanceAnaly {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your Grade :");
        char grade=sc.next().toUpperCase().charAt(0);
        switch(grade){
            case 'A':
                System.out.println("Excellent");
                System.out.println("Remark :OutStanding Performence");
                break;
            case 'B':
                System.out.println("Very Good");
                System.out.println("Remark: Keep Improving");
                break;
            case 'C':
                System.out.println("Good");
                System.out.println("Remark: Do Better");
                break;
            case 'D':
                System.out.println("Average");
                System.out.println("Remark: More performence required");
                break;  
            case 'F':
                System.out.println("Fail"); 
                System.out.println("Work hard and try againard a
                break;nd try again");  
                break;
        }

    }    
}
