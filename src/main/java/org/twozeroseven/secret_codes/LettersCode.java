package org.twozeroseven.secret_codes;
import org.twozeroseven.game.IOManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class LettersCode extends SecretCode {
    private final Random rand; // cached for memory efficiency
    private final ArrayList<String> words; // cached for efficiency

    /**
     * Prepare an instance of LettersCode.
     */
    public LettersCode(String file) throws IOException {
        rand = new Random();
        IOManager io = new IOManager();
        words = io.getFileLines(file);
        this.setDecipheredCode(getRandomWord());
    }

    /**
     * Get a random word from list of words.
     * @return The random word.
     */
    public String getRandomWord() {
        int len = words.size();
        if (len == 0) return "";
        int index = rand.nextInt(len);

        return words.get(index);
    }
}