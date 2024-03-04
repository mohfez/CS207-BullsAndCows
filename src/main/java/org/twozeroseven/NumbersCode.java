package org.twozeroseven;

import java.util.Random;

public class NumbersCode extends SecretCode {
    // Constructor for generating a random numbers code
    public NumbersCode(int length) {
        this.setDecipheredCode(generateRandomNumbersCode(length));
    }

    // Method to generate a random numbers code
    private static String generateRandomNumbersCode(int length) {
        Random rand = new Random();
        StringBuilder str = new StringBuilder(length);
        boolean[] usedNums = new boolean[10];
        int i = 0;
        while (i < length)
        {
            int temp = rand.nextInt(0, 9);
            if(!usedNums[temp])
            {
                usedNums[temp] = true;
                str.append(temp);
                i++;
            }
        }
        return str.toString();
    }
}