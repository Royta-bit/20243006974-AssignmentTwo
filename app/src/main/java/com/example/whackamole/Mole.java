package com.example.whackamole;

import android.widget.ImageView;

/**
 * One hole on the 3x3 game board.
 *
 * <p>A mole knows which hole it belongs to ({@link #getIndex()}), which
 * {@link ImageView} draws it and whether it is currently showing. The actual
 * swapping of the hole / mole image is done by {@link GameLogic} so that all of
 * the game rules stay in one place.</p>
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    /**
     * @param index     the position of the hole on the board, 0 to 8, counted
     *                  left to right and top to bottom
     * @param imageView the view that draws this hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    /**
     * @return {@code true} while the mole is showing and can be whacked for a point
     */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Records whether the mole is showing. Called by {@link GameLogic} whenever a
     * mole pops up or goes back down.
     *
     * @param visible {@code true} when the mole appears, {@code false} when it hides
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}
