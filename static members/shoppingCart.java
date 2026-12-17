class cart{
    static int totalNoProduct=0;
    int noOfProduct;
    boolean isProductOrdered;
    void addProduct(){
        noOfProduct++;
        totalNoProduct++;
    }
    void displayDetails(){
        System.out.println("No of products in single cart "+noOfProduct);
    }
    static void displayCount(){
        System.out.println("Total No of items in Entire cart :"+totalNoProduct);
    }


}
public class shoppingCart {
    public static void main(String[] args) {
        
    
    cart c1=new cart();
    c1.addProduct();
    cart c2=new cart();
    c2.addProduct();
    cart.displayCount();

    }
}
