package org.twozeroseven;

public class Player
{
    public String username;
    private int numberOfBulls;
    private int numberOfCows;
    private int codesAttempted;
    private int codesDeciphered;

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
