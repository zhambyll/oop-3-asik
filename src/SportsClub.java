import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SportsClub {
    private String clubName;
    private List<Athlete> athletes = new ArrayList<>();

    public SportsClub(String clubName) {
        this.clubName = clubName;
    }

    public void addAthlete(Athlete athlete) {
        athletes.add(athlete);
    }

    public List<Athlete> filterBySport(String sportName) {
        return athletes.stream()
                .filter(a -> a.getSportName().equalsIgnoreCase(sportName))
                .collect(Collectors.toList());
    }

    public List<Athlete> sortByExperience() {
        return athletes.stream()
                .sorted(Comparator.comparingInt(Athlete::getExperienceYears).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return "SportsClub{" +
                "clubName='" + clubName + '\'' +
                ", athletes=" + athletes +
                '}';
    }
}
