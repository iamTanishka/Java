package oopspackage;

import java.util.Scanner;
public class KannanUserInterface {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the customer name");
        String customerName=sc.nextLine();
        System.out.println("Enter the phone number");
        String phoneNumber=sc.nextLine();
        System.out.println("Enter the street name");
        String StreetName=sc.nextLine();
        System.out.println("Enter the bill amount");
        double billAmount=sc.nextDouble();
        System.out.println("Enter the distance");
        int distance=sc.nextInt();
        KannanCustomerDetails ob=new KannanCustomerDetails(customerName,phoneNumber,StreetName,billAmount,distance);
        System.out.println("Customer name:"+ob.getCustomerName());
        System.out.println("Phone number:"+ob.getPhoneNumber());
        System.out.println("Street name:"+ob.getStreetName());
        System.out.println("Bonus points:"+ob.calculateBonusPoints());
        System.out.println("Delivery charge:"+ob.deliveryCharge());
    }
}
