import java.util.scanner;
public class Main {

     public static void main(String[] args) throws InterruptedException {

          //declare variables
          Scanner scanner = new scanner(System.in);
          double balance;
          boolean isRunning = true;
          int choice;

          System.out.println("******************");
          System.out.println("University Clubs");
          System.out.println("1. 
          
          
          //display menu
          
          //get and process user choice

        // Create system administrator
        systemAdmin admin = new systemAdmin("Admin", "All Clubs", 1001);

        // Load students from file
        loadStudents(admin, "students.txt");

        // Create faculty mentors
        facultyMentor mentor1 = new facultyMentor("Mr. Smith", "Mathematics", 3001);

        facultyMentor mentor2 = new facultyMentor("Mrs. Johnson", "Computer Science", 3002);

        admin.addFaculty(mentor1);
        admin.addFaculty(mentor2);

        // Create clubs
        Clubs chess = new Clubs("Chess Club", "Monday 3:00 PM", "Room 101");

        Clubs esports = new Clubs("Esports Club", "Wednesday 4:00 PM", "Computer Lab");

        // Register clubs
        admin.createClub(chess);
        admin.createClub(esports);

        // Find students loaded from file
        clubMember student1 = admin.findStudent(2001);
        clubMember student2 = admin.findStudent(2002);
        clubMember student3 = admin.findStudent(2003);

        // Add students to clubs
        if (student1 != null) chess.addMember(student1);
        if (student2 != null) chess.addMember(student2);
        if (student3 != null) esports.addMember(student3);

        // Assign mentors
        admin.assignMentor(chess, 3001);
        admin.assignMentor(esports, 3002);

        // Assign officers
        if (student1 != null) {
            admin.assignOfficer(chess, 2001, "President");
        }

        if (student2 != null) {
            admin.assignOfficer(chess, 2002, "Vice President");
        }

        // Display clubs
        System.out.println("\n===== ALL CLUBS =====");
        admin.viewClubs();

        // Display faculty
        System.out.println("\n===== FACULTY =====");
        admin.viewFaculty();

        // Display students
        System.out.println("\n===== STUDENTS =====");

        for (clubMember s : admin.students) {
            System.out.println(s.name + " | " + s.year + " | " + s.ID);
        }
        //testClubs();
        testMeetings();
        //testSystemAdmin();
        //testOfficer();
        testMentor();
        testElection();
    }
    static void testMeetings() {
        System.out.println("\n##### Meetings #####");
        ClubMeeting.generalMeeting meeting = new ClubMeeting.generalMeeting("Weekly Meeting", "2026-12-07", "Student Center 210");
        clubMember ana = new clubMember("Ana", "Sophomore", "Chess Club", 101);

        meeting.agenda.add("Review tournament schedule");
        meeting.printAgenda();
        meeting.recordAttendance(ana);
        meeting.recordAttendance(ana);      // duplicate message
        meeting.recordAttendance(null);     // invalid message
        meeting.discussionSummaries.add("Reviewed the schedule.");
        meeting.decisions.add("Hold a beginner night.");
        meeting.actionItems.add("Ana: book the room.");
        meeting.generateReport();
    }
    static void testOfficer() throws InterruptedException {
        System.out.println("\n##### Officer #####");
        systemAdmin admin = new systemAdmin("Admin", "All Clubs", 1);
        chessClub chess = new chessClub("Tuesdays 4pm", "Room 204");
        admin.createClub(chess);
        admin.addStudent(new clubMember("Ana", "Sophomore", "Chess Club", 101));
        chess.addMember(admin.findStudent(101));
        admin.assignOfficer(chess, 101, "President");
        clubOfficer ana = chess.getOfficers()[0];

        ana.addMember(chess, new clubMember("Ben", "Junior", "Chess Club", 102));
        ClubMeeting m = ana.scheduleMeeting(chess, "Weekly Meeting", "2026-12-07", "Student Center 210");
        ana.addAgendaItem(chess, m, "Plan beginner night");
        ana.recordAttendance(chess, m, 101);
        ana.recordAttendance(chess, m, 102);
        ana.addDiscussionSummary(chess, m, "Discussed beginner night.");
        ana.addDecision(chess, m, "Hold it on Jan 14.");
        ana.addActionItem(chess, m, "Ben: book the room.");
        ana.generateReport(chess, m);
    }
    static void testMentor() {
        System.out.println("\n##### Mentor #####");
        systemAdmin admin = new systemAdmin("Admin", "All Clubs", 1);
        chessClub chess = new chessClub("Tuesdays 4pm", "Room 204");
        esportsClub esports = new esportsClub("Fridays 3pm", "Lab 110");
        admin.createClub(chess);
        admin.createClub(esports);

        facultyMentor smith = new facultyMentor("Dr. Smith", "Computer Science", 501);
        admin.addFaculty(smith);
        admin.assignMentor(chess, 501);

        ClubMeeting.generalMeeting meeting = new ClubMeeting.generalMeeting("Weekly Meeting", "2026-12-07", "Room 204");
        meeting.recordAttendance(new clubMember("Ana", "Sophomore", "Chess Club", 101));
        chess.addMeeting(meeting);

        smith.viewAssignedClubs();
        smith.reviewClub(chess);
        smith.viewMeetingReports(chess);
        smith.provideFeedback(chess, "Good turnout.", "Add a beginner session.");
        chess.viewFeedback();
        smith.reviewClub(esports);          // invalid: not assigned
    }

    public static void loadStudents(systemAdmin admin, String filename) {

        FileInput file = new FileInput(filename);

        String[] names = file.Members();
        String[] years = file.Years();
        String[] IDs = file.IDs();

        for (int i = 0; i < names.length; i++) {
            try {
                int studentID = Integer.parseInt(IDs[i]);
                clubMember student = new clubMember(names[i], years[i], "Unassigned", studentID);

                admin.addStudent(student);

                System.out.println("Loaded student: " + student.name + " | " + student.year + " | " + student.ID);

            } catch (NumberFormatException e) {
                System.out.println("Invalid student ID: " + IDs[i]);
            }
        }
    }
    static void testClubs() {
        System.out.println("\n##### Clubs #####");
        chessClub chess = new chessClub("Tuesdays 4pm", "Room 204");
        chess.addMember(new clubMember("Ana", "Sophomore", "Chess Club", 101));
        chess.addMember(new clubMember("Ben", "Junior", "Chess Club", 102));
        chess.removeMember(102);
        chess.addActivity(new clubActivities("Intro to openings", "Tournament prep",
                "Guest talk", "Puzzle night", "Campus Chess Org"));
        chess.clubInfo();
    }
    static void testSystemAdmin() throws InterruptedException {
        System.out.println("\n##### System Admin #####");
        systemAdmin admin = new systemAdmin("Admin", "All Clubs", 1);
        chessClub chess = new chessClub("Tuesdays 4pm", "Room 204");
        esportsClub esports = new esportsClub("Fridays 3pm", "Lab 110");
        admin.createClub(chess);
        admin.createClub(esports);

        admin.addStudent(new clubMember("Ana", "Sophomore", "Chess Club", 101));
        chess.addMember(admin.findStudent(101));
        admin.assignOfficer(chess, 101, "President");

        admin.addFaculty(new facultyMentor("Dr. Smith", "Computer Science", 501));
        admin.assignMentor(chess, 501);
        admin.assignMentor(esports, 501);   // same mentor, two clubs

        admin.viewClubs();
        admin.viewFaculty();
    }
    static void testElection() {
        System.out.println("\n##### Election #####");
        chessClub chess = new chessClub("Tuesdays 4pm", "Room 204");
        chess.addMember(new clubMember("Ana", "Sophomore", "Chess Club", 101));
        chess.addMember(new clubMember("Ben", "Junior", "Chess Club", 102));
        chess.addMember(new clubMember("Cy", "Freshman", "Chess Club", 103));

        OfficerElection election = new OfficerElection(chess);
        election.addCandidate("101", "President");
        election.addCandidate("102", "President");
        election.addCandidate("999", "President");      // invalid

        election.openVoting();
        election.castVote("101", "President", "102");
        election.castVote("102", "President", "102");
        election.castVote("103", "President", "101");
        election.castVote("103", "President", "101");   // invalid: already voted
        election.closeVoting();
        election.printResults();
    }
}
