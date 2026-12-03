class Noargument{
    int x;
    int n;
    Noargument(){
        x=2;
        n=10;
    }
    public void print(){
        for(int i=0;i<n;i++){ 
            System.out.println(Math.pow(x,i));
        }
    }
    public static void main(String[] args) {
        Noargument obj=new Noargument();
        obj.print();
    }
}