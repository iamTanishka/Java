package switchcase;

import java.util.Scanner;
public class Classswitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter teh units consumed");
        int units = sc.nextInt();
        double bill=0;
        switch(0){
            default:
                if(units >300){
                    bill +=(units-300)*20;
                    units=300;
                }
            case 4:
                if(units>200){
                    bill +=(units-200)*15;
                    units=200;
                }
            case 3:
                if(units>150){
                    bill +=(units-150)*10;
                    units=150;
                }
            case 2:
                if(units>100){
                    bill +=(units-100)*5;
                    units=100;
                }
            case 1:
                if (units > 0) {
                    bill += units * 6;
                }
        }
        System.out.println("Total Electricity Bill: ₹" + bill);
        }
    }

