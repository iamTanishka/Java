import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Anagram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string");
        String a=sc.next();
        Set<Character> set = new HashSet<>();

        for (char c : a.toCharArray()) {
            set.add(c);
        }
        System.out.println(set);
        int left=0;
        int right= set.size();
    }
}
