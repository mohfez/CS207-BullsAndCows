package org.twozeroseven;

import java.util.Random;

class NumbersCode extends SecretCode {
    // Constructor for generating a random numbers code
    public NumbersCode(int length) {
        super(generateRandomNumbersCode(length));
    }

    // Method to generate a random numbers code
    private static String generateRandomNumbersCode(int length) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(random.nextInt(10)); // Generate random digits (0-9)
        }
        return sb.toString();
    }
}