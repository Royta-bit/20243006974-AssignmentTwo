package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * The menu the application starts on.
 *
 * <p>Two buttons lead to the rest of the app, matching the UML state diagram in
 * Appendix C: "Play Game" opens {@link GameActivity} and "Leaderboard" opens
 * {@link LeaderboardActivity}.</p>
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Handles the "Play Game" button (wired up through {@code android:onClick} in
     * the layout).
     *
     * @param view the button that was clicked
     */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /**
     * Handles the "Leaderboard" button (wired up through {@code android:onClick} in
     * the layout).
     *
     * @param view the button that was clicked
     */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
