package org.twozeroseven;

public class Player
{
    private String username;
    private int numberOfBulls;
    private int numberOfCows;
    private int codesAttempted;
    private int codesDeciphered;
    public Player(String username) {
        this.username = username;
        numberOfBulls = 0;
        numberOfCows = 0;
        codesAttempted = 0;
        codesDeciphered = 0;
    }
    public String getUsername() { return this.username; }

    public void updateBulls(int num)
    {
        numberOfBulls = num;
    }

    public void updateCows(int num)
    {
        numberOfCows = num;
    }

    public void incrementCodesAttempted()
    {
        codesAttempted++;
    }

    public void incrementCodesDeciphered()
    {
        codesDeciphered++;
    }

    public int getBulls()
    {
        return numberOfBulls;
    }

    public int getCows()
    {
        return numberOfCows;
    }

    public int getCodesAttempted()
    {
        return codesAttempted;
    }

    public int getCodesDeciphered()
    {
        return codesDeciphered;
    }
}
