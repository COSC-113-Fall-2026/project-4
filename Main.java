import java.util.HashMap;
import java.util.Scanner;

public class Main {

    // One election per club, so votes are kept between menu choices
    static HashMap<Clubs, OfficerElection> elections = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {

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
        //testMeetings();
        //testSystemAdmin();
        //testOfficer();
        //testMentor();
        //testElection();

        runMenu(admin);
    }

    // ===================== MENU =====================

    static void runMenu(systemAdmin admin) {
        Scanner in = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Join a club");
            System.out.println("2. Add faculty");
            System.out.println("3. Remove a member");
            System.out.println("4. Exit");
            System.out.println("5. Vote for club president");
            System.out.print("Choose an option: ");

            String choice = in.nextLine().trim();

            switch (choice) {
                case "1":
                    joinClub(admin, in);
                    break;
                case "2":
                    addFaculty(admin, in);
                    break;
                case "3":
                    removeMember(admin, in);
                    break;
                case "4":
                    running = false;
                    System.out.println("See you soon.");
                    break;
                case "5":
                    voteForPresident(admin, in);
                    break;
                default:
                    System.out.println("Invalid option. Enter 1, 2, 3, 4, or 5.");
            }
        }
    }

    static void joinClub(systemAdmin admin, Scanner in) {
        int studentId = readInt(in, "Enter student ID: ");
        clubMember student = admin.findStudent(studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter club name: ");
        Clubs club = findClub(admin, in.nextLine().trim());
        if (club == null) {
            System.out.println("Club not found.");
            return;
        }

        for (clubMember m : club.members) {
            if (m.ID == studentId) {
                System.out.println(student.name + " is already in " + club.clubName + ".");
                return;
            }
        }

        club.addMember(student);
        System.out.println("Club joined.");
    }

    static void addFaculty(systemAdmin admin, Scanner in) {
        int id = readInt(in, "Enter faculty ID: ");
        if (admin.findFaculty(id) != null) {
            System.out.println("A faculty member with that ID already exists.");
            return;
        }

        System.out.print("Enter faculty name: ");
        String name = in.nextLine().trim();
        System.out.print("Enter department: ");
        String department = in.nextLine().trim();

        if (name.isEmpty() || department.isEmpty()) {
            System.out.println("Name and department cannot be blank.");
            return;
        }

        admin.addFaculty(new facultyMentor(name, department, id));
        System.out.println("Faculty added.");
    }

    static void removeMember(systemAdmin admin, Scanner in) {
        System.out.print("Enter club name: ");
        Clubs club = findClub(admin, in.nextLine().trim());
        if (club == null) {
            System.out.println("Club not found.");
            return;
        }

        int studentId = readInt(in, "Enter student ID to remove: ");
        if (club.removeMember(studentId)) {
            System.out.println("Student " + studentId + " removed.");
        } else {
            System.out.println("No member with that ID in " + club.clubName + ".");
        }
    }

    static void voteForPresident(systemAdmin admin, Scanner in) {
        System.out.print("Enter club name: ");
        Clubs club = findClub(admin, in.nextLine().trim());
        if (club == null) {
            System.out.println("Club not found.");
            return;
        }

        // Create the club's election the first time someone votes
        OfficerElection election = elections.get(club);
        if (election == null) {
            election = new OfficerElection(club);
            for (clubMember m : club.members) {
                election.addCandidate(String.valueOf(m.ID), "President");
            }
            election.openVoting();
            elections.put(club, election);
        }

int voterId = readInt(in, "Enter your student ID: ");
        int candidateId = readInt(in, "Enter the ID of the student you are voting for: ");
        System.out.print("Enter that student's name: ");
        String candidateName = in.nextLine().trim();

        clubMember candidate = admin.findStudent(candidateId);
        if (candidate == null || !candidate.name.equalsIgnoreCase(candidateName)) {
            System.out.println("That ID and name do not match a student.");
            return;
        }

        election.castVote(String.valueOf(voterId), "President", String.valueOf(candidateId));
    }

    // Finds a club by name, ignoring upper/lower case
    static Clubs findClub(systemAdmin admin, String name) {
        for (Clubs c : admin.clubs) {
            if (c.clubName.equalsIgnoreCase(name)) return c;
        }
        return null;
    }

    // Keeps asking until the user types a whole number
    static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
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
}
