package com.example.whackamole;

import android.graphics.drawable.Drawable;

/**
 * One entry on the leaderboard.
 *
 * <p>A player is created on the {@link PlayerActivity} screen once the game has
 * finished. It stores the name the user typed, the avatar colour they selected
 * and the score they reached during the 30 second game.</p>
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    /**
     * @param name   the name entered by the player
     * @param avatar the mole image that matches the selected avatar colour
     * @param score  the score reached when the game ended
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
