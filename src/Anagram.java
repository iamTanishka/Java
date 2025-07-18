//import java.util.HashSet;
//import java.util.Scanner;
//import java.util.Set;
//
//public class Anagram {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter the string");
//        String a=sc.next();
//        Set<Character> set = new HashSet<>();
//
//        for (char c : a.toCharArray()) {
//            set.add(c);
//        }
//        System.out.println(set);
//        int left=0;
//        int right= set.size();
//    }
//}
public class Anagram {

    public static class StringAnagrams {
        static void generateAnagrams(String str, String ans) {

            if (str.isEmpty()) {
                System.out.println(ans);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                String remaining = str.substring(0, i) + str.substring(i + 1);
                generateAnagrams(remaining, ans + ch);
            }
        }
        public static void main(String[] args) {
            String input = "abc";
            System.out.println("Anagrams of " + input + " are:");
            generateAnagrams(input, "");
        }
    }
}

//set.tocharArray();