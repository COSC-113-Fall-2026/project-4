import java.util.ArrayList;

public class Clubs extends StudentClub {

    public clubOfficer[] officers = new clubOfficer[10];
    String clubName;
    String schedule;
    String location;
    facultyMentor mentor;
    ArrayList<clubMember> members = new ArrayList<>();

    public Clubs(String clubName, String schedule, String location) {
        this.clubName = clubName;
        this.schedule = schedule;
        this.location = location;

    }

    public void clubInfo() {
        System.out.println("Club: " + clubName);
        System.out.println("Schedule: " + schedule);
        System.out.println("Location: " + location);
        System.out.println("Mentor: " + (mentor == null ? "None assigned" : mentor.name));
        System.out.println("Members: " + members.size());
        for (clubMember m : members) {
            System.out.println(" - " + m.name);
        }
    }
    
    public void addMember(clubMember member) {
        members.add(member);
    }

    public boolean removeMember(int id) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).ID == id) {
                members.remove(i);
                for (int j = 0; j < officers.length; j++) {
                    if (officers[j] != null && officers[j].ID == id) {
                        officers[j] = null;
                    }
                }
                return true;
            }
        }
        return false;
    }
    for (clubOfficer o : club.officers) {
    if (o != null && o.ID == studentId) {
    }
}

    ArrayList<clubActivities> activities = new ArrayList<>();
    ArrayList<ClubMeeting> meetings = new ArrayList<>();
    ArrayList<clubActivities.Feedback> feedback = new ArrayList<>();

    public void addActivity(clubActivities a) { activities.add(a); }
    public void addMeeting(ClubMeeting m) { meetings.add(m); }

    public void viewFeedback() {
        System.out.println("Feedback for " + clubName + ":");
        if (feedback.isEmpty()) {
            System.out.println(" No feedback yet.");
        }
        for (clubActivities.Feedback f : feedback) {
            System.out.println(" - " + f.mentorName + ": " + f.comments
                    + " | Recommendation: " + f.recommendation);
        }
    }

}

class chessClub extends Clubs {
    public chessClub(String schedule, String location){
        super("Chess Club", schedule, location);
    }
}

class esportsClub extends Clubs {
    public esportsClub(String schedule, String location){
        super("Esports Club", schedule, location);
    }
}

class readingClub extends Clubs {
    public readingClub(String schedule, String location, String mentor){
        super("Reading Club", schedule, location);
    }
}

class animeClub extends Clubs {
    public animeClub(String schedule, String location, String mentor){
        super("Anime Club", schedule, location);
    }
}
public clubOfficer[] getOfficers() {
    return officers;
}

class clubActivities {
    String devWorkshops;
    String training;
    String guestLectures;
    String devActivities;
    String studentOrg;

    public clubActivities(String devWorkshops, String training, String guestLectures, String devActivities, String studentOrg) {
        this.devWorkshops = devWorkshops;
        this.training = training;
        this.guestLectures = guestLectures;
        this.devActivities = devActivities;
        this.studentOrg = studentOrg;
    }

    static class Feedback {
        String mentorName;
        String comments;
        String recommendation;

        public Feedback(String mentorName, String comments, String recommendation) {
            this.mentorName = mentorName;
            this.comments = comments;
            this.recommendation = recommendation;
        }
    }

    public void display() {
        System.out.println("  Dev workshops: " + devWorkshops);
        System.out.println("  Training: " + training);
        System.out.println("  Guest lectures: " + guestLectures);
        System.out.println("  Dev activities: " + devActivities);
        System.out.println("  Student org: " + studentOrg);
    }

}
