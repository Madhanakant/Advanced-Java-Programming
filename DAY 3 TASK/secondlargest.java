import java.util.Scanner;
public class secondlargest {
public static void main(String[] args){
 Scanner sc=new Scanner(System.in);
 int a[]=new int[5];
 System.out.println("Enter 5 numbers:");
 for(int i=0;i<a.length;i++){
    a[i]=sc.nextInt();
 }   
int largest=0;
int secondlargest=0;
for(int i=0;i<a.length;i++){
    if(a[i]>largest){
        secondlargest=largest;
        largest=a[i];
    }
    else if(a[i]>secondlargest && a[i]<largest){
        secondlargest=a[i];
    }
}
System.out.println("The largest number is "+secondlargest);
}    
}
