package org.twozeroseven.secret_codes;

import org.twozeroseven.game.Constants;

import java.util.HashSet;
import java.util.Random;

public class NumbersCode extends SecretCode {
    private final Random rand; // cached for memory efficiency

    /**
     * Prepare an instance of NumbersCode.
     */
    public NumbersCode() {
        rand = new Random();
        this.setDecipheredCode(generateRandomNumbersCode());
    }

    /**
     * Generate a random number code.
     * @return The number code.
     */
    public String generateRandomNumbersCode() {
        StringBuilder str = new StringBuilder();
        HashSet<Integer> usedNums = new HashSet<>();

        while (usedNums.size() < Constants.SECRET_CODE_LENGTH) {
            usedNums.add(rand.nextInt(10));
        }

        usedNums.forEach(str::append);
        return str.toString();
    }
}