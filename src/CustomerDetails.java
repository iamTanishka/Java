import java.sql.SQLOutput;
import java.util.Scanner;
import java.lang.String;
import java.lang.*;
class CustomerDetails {
    private String customerName;
    private long phoneNumber;
    private String address;
    public CustomerDetails(String customerName, long phoneNumber,String address){
        this.customerName=customerName;
        this.phoneNumber=phoneNumber;
        this.address=address;
    }
    public String getcustomerName(){
        return customerName;
    }
    public long getphoneNumber(){
        return phoneNumber;
    }
    public String getaddress(){
        return address;
    }
    public void setcustomerName(String customerName) {
    this.customerName=customerName;
    }
    public void setaddress(String address){
    this.address=address;
    }
    public void setPhoneNumber(long phoneNumber){
        this.phoneNumber=phoneNumber;
    }
}
abstract class Bero{
    protected String beroType;
    protected String beroColour;
    protected double price;
    public Bero(String beroType, String beroColour, double price){
        this.beroType=beroType;
        this.beroColour=beroColour;
        this.price=price;
    }
    public String getberoType(){
        return beroType;
    }
    public String getberoColour(){
        return beroColour;
    }
    public double getprice(){
        return price;
    }
    public void setberoType(String beroType) {
        this.beroType=beroType;
    }
    public void setberoColour(String beroColour){
        this.beroColour=beroColour;
    }
    public abstract void calculatePrice();

}
class SteelBero extends Bero{
    private int beroHeight;
    public SteelBero(String beroType, String beroColour,double price,int beroHeight){
        super(beroType,beroColour,price);
        this.beroHeight=beroHeight;
    }
    public int getBeroHeight(){
        return beroHeight;
    }
    public void setBeroHeight(int beroHeight){
        this.beroHeight=beroHeight;
    }
    public void calculatePrice(){
        if(beroHeight==3){
            price=5000;
            System.out.println("price="+5000);
        }
        else if (beroHeight==5) {
            price=8000;
            System.out.println("price="+8000);
        }
        else{
            price=10000;
            System.out.println("price="+10000);
        }
    }
}
class WoodenBero extends Bero{
     private String woodType;
    public WoodenBero(String beroType, String beroColour,double price, String woodType){
        super(beroType,beroColour,price);
        this.woodType=woodType;
    }
    public String getWoodType() {
        return woodType;
    }

    public void setWoodType(String woodType) {
        this.woodType = woodType;
    }
    public void calculatePrice(){
        if(woodType.equalsIgnoreCase("Teak Wood")){
            price=5000;
            System.out.println("price="+5000);
        }
        else if (woodType.equalsIgnoreCase("Engineered Wood")){
            price=8000;
            System.out.println("price="+8000);
        }
        else{
            price=10000;
            System.out.println("price="+10000);
        }
    }
}
class Discount {
    public static double calculateDiscount(Bero obj){
        if(obj instanceof SteelBero){
            return (obj.price * 10) / 100;
        }
        else{
            return (obj.price * 15) / 100;
        }
    }
}
