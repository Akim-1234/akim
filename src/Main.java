public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", "Team", 90);
        Sport boxing = new Sport("Boxing", "Individual", 36);

        Athlete akim = new Athlete("Akim", 18, football);
        Athlete dias = new Athlete("Dias", 20, boxing);

        SportsClub club = new SportsClub("Astana Club");
        club.addAthlete(akim);
        club.addAthlete(dias);
        club.showAthletes();

        // сравнение объектов
        if (akim.isOlderThan(dias)) {
            System.out.println(akim.getName() + " is older than " + dias.getName());
        } else if (dias.isOlderThan(akim)) {
            System.out.println(dias.getName() + " is older than " + akim.getName());
        } else {
            System.out.println("They are the same age");
        }

        if (football.getDuration() > boxing.getDuration()) {
            System.out.println("Football lasts longer than boxing");
        }
    }
}