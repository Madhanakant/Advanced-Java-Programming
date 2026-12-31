
public class binarytodecimal {
 public static void main(String[] args){
    String binary="1011";
    int base=1;
    int result=0;
    for(int i=binary.length()-1;i>=0;i--){
        int dig=binary.charAt(i)-'0';
        result+=dig*base;
        base=base*2;
    }
    System.out.println(result);
 }
}


