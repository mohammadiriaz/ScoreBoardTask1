public class Scoreboard {
    private String teamOne;
    private String teamTwo;
    private int scoreOne;
    private int scoreTwo;
    private String activeTeam;

    public Scoreboard(String one, String two) {
        teamOne = one;
        teamTwo = two;
        activeTeam = teamOne;
    }

    public String getScore() {
        return scoreOne + "-" + scoreTwo + "-" + activeTeam;
    }

    public void recordPlay(int score) {
        if (score == 0) {
            if (activeTeam.equals(teamOne))
                activeTeam = teamTwo;
            else
                activeTeam = teamOne;
        } else {
            if (activeTeam.equals(teamOne))
                scoreOne += score;
            else
                scoreTwo += score;
        }
    }

    public String win() {
        if (scoreOne > scoreTwo) return teamOne;
        if (scoreTwo > scoreOne) return teamTwo;
        return "DRAW";
    }
}
