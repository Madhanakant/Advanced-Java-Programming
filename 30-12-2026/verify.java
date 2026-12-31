
public class verify {
    public static void main(String args[]){
        String num="1011";
        String ones="";
        for(int i=0;i<num.length();i++){
            if(num.charAt(i)=='1'){
                ones+="0";
            }
            else{
                ones+="1";
            }
        }
        System.out.println("once complement value is :"+ones);
        String twos="";
        int c=1;
        for(int i=ones.length()-1;i>=0;i--){
            int dig=ones.charAt(i)-'0';
            int sum=dig+c;
            twos=sum%2+twos;
            c=sum/2;
        }
        System.out.println(twos);
        int i=num.length()-1;
        int j=twos.length()-1;
        c=0;
        int b1=0,b2=0;
        String res="";
        while(i>=0||j>=0||c!=0){
            b1=(i>=0)?num.charAt(i)-'0':'0';
            b2=(j>=0)?twos.charAt(j)-'0':'0';
            int dig=b1+b2+c;
            res=dig%2+res;
            c=dig/2;
            i--;
            j--;
        }
        System.out.println(res);
    }    
}
