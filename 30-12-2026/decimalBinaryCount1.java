public class decimalBinaryCount1 {
    public static void main(String[] args){
        String decimal="27";
        int num=Integer.parseInt(decimal);
        String result="";
        int max_count=0;
        int count=0;
        while(num>0){
            if(num%2==1){
                count++;
            }
            else{
                count=0;
            }
            max_count=Math.max(max_count,count);
            result=num%2+result;
            num=num/2;
        }
        System.out.println(result);
        System.out.println(max_count);
    }    
}
