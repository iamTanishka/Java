package Exception;

import java.util.Scanner;

public class PrimeException {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        try {
            int a = sc.nextInt();
            if(a<0){
            }
            for (int i = 0; i <= a / 2; i++) {
                if (i % 2 == 0) {
                    count++;
                }
            }
            if (count > 2) {
                System.out.println("composite");
            } else {
                System.out.println("prime");
            }
        }
        catch(Exception e){
        System.out.println("Error");
    }
    }
}
