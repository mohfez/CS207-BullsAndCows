package org.twozeroseven.secret_codes;
import org.twozeroseven.game.IOManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class LettersCode extends SecretCode {
    private final Random rand; // cached for memory efficiency
    private final IOManager io; // cached for memory efficiency

    /**
     * Prepare an instance of LettersCode.
     */
    public LettersCode(String file) throws IOException {
        rand = new Random();
        io = new IOManager();
        this.setDecipheredCode(getRandomWord(file));
    }

    /**
     * Get a random word from a file.
     * @param file The file location.
     * @return The random word.
     */
    public String getRandomWord(String file) throws IOException {
        ArrayList<String> words = io.getFileLines(file);
        int len = words.size();
        if (len == 0) return "";
        int index = rand.nextInt(len);

        return words.get(index);
    }
}