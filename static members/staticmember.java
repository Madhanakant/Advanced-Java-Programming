class main{
    static int i;
    void display(){
        System.out.println(i++);
    }
}
public class staticmember {
   public static void main(String[] args){
    main m=new main();
    main n=new main();
    m.display();
    n.display();
   } 
}
