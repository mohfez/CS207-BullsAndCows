package org.twozeroseven.game;

public class Player implements Comparable<Player>
{
    private final String username;
    private int numberOfBulls;
    private int numberOfCows;
    private int numberOfGuesses;
    private int codesAttempted;
    private int codesDeciphered;

    /**
     * Prepare an instance of Player.
     */
    public Player(String username) {
        this.username = username;
        numberOfBulls = 0;
        numberOfCows = 0;
        numberOfGuesses = 0;
        codesAttempted = 0;
        codesDeciphered = 0;
    }

    /**
     * @return The player's username.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Update the bulls count to a new value.
     */
    public void updateBulls(int num) {
        numberOfBulls = num;
    }

    /**
     * Update the bulls count to a new value.
     */
    public void updateCows(int num) {
        numberOfCows = num;
    }

    /**
     * Update the numberOfGuesses count to a new value.
     */
    public void updateGuesses(int num) {
        numberOfGuesses = num;
    }

    /**
     * Update the codes attempted count to a new value.
     */
    public void updateCodesAttempted(int num) {
        codesAttempted = num;
    }

    /**
     * Update the codes deciphered count to a new value
     */
    public void updateCodesDeciphered(int num) {
        codesDeciphered = num;
    }

    /**
     * Increment the codes attempted by 1.
     */
    public void incrementCodesAttempted() {
        codesAttempted++;
    }

    /**
     * Increment the codes deciphered by 1.
     */
    public void incrementCodesDeciphered() {
        codesDeciphered++;
    }

    /**
     * Increment the number of bulls by 1.
     */
    public void incrementBulls() {
        numberOfBulls++;
    }

    /**
     * Increment the number of cows by 1.
     */
    public void incrementCows() {
        numberOfCows++;
    }

    /**
     * Increment number of guesses by 1.
     */
    public void incrementGuesses() {
        numberOfGuesses++;
    }

    /**
     * Decrement number of bulls by 1.
     */
    public void decrementBulls() {
        numberOfBulls--;
    }

    /**
     * Decrement number of cows by 1.
     */
    public void decrementCows() {
        numberOfCows--;
    }

    /**
     * Decrement number of guesses by 1.
     */
    public void decrementGuesses() {
        numberOfGuesses--;
    }

    /**
     * @return The player's bull count.
     */
    public int getBulls() {
        return numberOfBulls;
    }

    /**
     * @return The player's cow count.
     */
    public int getCows() {
        return numberOfCows;
    }

    /**
     * @return The player's amount of codes attempted.
     */
    public int getCodesAttempted() {
        return codesAttempted;
    }

    /**
     * @return The player's amount of codes deciphered.
     */
    public int getCodesDeciphered() {
        return codesDeciphered;
    }

    /**
     * @return The player's number of guesses made.
     */
    public int getGuesses() {
        return numberOfGuesses;
    }

    /**
     * Compares the amount of codes deciphered with another player.
     * @param p the player to be compared.
     * @return
     */
    @Override
    public int compareTo(Player p) {
        return (int) Math.signum(p.getCodesDeciphered() - codesDeciphered);
    }
}
