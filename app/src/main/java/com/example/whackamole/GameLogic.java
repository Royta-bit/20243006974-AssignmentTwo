package com.example.whackamole;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * The rules of Whack-a-Mole.
 *
 * <p>The activity only builds the board and hands it over; everything that
 * happens during a game is driven from here:</p>
 * <ul>
 *     <li>a {@link Handler} pops a random mole up every {@link #MOLE_DISPLAY_TIME}
 *     milliseconds (a {@code Handler} is used instead of a sleeping thread so the
 *     main thread is never blocked);</li>
 *     <li>a {@link CountDownTimer} runs the game for {@link #GAME_DURATION}
 *     milliseconds and updates the timer text once a second;</li>
 *     <li>tapping a visible mole scores a point;</li>
 *     <li>when the countdown finishes the score is handed to
 *     {@link PlayerActivity} so the player can submit their name.</li>
 * </ul>
 */
public class GameLogic {

    /** How long a mole stays up before it goes back down (milliseconds). */
    private static final long MOLE_DISPLAY_TIME = 1000;

    /** How long a game lasts (milliseconds). */
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private final Random random;
    private final ArrayList<Mole> moles;

    private final TextView scoreTextView;
    private final TextView timerTextView;

    private boolean isGameRunning;
    private final Context context;

    /**
     * Builds the game board and wires every hole up to a {@link Mole}.
     *
     * @param context      the activity running the game, used for resources and navigation
     * @param moleViews    the nine hole views, in board order (0 to 8)
     * @param scoreText    the label that shows the current score
     * @param timerText    the label that shows the seconds remaining
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.random = new Random();
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.currentMoleIndex = -1;
        this.timeRemaining = (int) (GAME_DURATION / 1000);

        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);

            // Tapping a hole checks with the game rules whether a mole was there.
            mole.getImageView().setOnClickListener(view -> onMoleTapped(mole));
        }
    }

    /**
     * Starts a fresh game: resets the score, starts the countdown and the mole loop.
     */
    public void startGame() {
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        isGameRunning = true;

        updateScoreText();
        timerTextView.setText(context.getString(R.string.timer_label, timeRemaining));

        startTimer();
        startMoleLoop();
    }

    /**
     * Runs the 30 second countdown, updating the timer label once per second.
     * When it finishes the score is passed to {@link PlayerActivity}.
     */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText(context.getString(R.string.timer_label, timeRemaining));
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.timer_label, 0));
                isGameRunning = false;
                stopMoleLoop();
                hideMole();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_SCORE, currentScore);
                context.startActivity(intent);
            }
        }.start();
    }

    /**
     * Stops the current game, for example when the player leaves the screen with
     * the back button, so no timers or callbacks keep running in the background.
     */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();

        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        hideMole();
    }

    /**
     * Posts the repeating task that hides the old mole and shows a new one.
     */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }

                // Pick the next hole before hiding the old one, so the new mole never
                // appears in the same hole twice in a row.
                int nextIndex = nextMoleIndex();
                hideMole();
                showMole(nextIndex);

                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };

        moleHandler.postDelayed(moleRunnable, MOLE_DISPLAY_TIME);
    }

    /**
     * Cancels the repeating mole task. Safe to call when the loop is not running.
     */
    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
            moleRunnable = null;
        }
    }

    /**
     * Shows the mole in the given hole and draws it as a mole rather than an empty hole.
     *
     * @param index the hole to use, 0 to 8
     */
    private void showMole(int index) {
        if (index < 0 || index >= moles.size()) {
            return;
        }

        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
        currentMoleIndex = index;
    }

    /**
     * Hides whichever mole is currently showing and redraws the hole as empty.
     */
    private void hideMole() {
        if (currentMoleIndex < 0 || currentMoleIndex >= moles.size()) {
            currentMoleIndex = -1;
            return;
        }

        Mole mole = moles.get(currentMoleIndex);
        mole.setVisible(false);
        mole.getImageView().setImageResource(R.drawable.img_without_mole);
        currentMoleIndex = -1;
    }

    /**
     * Refreshes the score label after a mole has been whacked.
     */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_label, currentScore));
    }

    /**
     * Called when a hole is tapped. A point is only scored if a mole was showing.
     *
     * @param mole the hole that was tapped
     */
    private void onMoleTapped(Mole mole) {
        if (!isGameRunning || !mole.isVisible()) {
            return;
        }

        currentScore++;
        updateScoreText();

        // The whacked mole goes back down immediately.
        if (mole.getIndex() == currentMoleIndex) {
            hideMole();
        }
    }

    /**
     * Picks the hole for the next mole, avoiding the one that was just hidden so the
     * player never sees the same hole stay occupied twice in a row.
     *
     * @return a random hole index that differs from the previous one
     */
    private int nextMoleIndex() {
        if (moles.size() <= 1) {
            return 0;
        }

        int index = random.nextInt(moles.size());
        while (index == currentMoleIndex) {
            index = random.nextInt(moles.size());
        }
        return index;
    }
}
