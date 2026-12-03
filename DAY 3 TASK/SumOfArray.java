import java.util.Scanner;
public class SumOfArray{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] a=new int[5];
        int sum=0;
        System.out.println("Enter 5 numbers:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<a.length;i++){
            sum+=a[i];
        }
        System.out.println("The sum of array is "+sum);
    }
}