
public class decimaltooctal {
    public static void main(String[] args) {
        int n=124;
        String res="";
        while(n>0){
            int dig=n%8;
            res=dig+res;
            n=n/8;
        }  
        System.out.println(Integer.parseInt(res));
    }
}    

