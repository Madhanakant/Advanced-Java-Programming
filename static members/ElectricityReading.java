class consumer{
    static double pricePerUnit=5.50;
    String name;
    int unitConsumed;
    consumer(String name,int unitConsumed){
        this.name=name;
        this.unitConsumed=unitConsumed;
    }
    static void updateValue(double v){
        pricePerUnit=v;
    }
    static double totalPrice(consumer o){
        return pricePerUnit*o.unitConsumed;
    }

}
public class ElectricityReading{
    public static void main(String[] args) {
        consumer c1=new consumer("madhan",108);
        consumer c2=new consumer("akash",120);
        System.out.println(consumer.totalPrice(c1));
        consumer.updateValue(8.5);
        System.out.println(consumer.totalPrice(c2));

    }
}
