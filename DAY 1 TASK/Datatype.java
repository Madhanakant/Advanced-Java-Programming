public class Datatype {
        byte b;
        short s;
        int i;
        long l;
        double d;
        float f;
        boolean bo;
        char c;
        String st;
        public void print(){
                System.out.println(b);
                System.out.println(s);
                System.out.println(i);
                System.out.println(l);
                System.out.println(d);
                System.out.println(f);
                System.out.println(bo);
                System.out.println(c);
                System.out.println(st);
        }
        public static void main(String args[]){
                Datatype obj=new Datatype();
                obj.print();
        }

    
}
