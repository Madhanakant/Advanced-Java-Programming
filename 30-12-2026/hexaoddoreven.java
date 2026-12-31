
public class hexaoddoreven {
    public static void main(String[] args){
        String hexa="2F";
        char last=hexa.charAt(hexa.length()-1);
        if(last=='2'||last=='4'||last=='6'||last=='8'||last=='A'||last=='C'||last=='E'){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }    
}
