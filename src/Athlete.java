import java.util.Objects;

public class Athlete extends Person {
    private String sportName;
    private int experienceYears;

    public Athlete(String name, int age, String sportName, int experienceYears) {
        super(name, age);
        this.sportName = sportName;
        this.experienceYears = experienceYears;
    }

    public String getSportName() {
        return sportName;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", sport=" + sportName +
                ", experience=" + experienceYears + " years";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Athlete athlete = (Athlete) o;
        return experienceYears == athlete.experienceYears &&
                Objects.equals(sportName, athlete.sportName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), sportName, experienceYears);
    }
}
