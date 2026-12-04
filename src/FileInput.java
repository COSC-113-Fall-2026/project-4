import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class FileInput {


    public static String[] Members(String doc){
        Pattern pat = Pattern.compile("\\d+");
        int count = 0;
        try {
            File input = new File(doc);
            Scanner scan = new Scanner(input);


            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                count++;
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        String[] name = new String[count];
        String[] year = new String[count];
        String[] ID = new String[count];
        String[] Club = new String[count];
        try{
            File input = new File(doc);
            Scanner scann = new Scanner(input);


            count = 0;
            while(scann.hasNextLine()) {
                String line = scann.nextLine();
                String[] properties = line.split(" ");
                String arr = properties[0];
                String arr2 = properties[1];
                String arr3 = properties[2];
                String arr4 = properties[3];

                name[count] = arr;
                year[count] = arr2;
                ID[count] = arr3;
                Club[count] = arr4;
                Matcher matcher = pat.matcher(line);
                while (matcher.find()) {


                    String cleanedName = line.replaceAll("\\d+", "").trim();


                }
                count++;
            }
            scann.close();

           /* for(String mem : name){
                System.out.println(mem);
            }
            for(String mem : year){
                System.out.println(mem);
            }
            for(String mem : ID){
                System.out.println(mem);
            }
            for(String mem : Club){
                System.out.println(mem);
            } */
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        return name;

    }
}
