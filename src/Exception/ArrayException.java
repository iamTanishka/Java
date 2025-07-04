package Exception;

import java.util.Scanner;

public class ArrayException {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the length");
        int n=sc.nextInt();
        try{
            int ar[]=new int[n];
            for(int i=0; i<=n; i++){
                ar[i]=sc.nextInt();
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("impportant");
        }
        System.out.println("rest of the code");
    }
}
