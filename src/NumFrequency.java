import java.util.Scanner;

public class NumFrequency {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        String a= sc.next();
        int count=0;
        int right=a.length()-1;
        System.out.println("enter the number to chek the frequency");
        char b=sc.next().charAt(0);
        while(right>=0){
            if(b==a.charAt(right)){
                count++;
            }
            right--;
        }
        System.out.println(count);
        Freq2 ob=new Freq2();
        ob.feq();

    }
}
class Freq2{
    public void feq(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int a= sc.nextInt();
        System.out.println("enter the number to search");
        int b=sc.nextInt();
        int temp=0;
        int count=0;
        while(a>0){
            temp=a%10;
            if(temp==b){
                count++;
            }
            a=a/10;
        }

        System.out.println(count);
    }
}