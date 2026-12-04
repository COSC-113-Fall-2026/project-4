import java.util.Scanner;
public class Clubs {

    String name;
    String location;
    String members;

    public Clubs(String name, String location, String members){
        this.name = name;
        this.location = location;
        this.members = members;
        FileInput.Members(members);
    }

}
