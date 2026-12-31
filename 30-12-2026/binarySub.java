public class binarySub {
    public static void main(String[] args) {
        String n1="1011";
        String n2="0101";
        String ones="";
        int len=Math.max(n1.length(),n2.length());
        for(int i=0;i<n2.length();i++){
            if(n2.charAt(i)=='0'){
                ones+="1";
            }
            else{
                ones+="0";
            }

        }
        String twos="";
        int c=1;
        for(int i=ones.length()-1;i>=0;i--){
            int n=ones.charAt(i)-'0'+c;
            twos=n%2+twos;
            c=n/2;
        }
        String res="";
        c=0;
        int b1=0,b2=0;
        int i=n1.length()-1;
        int j=twos.length()-1;
        while(i>=0||j>=0||c!=0){
            b1=(i>=0)?n1.charAt(i)-'0':0;
            b2=(j>=0)?twos.charAt(j)-'0':0;
            int sum=b1+b2+c;
            res=sum%2+res;
            c=sum/2;
            i--;
            j--;

        }
        while(res.length()>len){
            res=res.substring(1);
        }
        System.out.println(res);

    }    
}
