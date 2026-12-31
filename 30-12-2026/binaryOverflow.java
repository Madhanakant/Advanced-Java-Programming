public class binaryOverflow {
    public static void main(String[] args){
        String n1="1011";
        String n2="1000";
        int bitSize=4;
        String res="";
        int b1=0,b2=0,c=0;
        int i=n1.length()-1;
        int j=n2.length()-1;
        while(i>=0||j>=0||c!=0){
            b1=(i>=0)?n1.charAt(i)-'0':0;
            b2=(j>=0)?n2.charAt(j)-'0':0;
            int sum=b1+b2+c;
            res=sum%2+res;
            c=sum/2;
            i--;
            j--;
        }
        System.out.println(res);
        if(res.length()>bitSize){
            System.out.println("Overflow Occured");
        }
        else{
            System.out.println("No overflow");
        }
        System.out.println(res.substring(res.length()-bitSize));
    }    
}
