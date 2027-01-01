import java.util.Scanner;
public class NumberProperty {
    public static void main(String[] args){
        int num;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        num=sc.nextInt();
        System.out.println("1.Positive or Negative :");
        System.out.println("2.Odd or even");
        System.out.println("3.Divisible by 5");
        System.out.println("4.Palindrome");
        System.out.println("Enter a choice :");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println(num>0?"Positive":"Negative");
                break;
            case 2:
                System.out.println(num%2==0?"Even":"Odd");
                break;
            case 3:
                System.out.println(num%5==0?"Divisible by 5":"Not Divisible by 5");
                break;
            case 4:
                int rev=0;
                int t=num;
                while(t>0){
                    rev=rev*10+t%10;
                    t=t/10;
                }
                System.out.println(rev==num?"Palindrome":"Not Palindrome");
                break;
            default:
                System.out.println("Enter valid choice");
        }

    }    
}
