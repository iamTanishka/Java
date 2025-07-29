import java.util.Scanner;

class UserInterface{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your Name: ");
        String customerName=sc.nextLine();
        System.out.print("Enter you Phone Number: ");
        long phoneNumber=Long.parseLong(sc.nextLine());
        System.out.print("Enter you address: ");
        String address=sc.nextLine();
        CustomerDetails ob=new CustomerDetails(customerName, phoneNumber, address);
        System.out.print("Enter the bero type (wooden bero or steel bero: ");
        String beroType=sc.nextLine();
        System.out.println("Enter the Bero Colour: ");
        String beroColour=sc.next();
        if(beroType.equalsIgnoreCase("Steel Bero")){
            System.out.print("Enter the Heght of Bero (3/5/7) : ");
            int beroHeight=sc.nextInt();
            SteelBero obj=new SteelBero(beroType,beroColour,0.0,beroHeight);
            obj.calculatePrice();
            double DisountAmt=Discount.calculateDiscount(obj);
            System.out.print("Discount: ₹" + DisountAmt);
            System.out.print("final price="+(obj.getprice()-DisountAmt));
        }
        else if(beroType.equalsIgnoreCase("Wooden Bero")){
            System.out.println("Enter the wood type: ");
            String woodType=sc.next();
            WoodenBero obj=new WoodenBero(beroType,beroColour,0.0,woodType);
            obj.calculatePrice();
            double DisountAmt=Discount.calculateDiscount(obj);
            System.out.print("Discount: ₹" + DisountAmt);
            System.out.print("final price="+(obj.getprice()-DisountAmt));
        }
        else{
            System.out.println("Invalid bero type");
        }
    }
}
