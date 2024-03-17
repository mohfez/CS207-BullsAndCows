package org.twozeroseven.game;

/**
 * Used as a tuple to store the number of bulls and cows.
 * @param bulls the amount of bulls
 * @param cows the amount of cows
 */
public record BullsAndCowsTuple(int bulls, int cows) {
    /**
     * @return the bulls.
     */
    @Override
    public int bulls() {
        return bulls;
    }

    /**
     * @return the cows.
     */
    @Override
    public int cows() {
        return cows;
    }
}
