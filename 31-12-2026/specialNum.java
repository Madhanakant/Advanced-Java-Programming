import java.util.Scanner;

public class specialNum {
    public static void main(String[] args){
    int count=0;
    for(int i=1;i<=1000;i++){
        int sum=0;
        int t=i;
        while(t>0){
            sum+=t%10;
            t/=10;
        }
        if(sum%5==0){
            System.out.println(i);
            count++;
        }
        else{
            continuenue;
        }
        if(count==5){
            break;
        }
    }        

    }    
}
