package org.twozeroseven;

import java.util.Random;

class LettersCode extends SecretCode {
    // Constructor for generating a random letters code
    public LettersCode(int length) {
        super(generateRandomLettersCode(length));
    }

    // Constructor for loading letters code from a file
    public LettersCode(String file) {
        super(loadLettersCodeFromFile(file));
    }

    // Method to generate a random letters code
    private static String generateRandomLettersCode(int length) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            // Generate random letter (a-z) ASCII code 97-122
            char randomChar = (char) (random.nextInt(26) + 'a');
            sb.append(randomChar);
        }
        return sb.toString();
    }

    // Method to load letters code from a file
    private static String loadLettersCodeFromFile(String file) {
        // Implementation to load code from file goes here
        // For simplicity, assume file reading and loading logic
        // Return a dummy code for demonstration
        return "dummycode";
    }
}