package org.twozeroseven.game;
import org.twozeroseven.secret_codes.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.regex.Pattern;


public class Game {
    private final Player currentPlayer;
    private final SecretCode codeWord;
    private final SecretCodeType codeType;
    private String prevGuess;

    /**
     * Prepare an instance of a game.
     * @param player The current player.
     */
    public Game(Player player, SecretCodeType codeType) throws IOException {
        this.currentPlayer = player;
        this.codeType = codeType;
        codeWord = requestCode(codeType);
        prevGuess = "";
    }

    /**
     * Request a new secret code for the game.
     * @return The secret code.
     */
    public SecretCode requestCode(SecretCodeType codeType) throws IOException {
        return switch (codeType) {
            case WORD -> new LettersCode(Constants.WORDS_TXT_FILE);
            case NUMBER -> new NumbersCode();
        };
    }

    /**
     * Starts an instance of a game.
     * @return Whether the player got the secret code correct or not.
     */
    public GameStatus playGame(String input) {
        String guess = enterGuess(input);

        // command handler
        switch (guess) {
            case "/s": // show solution
                showSolution();
                return GameStatus.SHOW_SOLUTION;
            case "/u": // undo
                undoGuess();
                return GameStatus.IN_GAME;
            case "/lb": // leaderboard
                System.out.println("Not implemented yet.");
                break;
            case "/q": // quit game
                System.out.println("Quitting game...");
                return GameStatus.QUIT;
        }

        // is guess valid?
        if (!isGuessValid(guess)) return GameStatus.IN_GAME;

        // got guess correct
        if (guess.equals(codeWord.getDecipheredCode())) {
            System.out.printf("Nice! you got the correct word: %s\n", guess);
            return GameStatus.CORRECT_GUESS;
        }

        // calculate bulls and cows
        HashMap<Character, Integer> cowMap = new HashMap<>();
        int bulls = 0, cows = 0;

        for (int i = 0; i < codeWord.getDecipheredCode().length(); i++) {
            if (guess.charAt(i) == codeWord.getDecipheredCode().charAt(i)) {
                bulls++;
            }
            else cowMap.put(codeWord.getDecipheredCode().charAt(i), cowMap.getOrDefault(codeWord.getDecipheredCode().charAt(i), 0) + 1);
        }

        for (char chr : guess.toCharArray()) {
            if (cowMap.containsKey(chr) && cowMap.get(chr) > 0) {
                cowMap.put(chr, cowMap.get(chr) - 1);
                cows++;
            }
        }

        // update bulls and cows
        currentPlayer.updateBulls(bulls);
        currentPlayer.updateCows(cows);

        prevGuess = guess; // set previous guess
        System.out.printf("%s bulls and %s cows\n", currentPlayer.getBulls(), currentPlayer.getCows()); // print bulls and cows
        return GameStatus.IN_GAME;
    }


    /**
     * Is the guess made by the user valid?
     * @param guess The guess.
     * @return Whether it's valid or not.
     */
    public boolean isGuessValid(String guess) {
        // guess must be 4 chars long
        if (guess.length() != 4) {
            System.out.println("invalid length. Guess must be length 4");
            return false;
        }

        // invalid characters found in guess
        switch (codeType) {
            case WORD:
                if (Pattern.compile("[^a-zA-Z]").matcher(guess).find()) {
                    System.out.println("Invalid character detected. Only english letters are allowed (a-zA-Z)");
                    return false;
                }
                break;
            case NUMBER:
                if (Pattern.compile("\\D").matcher(guess).find()) {
                    System.out.println("Invalid character detected. Only numerical digits are allowed (0-9)");
                    return false;
                }
                break;
        }

        // no duplicate letters in guess
        if (guess.chars().distinct().count() != guess.length()) {
            System.out.println("Invalid guess provided. Cannot contain repeated characters");
            return false;
        }

        return true;
    }

    /**
     * Enter a guess from the user.
     * @return The parsed guess from the user.
     */
    public String enterGuess(String input) {
        input = input.toLowerCase();
        System.out.println("Inputted: " + input);

        return input;
    }

    /**
     * Undo a guess.
     * @return The previous guess.
     */
    public String undoGuess() {
        if (!prevGuess.isEmpty()) {
            System.out.printf("your previous guess was: %s\n", prevGuess);
        } else {
            System.out.println("You have not entered a valid guess yet.");
        }

        return prevGuess;
    }

    /**
     * Show solution.
     */
    public void showSolution() {
        System.out.printf("The secret code word was: %s\n", codeWord.getDecipheredCode());
    }

    /**
     * Once solution is revealed/found, clear the saved game from file
     */
    public void clearSavedGame() throws IOException {
        IOManager io = new IOManager();
        ArrayList<String> lines = io.getFileLines(Constants.GAME_DATA_TXT_FILE);

        for (int i = 0; i < lines.size(); i++) {
            Matcher matcher = pattern.matcher(lines.get(i));
            if (!matcher.find()) throw new IOException("Invalid line format provided in GAME_DATA file");

            if (matcher.group(1).equals(currentPlayer.getUsername())) {
                lines.remove(i);
                System.out.println("Cleared saved game successfully.");
                io.setFileLines(Constants.GAME_DATA_TXT_FILE, lines);
                return;
            }
        }

        System.out.println("Nothing to remove from load.");
    }

    /**
     * Calculate bulls and cows
     * @param code The code to calculate bulls and cows for
     * @return The bulls and cows calculated
     */
    public BullsAndCowsTuple calculateBullsAndCows(String guess, String code) {
        HashMap<Character, Integer> cowMap = new HashMap<>();
        int bulls = 0, cows = 0;

        for (int i = 0; i < code.length(); i++) {
            if (guess.charAt(i) == code.charAt(i)) {
                bulls++;
            }
            else cowMap.put(code.charAt(i), cowMap.getOrDefault(code.charAt(i), 0) + 1);
        }

        for (char chr : guess.toCharArray()) {
            if (cowMap.containsKey(chr) && cowMap.get(chr) > 0) {
                cowMap.put(chr, cowMap.get(chr) - 1);
                cows++;
            }
        }

        return new BullsAndCowsTuple(bulls, cows);
    }

    /**
     * Allows for custom codewords to be passed. Used for testing
     */

    public void customGame(SecretCode code) {
        codeWord = code;
    }
}
