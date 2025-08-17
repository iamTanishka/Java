import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateTimeDemo {
    public static void main(String[] args) {
//        LocalDate ob=LocalDate.now();`
//        System.out.println(ob);
//        LocalDate ob2= LocalDate.from(LocalTime.now());
//        LocalTime ob2=LocalTime.now();
//        System.out.println(ob2);
        LocalDateTime ob3=LocalDateTime.now();
        System.out.println("before format:"+ob3);
        DateTimeFormatter formater=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss:ms");
        String result=formater.format(ob3);
        System.out.println(result);
    }
}
