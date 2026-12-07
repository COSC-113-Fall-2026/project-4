import java.util.ArrayList;
import java.util.Arrays;

public abstract class ClubMeeting {
    public String location;
    String meetingName;
    String date;
    ArrayList<clubMember> attendees = new ArrayList<>();
    ArrayList<String> agenda = new ArrayList<>();
    ArrayList<String> discussionSummaries = new ArrayList<>();
    ArrayList<String> decisions = new ArrayList<>();
    ArrayList<String> actionItems = new ArrayList<>();

    public ClubMeeting(String meetingName, String date) {
        this(meetingName, date, "TBA");
    }

    public ClubMeeting(String meetingName, String date, String tba) {
    }
    public static class generalMeeting extends ClubMeeting {
        public generalMeeting(String meetingName, String date, String location) {
            super(meetingName, date, location);
        }

        public generalMeeting(String meetingName, String date) {
            super(meetingName, date);
        }
    }


    public void recordAttendance(clubMember member) {
        if (member == null) {
            System.out.println("Invalid: no member was provided.");
        } else if (attendees.contains(member)) {
            System.out.println(member.name + " is already recorded.");
        } else {
            attendees.add(member);
        }
    }

    public void printAttendance() {
        System.out.println("Attendance for " + meetingName + " (" + date + "):");
        for (clubMember m : attendees) {
            System.out.println(" - " + m.name + " (ID " + m.ID + ")");
        }
        System.out.println("Total: " + attendees.size());
    }
    public void printAgenda() {
        System.out.println("Agenda for " + meetingName + ":");
        if (agenda.isEmpty()) {
            System.out.println(" No agenda items.");
        }
        for (int i = 0; i < agenda.size(); i++) {
            System.out.println(" " + (i + 1) + ". " + agenda.get(i));
        }
    }
    private void printList(String title, ArrayList<String> items) {
        System.out.println(title);
        if (items.isEmpty()) {
            System.out.println(" None recorded.");
        }
        for (String item : items) {
            System.out.println(" - " + item);
        }
    }
    public void generateReport() {
        System.out.println("===== Meeting Report: " + meetingName + " =====");
        System.out.println("Date: " + date);
        String location = "";
        System.out.println("Location: " + location);
        System.out.println("Attendance (" + attendees.size() + "):");
        for (clubMember m : attendees) {
            System.out.println(" - " + m.name + " (ID " + m.ID + ")");
        }
        printList("Discussion summaries:", discussionSummaries);
        printList("Decisions made:", decisions);
        printList("Action items:", actionItems);
    }
}


class clubMember {
    String name;
    String year;
    String club;
    int ID;

    public clubMember(String name, String year,String club, int ID){
        this.name=name;
        this.year=year;
        this.club=club;
        this.ID=ID;
    }

}

class clubOfficer extends clubMember{
    String position;

    public clubOfficer(String name, String year, String club, int ID, String position) {
        super(name, year, club, ID);
        this.position = position;

    }

    private boolean isOfficerOf(Clubs club) {
        if (club == null || !Boolean.parseBoolean(Arrays.toString(club.officers))) {
            System.out.println("Invalid: you are not an officer of "
                    + (club == null ? "that club" : club.clubName) + ".");
            return false;
        }
        return true;
    }

    private boolean ownsMeeting(Clubs club, ClubMeeting meeting) {
        if (meeting == null || !club.meetings.contains(meeting)) {
            System.out.println("Invalid: that meeting does not belong to " + club.clubName + ".");
            return true;
        }
        return false;
    }


    public void addMember(Clubs club, clubMember member) {
        if (!isOfficerOf(club)) return;
        if (member == null) {
            System.out.println("Invalid: no member was provided.");
            return;
        }
        for (clubMember m : club.members) {
            if (m.ID == member.ID) {
                System.out.println("Invalid: ID " + member.ID + " is already in " + club.clubName + ".");
                return;
            }
        }
        club.addMember(member);
        System.out.println("Added " + member.name + " to " + club.clubName + ".");
    }


    public void removeMember(Clubs club, int memberId) {
        if (!isOfficerOf(club)) return;
        if (club.removeMember(memberId)) {
            System.out.println("Removed member " + memberId + " from " + club.clubName + ".");
        } else {
            System.out.println("Invalid: no member with ID " + memberId + " in " + club.clubName + ".");
        }
    }


    public ClubMeeting scheduleMeeting(Clubs club, String meetingName, String date, String location) {
        if (!isOfficerOf(club)) return null;
        if (meetingName == null || meetingName.trim().isEmpty()
                || location == null || location.trim().isEmpty()) {
            System.out.println("Invalid: meeting name and location cannot be blank.");
            return null;
        }
        if (date == null || !date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            System.out.println("Invalid date: use the format YYYY-MM-DD.");
            return null;
        }
        for (ClubMeeting m : club.meetings) {
            if (m.date.equals(date) && m.location.equalsIgnoreCase(location)) {
                System.out.println("Invalid: " + location + " is already booked on " + date + ".");
                return null;
            }
        }
        meeting.generalMeeting meeting = new meeting.generalMeeting(meetingName, date, location);
        club.addMeeting(meeting);
        System.out.println("Scheduled " + meetingName + " on " + date + " at " + location + ".");
        return meeting;
    }


    public void addAgendaItem(Clubs club, ClubMeeting meeting, String item) {
        if (!isOfficerOf(club) || ownsMeeting(club, meeting)) return;
        if (item == null || item.trim().isEmpty()) {
            System.out.println("Invalid: agenda item cannot be blank.");
            return;
        }
        meeting.agenda.add(item);
    }


    public void recordAttendance(Clubs club, ClubMeeting meeting, int memberId) {
        if (!isOfficerOf(club) || ownsMeeting(club, meeting)) return;
        for (clubMember m : club.members) {
            if (m.ID == memberId) {
                meeting.recordAttendance(m);
                return;
            }
        }
        System.out.println("Invalid: no member with ID " + memberId + " in " + club.clubName + ".");
    }


    public void addDiscussionSummary(Clubs club, ClubMeeting meeting, String text) {
        if (!isOfficerOf(club) || ownsMeeting(club, meeting)) return;
        if (text == null || text.trim().isEmpty()) {
            System.out.println("Invalid: summary cannot be blank.");
            return;
        }
        meeting.discussionSummaries.add(text);
    }

    public void addDecision(Clubs club, ClubMeeting meeting, String text) {
        if (!isOfficerOf(club) || ownsMeeting(club, meeting)) return;
        if (text == null || text.trim().isEmpty()) {
            System.out.println("Invalid: decision cannot be blank.");
            return;
        }
        meeting.decisions.add(text);
    }

    public void addActionItem(Clubs club, ClubMeeting meeting, String text) {
        if (!isOfficerOf(club) || ownsMeeting(club, meeting)) return;
        if (text == null || text.trim().isEmpty()) {
            System.out.println("Invalid: action item cannot be blank.");
            return;
        }
        meeting.actionItems.add(text);
    }


    public void generateReport(Clubs club, ClubMeeting meeting) {
        if (!isOfficerOf(club) || ownsMeeting(club, meeting)) return;
        meeting.generateReport();
    }
}
class facultyMentor {
    String name;
    String department;
    int ID;
    ArrayList<Clubs> clubsMentored = new ArrayList<>();

    public facultyMentor(String name, String department, int ID){
        this.name=name;
        this.department=department;
        this.ID=ID;
    }

    private boolean isMentorOf(Clubs club) {
        if (club == null || !clubsMentored.contains(club)) {
            System.out.println("Invalid: you are not the mentor of "
                    + (club == null ? "that club" : club.clubName) + ".");
            return true;
        }
        return false;
    }

    public void viewAssignedClubs() {
        System.out.println("Assigned clubs for " + name + ":");
        if (clubsMentored.isEmpty()) {
            System.out.println(" No clubs assigned.");
        }
        for (Clubs c : clubsMentored) {
            System.out.println(" - " + c.clubName + " | " + c.schedule + " | " + c.location);
        }
    }

    public void reviewClub(Clubs club) {
        if (isMentorOf(club)) return;
        System.out.println("Review of " + club.clubName);
        System.out.println("Regular schedule: " + club.schedule + " at " + club.location);
        System.out.println("Activities:");
        for (clubActivities a : club.activities) {
            a.display();
        }
        System.out.println("Meetings:");
        for (ClubMeeting m : club.meetings) {
            System.out.println(" - " + m.meetingName + " (" + m.date + ")");
        }
    }

    public void viewMeetingReports(Clubs club) {
        if (isMentorOf(club)) return;
        System.out.println("Meeting reports for " + club.clubName + ":");
        if (club.meetings.isEmpty()) {
            System.out.println(" No meetings recorded.");
        }
        for (ClubMeeting m : club.meetings) {
            m.printAttendance();
        }
    }

    public void provideFeedback(Clubs club, String comments, String recommendation) {
        if (isMentorOf(club)) return;
        if (comments == null || comments.trim().isEmpty()) {
            System.out.println("Invalid: feedback cannot be blank.");
            return;
        }
        club.feedback.add(new clubActivities.Feedback(name, comments, recommendation));
        System.out.println("Feedback saved.");
    }
}

abstract class meeting {
    String meetingName;
    String date;
    ArrayList<clubMember> attendees = new ArrayList<>();

    public meeting(String meetingName, String date) {
        this.meetingName = meetingName;
        this.date = date;
    }

    public void recordAttendance(clubMember member) {
        if (attendees.contains(member)) {
            System.out.println(member.name + " is already recorded.");
        } else {
            attendees.add(member);
        }
    }
    public void printAttendance(){
        System.out.println("Attendance for " + meetingName + " (" + date + "):");
        for (clubMember m : attendees) {
            System.out.println(" - " + m.name + " (ID " + m.ID + ")");
        }
        System.out.println("Total: " + attendees.size());
    }
    static class generalMeeting extends ClubMeeting {
        public generalMeeting(String meetingName, String date, String location){
            super(meetingName, date, location);
        }
    }
}