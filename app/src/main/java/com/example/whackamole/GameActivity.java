package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Hosts the Whack-a-Mole board.
 *
 * <p>The activity itself only collects the nine hole views plus the timer and
 * score labels, hands them to {@link GameLogic} and starts the game. All of the
 * rules live in {@link GameLogic}.</p>
 */
public class GameActivity extends AppCompatActivity {

    // Field name follows the UML class diagram (Appendix D).
    private GameLogic gameLogic;

    // The nine holes, in board order (row by row, left to right).
    private static final int[] HOLE_IDS = {
            R.id.iv_without_mole_01,
            R.id.iv_without_mole_02,
            R.id.iv_without_mole_03,
            R.id.iv_without_mole_04,
            R.id.iv_without_mole_05,
            R.id.iv_without_mole_06,
            R.id.iv_without_mole_07,
            R.id.iv_without_mole_08,
            R.id.iv_without_mole_09
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ArrayList<ImageView> moleViews = new ArrayList<>();
        for (int holeId : HOLE_IDS) {
            moleViews.add(findViewById(holeId));
        }

        TextView scoreText = findViewById(R.id.tv_score_text);
        TextView timerText = findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);
        gameLogic.startGame();
    }

    @Override
    protected void onPause() {
        super.onPause();

        // Leaving the screen (for example with the back button) must not leave the
        // mole loop and the countdown running in the background.
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}
