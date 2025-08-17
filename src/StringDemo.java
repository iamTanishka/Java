import java.util.Scanner;

public class StringDemo {
    public static void main(String[] args) {
//        char[] arr= new char[]{'t', 'a', 'n', 'i', 's', 'h', 'k', 'a'};
//        System.out.println(arr);
//        String ob=new String(arr);
//        System.out.println(arr);
//        int count=0;
//        char [] arr2=new char[]{'s','a','s','s'};
//        for(int i=0; i<arr.length; i++){
//            int count =
//            }
//        }
//        String Firstname="Tanishka";
//        String Lname=" sassy";
//        System.out.println(Firstname+Lname);
//        String gurl=Firstname.concat(Lname);
//        System.out.println(gurl);
//        StringBuffer ob=new StringBuffer(); //slow
//        ob.append("Tanishka");
//        ob.append(" sassy");
//        System.out.println(ob);
//        System.out.println(ob.reverse());
//        StringBuilder ob2 = new StringBuilder(); //fast
//        ob2.append("nand");
//        StringBuilder ob3 = new StringBuilder(ob2);
//        ob3.reverse();
//        if (ob3.toString().equals(ob2.toString())){
//            System.out.println("pallindrome");
//        }
//        else{
//            System.out.println("not pallidrome");
//        }
        Scanner sc=new Scanner(System.in);
        StringBuilder ob2 = new StringBuilder(); //fast
        ob2.append(sc.nextLine());
        StringBuilder ob3 = new StringBuilder(ob2);
        ob3.reverse();
        if (ob3.toString().equals(ob2.toString())){
            System.out.println("pallindrome");
        }
        else{
            System.out.println("not pallidrome");
        }
    }
}
