import java.util.Scanner;

public class prime {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the starting limit :");
        int n1=sc.nextInt();
        System.out.println("Enter the ending limit :");
        int n2=sc.nextInt();
        for(int i=n1;i<=n2;i++){
            boolean result=true;
            for(int j=2;j<=i/2;j++){
                if(i%j==0){
                    result=false;
                    break;

                }
            }
            if(!result){
                continue;
            }
            System.out.println(i);
        }
    }    
}
