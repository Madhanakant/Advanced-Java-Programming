 class stcmethod{
    int i;
    static void display(stcmethod o){
        System.out.println(o.i++);
    }
}
public class staticmethod {
   public static void main(String[] args) {
    stcmethod m=new stcmethod();
    stcmethod.display(m);       
   }
} 

