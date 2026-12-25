package com.example.whackamole;

import java.util.ArrayList;

/**
 * The high score table shared by the whole application.
 *
 * <p>This class is a singleton: {@link PlayerActivity} adds a new {@link Player}
 * and {@link LeaderboardActivity} reads the entries back, and both must see the
 * same list, so the instance is created once through {@link #getInstance()}.</p>
 *
 * <p>The table never holds more than {@link #MAX_LEADERBOARD_SIZE} entries and is
 * kept sorted from the highest score to the lowest.</p>
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;

    private static final int MAX_LEADERBOARD_SIZE = 5;

    private final ArrayList<Player> leaderboard;

    /** Private constructor: the table is only reachable through {@link #getInstance()}. */
    private Leaderboard() {
        this.leaderboard = new ArrayList<>();
    }

    /**
     * @return the single {@code Leaderboard} instance, created on first use
     */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a newly completed game to the table, keeping it sorted by score and
     * discarding the lowest entry once more than {@link #MAX_LEADERBOARD_SIZE}
     * players are stored.
     *
     * @param newPlayer the player to add; {@code null} is ignored
     */
    public void updateLeaderboard(Player newPlayer) {
        if (newPlayer == null) {
            return;
        }

        leaderboard.add(newPlayer);

        // Highest score first.
        leaderboard.sort((first, second) ->
                Integer.compare(second.getPlayerScore(), first.getPlayerScore()));

        // Only the top five scores are kept.
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * @return the players currently on the table, highest score first
     */
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
