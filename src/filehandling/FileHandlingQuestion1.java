package filehandling;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class FileHandlingQuestion1 {
    public static void main(String[] args) {
        try{
            File myfile = new File("fileWrite1");
            if(myfile.exists()){
                System.out.println("File already exists.");
            }
            else{
                myfile.createNewFile();
                System.out.println("File created");
            }

            FileWriter writer = new FileWriter("fileWrite1");
            writer.write("Read this file in another fileRead2.");
            System.out.println("String added to the fileWrite1.");
            writer.close();

            FileReader reader = new FileReader("fileWrite1");
            FileWriter writer2 = new FileWriter("fileWrite2.txt");
            Scanner obj = new Scanner(reader);
            while(obj.hasNext()){
                String a = obj.nextLine();
                writer2.write(a);
                writer2.append(" Here is your copied context.");
                // System.out.println("'" + obj.nextLine()+ "'has been read in new file!" );
            }
            reader.close();
            writer2.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}