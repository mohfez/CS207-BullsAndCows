package org.twozeroseven.game;

public class BullsAndCows {
    private int bulls;
    private int cows;

    /**
     * Prepares an instance of BullsAndCows
     * @param bulls the amount of bulls
     * @param cows the amount of cows
     */
    public BullsAndCows(int bulls, int cows) {
        this.bulls = bulls;
        this.cows = cows;
    }

    /**
     * @return the bulls.
     */
    public int getBulls() {
        return bulls;
    }

    /**
     * @return the cows.
     */
    public int getCows() {
        return cows;
    }
}
