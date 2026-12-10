package hexlet.code.games;

public interface Game {
    String getDescription();

    Round generateRound();
}
