
public class binaryCount {
    public static void main(String[] args){
        int n1=27;
        int count=0;
        String binary="";
        while(n1>0){
                binary=n1%2+binary;
                if((n1%2)==1){
                    count++;
                }
                n1=n1/2;
            }
        
        System.out.println(binary);
        System.out.println("No of 1's = "+count);
    }    
}
