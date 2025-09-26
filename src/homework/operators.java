package homework;

import java.util.Scanner;
public class operators {
    public static void main(String[] args) {
//    multiple conditions
//    Logical and and logical or
//        int a = 6;
//        int b = 88;
//        boolean result = (a < b) && (b == 88);
//        System.out.println(result);
//        int res= a<b ? a:b;
//        System.out.println(res);
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the marks");
        int A=sc.nextInt();
        {
            if(A>90 && A<=100){
                System.out.println("Grade A");
            }
            else if(A>70 && A<=90){
                System.out.println("Grade B");
            }
            else if(A>60 && A<=70){
                System.out.println("Grade oopspackage.C");
            }
            else if(A>40 && A<=60){
                System.out.println("Grade D");
            }
        }

//                System.out.print("Enter total units consumed: ");
//                int units = sc.nextInt();
//                double bill = 0;
//
//                switch (0) {
//                    default:
//                        if (units > 300) {
//                            bill += (units - 300) * 20;
//                            units = 300;
//                        }
//                    case 4:
//                        if (units > 200) {
//                            bill += (units - 200) * 15;
//                            units = 200;
//                        }
//                    case 3:
//                        if (units > 150) {
//                            bill += (units - 150) * 10;
//                            units = 150;
//                        }
//                    case 2:
//                        if (units > 100) {
//                            bill += (units - 100) * 7;
//                            units = 100;
//                        }
//                    case 1:
//                        if (units > 0) {
//                            bill += units * 6;
//                        }
//                }
//
//                System.out.println("Total Electricity Bill: ₹" + bill);
            }
}
