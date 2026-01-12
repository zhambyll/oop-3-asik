import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SportsClubDAO {


    public static void addAthlete(Athlete athlete) {
        String sql = """
            INSERT INTO athlete(name, age, sport_name, experience_years)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, athlete.getName());
            ps.setInt(2, athlete.getAge());
            ps.setString(3, athlete.getSportName());
            ps.setInt(4, athlete.getExperienceYears());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static List<Athlete> getAllAthletes() {
        List<Athlete> athletes = new ArrayList<>();
        String sql = "SELECT * FROM athlete";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Athlete athlete = new Athlete(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("sport_name"),
                        rs.getInt("experience_years")
                );
                athletes.add(athlete);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return athletes;
    }


    public static void updateExperience(String name, int newExperience) {
        String sql = """
            UPDATE athlete
            SET experience_years = ?
            WHERE name = ?
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newExperience);
            ps.setString(2, name);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void deleteAthlete(String name) {
        String sql = "DELETE FROM athlete WHERE name = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
