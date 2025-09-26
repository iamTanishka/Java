import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
public class RegexException {
    private static String reg ="[java" ;
    private static String MSG ="Hi, the person who wrote this java code is soooo pretty!!!! her name is tanishka the goddess";

    public static void main(String []args){
        Pattern pattern=null;
        Matcher matcher=null;
        try{
            pattern =Pattern.compile(reg);
            matcher =pattern.matcher(MSG);
        }
        catch(PatternSyntaxException pse){
            System.out.println("PatternSyntaxException: ");
            System.out.println("Pattern: "+pse.getPattern());
            System.out.println("Description: "+pse.getDescription());
            System.out.println("Message: "+pse.getMessage());
            System.out.println("Index: "+pse.getIndex());
            System.exit(0);
        }
        boolean found=false;
        while(matcher.find()){
            System.out.println("Found the text"+matcher.start());
            found=true;
        }
        if(!found){
            System.out.println("No match found!");
        }
    }
}
