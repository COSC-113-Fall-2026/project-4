import java.util.ArrayList;

public class systemAdmin {
    int ID;
    String name;
    String club;

    ArrayList<Clubs> clubs = new ArrayList<>();
    ArrayList<clubMember> students = new ArrayList<>();
    ArrayList<facultyMentor> faculty = new ArrayList<>();

    public systemAdmin(String name, String club, int ID) {
        this.ID = ID;
        this.name = name;
        this.club = club;
    }

    public void createClub(Clubs newClub) {
        clubs.add(newClub);
    }

    public void viewClubs() {
        for (Clubs c : clubs) {
            c.clubInfo();
            System.out.println();
        }
    }

    public void addFaculty(facultyMentor f) {
        faculty.add(f);
    }

    public facultyMentor findFaculty(int id) {
        for (facultyMentor f : faculty) {
            if (f.ID == id) return f;
        }
        return null;
    }

    public void viewFaculty() {
        for (facultyMentor f : faculty) {
            System.out.println(f.ID + " | " + f.name + " | " + f.department
                    + " | Clubs mentored: " + f.clubsMentored.size());
        }
    }

    public void updateFaculty(int id, String newName, String newDepartment) {
        facultyMentor f = findFaculty(id);
        if (f == null) {
            System.out.println("Faculty member not found.");
            return;
        }
        f.name = newName;
        f.department = newDepartment;
    }

    public void assignOfficer(Clubs club, int studentId, String position) throws InterruptedException {
        clubMember m = findStudent(studentId);
        if (m == null) {
            System.out.println("Student not found.");
            return;
        }
        for (clubOfficer o : club.officers) {
        if (o != null && o.ID == studentId) {
            System.out.println(m.name + " is already an officer.");
            return;
        }
    } clubOfficer newOfficer = new clubOfficer(m.name, m.year, club.clubName, m.ID, position);
    club.members.remove(m);      // replace the plain member with the officer
    club.addMember(newOfficer);
    
        for (int i = 0; i < club.officers.length; i++) {
        if (club.officers[i] == null) {
            club.officers[i] = newOfficer;
            break;
        }
    }
}

    clubMember findStudent(int studentId) {
    for (clubMember s : students) {
        if (s.ID == studentId) return s;
    }
    return null;
}

    public void assignMentor(Clubs club, int facultyId) {
        facultyMentor f = findFaculty(facultyId);
        if (f == null) {
            System.out.println("Faculty member not found.");
            return;
        }
        if (club.mentor != null) {
            club.mentor.clubsMentored.remove(club);
        }
        club.mentor = f;
        if (!f.clubsMentored.contains(club)) {
            f.clubsMentored.add(club);
        }
    }

    public void addStudent(clubMember student) {
    
    students.add(student);
}
}
