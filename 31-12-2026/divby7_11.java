import java.util.Scanner;
public class divby7_11 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int count=0;
        int i=100;
        while (true) { 
            if((i%7==0) && (i%11==0)){
                count++;
                System.out.println(i);
            }
            if(count==3){
                break;
            }
            i++;
        }
    }
}
