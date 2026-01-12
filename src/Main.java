public class Main {
    public static void main(String[] args) {

        SportsClub club = new SportsClub("Champion Club");

        Athlete a1 = new Athlete("Beknur", 20, "Boxing", 5);
        Athlete a2 = new Athlete("Syzdyk", 22, "Football", 3);
        Athlete a3 = new Athlete("Zhambyl", 21, "Football", 6);

        club.addAthlete(a1);
        club.addAthlete(a2);
        club.addAthlete(a3);

        System.out.println("All athletes:");
        System.out.println(club);

        System.out.println("\nFootball athletes:");
        club.filterBySport("Football").forEach(System.out::println);

        System.out.println("\nSorted by experience:");
        club.sortByExperience().forEach(System.out::println);

        SportsClubDAO.addAthlete(a1);
        SportsClubDAO.addAthlete(a2);
        SportsClubDAO.addAthlete(a3);

        System.out.println("Athletes from database:");
        SportsClubDAO.getAllAthletes().forEach(System.out::println);

        SportsClubDAO.updateExperience("Syzdyk", 4);
        SportsClubDAO.deleteAthlete("Beknur");
    }
}

