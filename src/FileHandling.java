import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class FileHandling {
    public static void main(String[] args) {
        try{
            File myfile=new File("FileTexting2.txt");
            if(myfile.exists()){
                System.out.println("File exists");
            }
            else{
                myfile.createNewFile();
                System.out.println("File created successfully");
            }
//            FileWriter writer=new FileWriter("FileTexting.txt");
//            writer.write("Welcome to the File ");
//            writer.append("java");
//            System.out.println("done");
//            writer.close();
//            FileReader reader=new FileReader("FileTexting2.txt");
//            Scanner ob=new Scanner(reader);
////            System.out.println(reader.read());
//            while (ob.hasNext()){
//                System.out.print(ob.nextLine());
//            }
            if(myfile.delete()){     //will delete the file if found else will print error
                System.out.println("Deleted");
            }
            else{
                System.out.println("Error");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }
}
