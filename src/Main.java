public class Main {
    public static void main(String[] args) {
        Scoreboard game = new Scoreboard("Red", "Blue");
        System.out.println(game.getScore());

        game.recordPlay(1);
        System.out.println(game.getScore());

        game.recordPlay(0);
        System.out.println(game.getScore());

        game.recordPlay(3);
        System.out.println(game.getScore());
    }
}
