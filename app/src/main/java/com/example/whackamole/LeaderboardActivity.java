package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Shows the five best scores stored in {@link Leaderboard}.
 *
 * <p>The layout contains five identical rows with ids numbered 1 to 5; this
 * activity fills them in order, leaving the unused rows empty when fewer than
 * five games have been played.</p>
 */
public class LeaderboardActivity extends AppCompatActivity {

    /** Number of score rows defined in the layout. */
    private static final int ROW_COUNT = 5;

    private static final int[] AVATAR_IDS = {
            R.id.iv_leaderboard_avatar1,
            R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3,
            R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };

    private static final int[] NAME_IDS = {
            R.id.tv_leaderboard_name1,
            R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3,
            R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };

    private static final int[] SCORE_IDS = {
            R.id.tv_leaderboard_score1,
            R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3,
            R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        displayScores();
    }

    /**
     * Copies the players held by the {@link Leaderboard} singleton into the five
     * rows of the layout.
     */
    private void displayScores() {
        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int row = 0; row < ROW_COUNT; row++) {
            ImageView avatar = findViewById(AVATAR_IDS[row]);
            TextView name = findViewById(NAME_IDS[row]);
            TextView score = findViewById(SCORE_IDS[row]);

            if (row < players.size()) {
                Player player = players.get(row);
                avatar.setImageDrawable(player.getPlayerAvatar());
                name.setText(getString(R.string.leaderboard_row_name, player.getPlayerName()));
                score.setText(String.valueOf(player.getPlayerScore()));
            } else {
                // No score for this row yet.
                avatar.setImageDrawable(null);
                name.setText("");
                score.setText("");
            }
        }
    }
}
