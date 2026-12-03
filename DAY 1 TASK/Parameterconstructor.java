public class Parameterconstructor {
    int x;
    int n;

    public Parameterconstructor(int a,int b) {
        x=a;
        n=b;
    }
    public void print(){
        int result=0;
        for(int i=0;i<n;i++){ 
            result+=(1/Math.pow(x,i));
        }
        System.out.println(result);
    }
    public static void main(String args[]){
        Parameterconstructor obj=new Parameterconstructor(5,10);
        obj.print();
    }
}
