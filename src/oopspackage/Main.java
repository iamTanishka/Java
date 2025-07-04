package oopspackage;

import java.util.Scanner;
public class Main {
//    public static void main(String[] args) {
    public void fine(){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number: ");
        int num=sc.nextInt();
        int temp=num;
        int c=num;
        int count=0;
        int i=0;
        while(temp>0){
            temp /= 10;
            int rem=num%10;
            count++;
            i++;

        }
        int j=0;
        int a=0;
        int sum=0;
        int b=0;
        while(j<=count){
            a=c%10;
            b=(int)Math.pow(a,count);
            sum+=b;
            c=c/10;
            j++;

        }
        if(num==sum){
            System.out.println(num+"=is armstrong number");
        }
        else{
            System.out.println("not a arm strong number");
        }
    }
}

