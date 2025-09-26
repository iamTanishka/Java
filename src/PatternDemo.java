import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;
public class PatternDemo {
//    public static void main(String[] args){

//        Pattern pattern=Pattern.compile("@gmail.com", Pattern.);
////        CASE_INSENSITIVE , LITERAL
//        Matcher match=pattern.matcher("regex pooja@gmail.com");
////                matcher always boolean type matches the value of one string with another string
//        boolean res= match.find();
//        if(res){
//            System.out.println("Matched");
//        }
//        else{
//            System.out.println("not");
//        }
//        Scanner sc=new Scanner(System.in);
//        String text=sc.nextLine();
//        String regex = "\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\\b";
//        Pattern pattern=Pattern.compile(regex);
//        Matcher matcher=pattern.matcher(text);
//        if(matcher.find()){
//            System.out.println("email found: "+matcher.group());
//        }
        /*Scanner sc=new Scanner(System.in);
        String text=sc.nextLine();
//        String regex = "\\b[A-Za-z0-9._%+\\-#$%^&*]{8,}\\b";
        String regex = "\\b[A-Za-z0-9._%+\\-#$%^&*]{2}\\b";
        Pattern pattern=Pattern.compile(regex);
        Matcher matcher=pattern.matcher(text);
        if(matcher.find()){
            System.out.println("pass found: "+matcher.group());
        }
        else{
            System.out.println("not found");
        }*/
        /*Scanner sc=new Scanner(System.in);
//        String text=sc.nextLine();
//        String regex = "\\b[A-Za-z0-9._%+\\-#$%^&*]{8,}\\b";
        System.out.println("enter the the content");
        String input= sc.nextLine();
        System.out.println("enter the the char to remove");
        String removechar=sc.nextLine();
        String result=removeSpecialCharacter(input,removechar);
        System.out.println("Original:"+input);
        System.out.println("After removing specail char: "+result);
    }

        public static String removeSpecialCharacter(String str, String removechar){
//            String regex = "[^a-zA-Z0-9\\s]";
            String regex = "[" +removechar+"]";
            return str.replaceAll(regex, "");
        }*/

//}
}

