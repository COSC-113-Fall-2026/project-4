import java.util.ArrayList;
import java.util.HashSet;

public abstract class ClubElection {
    public abstract void castVote(String memberId, String position, String candidateId);
}
class OfficerElection extends ClubElection {
    private Clubs club;
    private ArrayList<Candidate> candidates = new ArrayList<>();
    private HashSet<String> votesCast = new HashSet<>();   // stores "memberId|position"
    private boolean open = false;

    public OfficerElection(Clubs club) {
        this.club = club;
    }

    public void openVoting() {
        open = true;
        System.out.println("Voting is open for " + club.clubName + ".");
    }

    public void closeVoting() {
        open = false;
        System.out.println("Voting is closed for " + club.clubName + ".");
    }

    // Is this person a member of the club?
    private boolean isMember(String memberId) {
        for (clubMember m : club.members) {
            if (String.valueOf(m.ID).equals(memberId)) return true;
        }
        return false;
    }

    private Candidate findCandidate(String candidateId, String position) {
        for (Candidate c : candidates) {
            if (c.memberId.equals(candidateId) && c.position.equalsIgnoreCase(position)) return c;
        }
        return null;
    }

    public void addCandidate(String memberId, String position) {
        if (open) {
            System.out.println("Invalid: candidates cannot be added after voting opens.");
            return;
        }
        if (!isMember(memberId)) {
            System.out.println("Invalid: " + memberId + " is not a member of " + club.clubName + ".");
            return;
        }
        if (position == null || position.trim().isEmpty()) {
            System.out.println("Invalid: position cannot be blank.");
            return;
        }
        if (findCandidate(memberId, position) != null) {
            System.out.println("Invalid: already a candidate for " + position + ".");
            return;
        }
        candidates.add(new Candidate(memberId, position));
    }

    @Override
    public void castVote(String memberId, String position, String candidateId) {
        if (!open) {
            System.out.println("Invalid: voting is not open.");
            return;
        }
        if (!isMember(memberId)) {
            System.out.println("Invalid: " + memberId + " is not a member of " + club.clubName + ".");
            return;
        }
        String key = memberId + "|" + position.toLowerCase();
        if (votesCast.contains(key)) {
            System.out.println("Invalid: " + memberId + " has already voted for " + position + ".");
            return;
        }
        Candidate c = findCandidate(candidateId, position);
        if (c == null) {
            System.out.println("Invalid: " + candidateId + " is not a candidate for " + position + ".");
            return;
        }
        c.votes++;
        votesCast.add(key);
        System.out.println("Vote recorded.");
    }

    public void printResults() {
        System.out.println("===== Results: " + club.clubName + " =====");
        for (Candidate c : candidates) {
            System.out.println(c.position + " | " + c.memberId + " | " + c.votes + " votes");
        }
    }
}
class Candidate {
    String memberId;
    String position;
    int votes = 0;

    public Candidate(String memberId, String position) {
        this.memberId = memberId;
        this.position = position;
    }
}