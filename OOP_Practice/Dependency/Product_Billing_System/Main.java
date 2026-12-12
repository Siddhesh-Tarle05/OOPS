package OOP_Practice.Dependency.Product_Billing_System;
class Product{
    private int id;
    private String name;
    private double price;
    Product(int id,String name,double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public double getPrice(){
        return price;
    }
}
class BillGenerator{
    void generateBill(Product p){
        double fPrice= p.getPrice()*18/100 + p.getPrice();
        System.out.println(p.getName()+p.getPrice()+"GST (18%)"+fPrice);
    }
}
public class Main {
    public static void main(String[] args) {
        Product p = new Product(10, "belt", 200);
        BillGenerator b = new BillGenerator();
        b.generateBill(p);
    }
}
