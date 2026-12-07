
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Arrays;

public class FileInput {

    private static String[] name;
    private static String[] year;
    private static String[] ID;

    public FileInput(String doc) {

        int count = 0;

        try {
            File input = new File(doc);
            Scanner scan = new Scanner(input);

            while (scan.hasNextLine()) {
                String line = scan.nextLine().trim();

                if (!line.isEmpty() && line.split("\\s+").length >= 3) {
                    count++;
                }
            }

            scan.close();

        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
            System.err.println("Looking in: " + System.getProperty("user.dir"));
            name = new String[0];
            year = new String[0];
            ID = new String[0];
            return;
        }

        name = new String[count];
        year = new String[count];
        ID = new String[count];

        // Second pass: read file contents
        try {
            File input = new File(doc);
            Scanner scann = new Scanner(input);

            count = 0;

            while (scann.hasNextLine()) {

                String line = scann.nextLine().trim();
                System.out.println("Reading line: [" + line + "]");

                String[] properties = line.split("\\s+");

                System.out.println("First value: " + properties[0]);
                System.out.println("Second value: " + properties[1]);
                System.out.println("Last value: " + properties[properties.length - 1]);

                if (properties.length >= 3) {

                    // Everything before the last two fields is the name
                    name[count] = String.join(" ",
                            Arrays.copyOf(properties, properties.length - 2));

                    // Second-to-last field is the year
                    year[count] = properties[properties.length - 2];

                    // Last field is the ID
                    ID[count] = properties[properties.length - 1];

                    count++;
                }
            }

            scann.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


    public String[] Members() {
        return name;
    }

    public String[] Years() {
        return year;
    }

    public String[] IDs() {
        return ID;
    }

    public void getMembers() {
        System.out.println(Arrays.toString(Members()));
    }

    public void getYears() {
        System.out.println(Arrays.toString(Years()));
    }

    public void getID() {
        System.out.println(Arrays.toString(IDs()));
    }
}
