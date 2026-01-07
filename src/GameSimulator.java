import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class GameSimulator {

    private static final String[] teams =
            {"Red", "Orange", "Yellow", "Green", "Blue", "Indigo", "Violet"};

    private static Team[] standings = new Team[teams.length];

    public static void main(String[] args) throws FileNotFoundException {
        new GameSimulator();
    }

    public GameSimulator() throws FileNotFoundException {
        for (int i = 0; i < teams.length; i++)
            standings[i] = new Team(teams[i]);

        play();
        printStandings();
    }

    public void play() throws FileNotFoundException {
        Scanner s = new Scanner(new File("Scoreboard.txt"));

        while (s.hasNext()) {
            String t1 = s.next();
            String t2 = s.next();

            Scoreboard sb = new Scoreboard(t1, t2);

            while (s.hasNextInt())
                sb.recordPlay(s.nextInt());

            String winner = sb.win();
            for (int i = 0; i < standings.length; i++)
                if (standings[i].toString().equals(winner))
                    standings[i].win();
        }
        s.close();
    }

    public void printStandings() {
        sort();
        for (Team t : standings)
            System.out.println(t + " " + t.getWins());
    }

    public void sort() {
        for (int i = 0; i < standings.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < standings.length; j++)
                if (standings[j].getWins() > standings[max].getWins())
                    max = j;

            if (i != max) {
                Team temp = standings[i];
                standings[i] = standings[max];
                standings[max] = temp;
            }
        }
    }
}
