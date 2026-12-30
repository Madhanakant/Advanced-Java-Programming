public class octaltodecimal {
    public static void main(String[] args){
        int octal=28;
        int i=0;
        int result=0;
        while(octal>0){
            result=result+((octal%10) *(int)(Math.pow(2,i++)));
            octal=octal/10;
        }
        System.out.println(result);
    }    
}
