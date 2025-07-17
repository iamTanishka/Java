import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        System.out.println("enter the word");
        Scanner sc=new Scanner(System.in);
        String a=sc.next();
        System.out.println(a);
        int right=a.length()-1;
        while(right>=0){
            System.out.print(a.charAt(right));
            right--;
        }
    }
}
