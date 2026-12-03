import java.util.Scanner;

public class array2 {
    public static void main(String[] args){
        int[] a=new int[10];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 5 numbers:");
        for(int i=0;i<5;i++){ 
            a[i]=sc.nextInt();
        }
        System.out.println("The 5 numbers are:");
        for(int i=0;i<5;i++){ 
            System.out.println(a[i]);
        }
    }
}
