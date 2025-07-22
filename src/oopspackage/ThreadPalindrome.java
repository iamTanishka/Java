package oopspackage;

import java.util.Scanner;

public class ThreadPalindrome extends Thread {
    int a;
    int reverse =0;
    int b;
    public ThreadPalindrome(int a){
        this.a=a;
        this.b=a;
    }
    @Override
    public void run() {
        while (a > 0) {
            int temp = a % 10;
            reverse = reverse * 10 + temp;
            a = a / 10;
        }
        if (b == reverse) {
            System.out.println(b + " is a Palindrome.");
        } else {
            System.out.println(b + " is NOT a Palindrome.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int a = sc.nextInt();
        ThreadPalindrome ob = new ThreadPalindrome(a);
        ob.start();
    }
}
