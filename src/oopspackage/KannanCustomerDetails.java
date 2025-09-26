package oopspackage;

interface BonusPoints{
    double calculateBonusPoints();
}
interface DoorDelivery{
    double deliveryCharge();
}
public class KannanCustomerDetails implements BonusPoints, DoorDelivery{
    private String customerName;
    private String phoneNumber;
    private String streetName;
    private double billAmount;
    private int distance;
    public String getCustomerName(){
        return customerName;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public String getStreetName(){
        return streetName;
    }
    public int getDistance(){
        return distance;
    }
    public double getBillAmount(){
        return billAmount;
    }
    public void setCustomerName(String customerName){
        this.customerName=customerName;
    }
    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber=phoneNumber;
    }
    public void setStreetName(String streetName){
        this.streetName=streetName;
    }
    public void setBillAmount(double billAmount){
        this.billAmount=billAmount;
    }
    public void setDistance(int distance){
        this.distance=distance;
    }
    public KannanCustomerDetails(String customerName,String phoneNumber,String streetName, double billAmount,int distance ){
        this.customerName=customerName;
        this.phoneNumber=phoneNumber;
        this.streetName=streetName;
        this.billAmount=billAmount;
        this.distance=distance;
    }
    public double calculateBonusPoints(){
        if(billAmount>=250){
            return billAmount/10;
        }
        else{
            return 0;
        }
    }
    public double deliveryCharge(){
        if(distance>=25){
            return 8*distance;
        }
        else if(distance>=15 && distance<25){
            return 5*distance;
        }
        else if(distance<15 && distance>0){
            return 2*distance;
        }
        else{
            return 0;
        }
    }
}
