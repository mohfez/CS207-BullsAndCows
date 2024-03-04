package org.twozeroseven;
import java.util.ArrayList;
import java.util.Random;
class LettersCode extends SecretCode {
    Random rand; // cached for memory efficiency
    IOManager io; // cached for memory efficiency

    // constructor gets the relevant code added to its superclass' .decipheredCode property
    public LettersCode() {
        rand = new Random();
        io = new IOManager();
        this.setDecipheredCode(getRandomWord("src/words.txt"));
    }

    // Method to load letters code from a file
    private String getRandomWord(String file) {
        ArrayList<String> words = io.getFileLines(file);
        int len = (int)words.stream().count();
        if (len == 0) return "";
        int index = rand.nextInt(len);
        return words.get(index);
    }
}