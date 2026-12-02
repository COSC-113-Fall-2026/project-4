public abstract class ClubMeeting {
    public void recordAttendance(clubMember clubMember){

    }
}
class clubMember {
    String name;
    String year;
    String club;
    int ID;

    public clubMember(String name, String year, int ID){
        this.name=name;
        this.year=year;
        this.club=club;
        this.ID=ID;
    }
}

class clubOfficer extends clubMember{
    String name;
    String club;
    int ID;

    public clubOfficer(String name,String club,int ID){
        super(name,club,ID);
        this.name=name;
        this.club=club;
        this.ID=ID;

    }
}
public class SystemAdmin  {
    int ID;
    String name;
    String club;

    public SystemAdmin(String name, String club,int) {
        this.ID = ID;
        this.name = name;
        this.club = club;

    }
}
class facultyMentor {
    String name;
    String department;
    int ID;
}


