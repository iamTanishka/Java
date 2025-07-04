package oopspackage;

import java.util.Scanner;
public class Product {
    int ProductId;
    double Price;
    String ProductName;
    int Quantity;
    public Product(int ProductId,String ProductName,double Price,int Quantity){
        this.ProductId=ProductId;
        this.ProductName=ProductName;
        this.Price=Price;
        this.Quantity=Quantity;
    }
//    public int getProduct(){
//        return ProductId;
//    }
//    public String getProductName(){
//        return ProductName;
//    }
//    public double Price(){
//        return Price;
//    }
//    public int getQuantity(){
//        return Quantity;
//    }
//    public void setProductId(int ProductId){
//        this.ProductId=ProductId;
//    }
//    public void setProductName(String ProductName){
//        this.ProductName=ProductName;
//    }
//    public void setPrice(double Price ){
//        this.Price=Price;
//    }
//    public void setQuantity(int Quantity){
//        this.Quantity=Quantity;
//    }
    public void Display(){
        System.out.println("oopspackage.Product Details");
        System.out.println("ID: " + ProductId);
        System.out.println("Name: " + ProductName);
        System.out.println("Price: ₹" + Price);
        System.out.println("Quantity: " + Quantity);
    }

}
class UserInterface{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        UserInterface ob= new UserInterface();
        int ProductId;
        double Price;
        String ProductName;
        int Quantity;
        System.out.println("Enter oopspackage.Product ID:");
        ProductId=sc.nextInt();
        System.out.println("Enter oopspackage.Product Name: ");
        ProductName=sc.next();
        System.out.println("Enter oopspackage.Product Price:");
        Price=sc.nextDouble();
        System.out.println("Enter oopspackage.Product Quantity: ");
        Quantity=sc.nextInt();
        Product ob2=new Product(ProductId,ProductName,Price,Quantity);
        ob2.Display();
    }
}
