import java.util.Scanner;

public class binaryAdd {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String n1="",n2="";
        System.out.println("Enter num 1");
        n1=sc.next();
        System.out.println("Enter num 2");
        n2=sc.next();
        int i=n1.length()-1;
        int j=n2.length()-1;
        int b1=0,b2=0;
        int c=0;
        int sum=0;
        String result="";
        while(i>=0||j>=0||c!=0){
            b1=(i>=0)?n1.charAt(i)-'0':0;
            b2=(j>=0)?n2.charAt(j)-'0':0;
            sum=b1+b2+c;
            result=sum%2+result;
            c=sum/2;
            i--;
            j--;
        }   
        System.out.println("The result is :");
        System.out.println(result);

    }    
}
