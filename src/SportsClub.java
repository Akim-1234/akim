import java.util.ArrayList;
import java.util.List;

public class SportsClub {
    private String clubName;
    private List<Athlete> athletes = new ArrayList<>();

    public SportsClub(String clubName) {
        this.clubName = clubName;
    }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public List<Athlete> getAthletes() { return athletes; }
    public void setAthletes(List<Athlete> athletes) { this.athletes = athletes; }

    public void addAthlete(Athlete athlete) {
        athletes.add(athlete);
    }

    public void showAthletes() {
        System.out.println("Club: " + clubName);
        for (Athlete athlete : athletes) {
            System.out.println(athlete);
        }
    }
}