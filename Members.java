
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Members extends FileInput {

    Scanner input = new Scanner(System.in);

    private List<String> name;
    private List<String> year;
    private List<String> ID;

    public Members(String doc) {
        super(doc);

        name = new ArrayList<>(Arrays.asList(super.Members()));
        year = new ArrayList<>(Arrays.asList(super.Years()));
        ID = new ArrayList<>(Arrays.asList(super.IDs()));
    }

    public void getNames() {
        System.out.println(name);
    }

    @Override
    public void getYears() {
        System.out.println(year);
    }

    @Override
    public void getID() {
        System.out.println(ID);
    }

    public void displayInfo() {
        System.out.println("Names: " + name);
        System.out.println("Years: " + year);
        System.out.println("IDs: " + ID);
    }

    public void addMember(String student, String year, String Id) {
        name.add(student);
        this.year.add(year);
        ID.add(Id);
    }

    public void removeMember() {

        System.out.println("Enter ID of Student:");
        String studentID = input.nextLine();

        int index = ID.indexOf(studentID);

        if (index != -1) {
            name.remove(index);
            year.remove(index);
            ID.remove(index);

            System.out.println("Student removed.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public int clubIndex() {
        System.out.println("Enter ID of Student.");

        int index = ID.indexOf(input.nextLine());

        if (index == -1) {
            System.out.println("Student not found.");
        }

        return index;
    }

    public String whatClub() {

        System.out.println("What club are they joining?");
        String club = input.nextLine();

        return club;
    }
}
