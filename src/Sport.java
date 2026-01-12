import java.util.Objects;

public class Sport {
    private String name;
    private boolean teamSport;

    public Sport(String name, boolean teamSport) {
        this.name = name;
        this.teamSport = teamSport;
    }

    public String getName() {
        return name;
    }

    public boolean isTeamSport() {
        return teamSport;
    }

    @Override
    public String toString() {
        return name + " (team sport: " + teamSport + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sport)) return false;
        Sport sport = (Sport) o;
        return teamSport == sport.teamSport &&
                Objects.equals(name, sport.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, teamSport);
    }
}
