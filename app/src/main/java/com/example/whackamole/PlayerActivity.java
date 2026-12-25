package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Asks the player for a name and an avatar colour once a game has finished, then
 * adds the result to the {@link Leaderboard} and shows it.
 *
 * <p>The score reaching this screen is passed from {@link GameLogic} as an intent
 * extra, see {@link #EXTRA_SCORE}.</p>
 */
public class PlayerActivity extends AppCompatActivity {

    /** Key used to pass the score from the game screen to this activity. */
    public static final String EXTRA_SCORE = "com.example.whackamole.extra.SCORE";

    // Field names follow the UML class diagram (Appendix D).
    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;

    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        leaderboardInstance = Leaderboard.getInstance();

        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_label, finalScore));
    }

    /**
     * Handles the Submit button (wired up through {@code android:onClick} in the
     * layout). The player is only added to the leaderboard when both a name and an
     * avatar colour have been chosen.
     *
     * @param view the button that was clicked
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, R.string.error_name_required, Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedAvatar = rg_avatar.getCheckedRadioButtonId();
        if (selectedAvatar == View.NO_ID) {
            Toast.makeText(this, R.string.error_avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        Drawable avatar = ContextCompat.getDrawable(this, avatarResource(selectedAvatar));
        leaderboardInstance.updateLeaderboard(new Player(playerName, avatar, finalScore));

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }

    /**
     * Maps the selected radio button to the matching mole image, which doubles as
     * the player's avatar on the leaderboard.
     *
     * @param radioButtonId the id of the checked {@code RadioButton}
     * @return the drawable resource for that colour
     */
    private int avatarResource(int radioButtonId) {
        if (radioButtonId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (radioButtonId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (radioButtonId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (radioButtonId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        } else if (radioButtonId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        // "Grey" is the first option, so it is used as the default too.
        return R.drawable.img_grey_mole;
    }
}
