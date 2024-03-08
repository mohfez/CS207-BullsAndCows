package org.twozeroseven.game;
import org.twozeroseven.secret_codes.*;

import java.util.HashMap;
import java.util.Scanner;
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
    public Game(Player player, SecretCodeType codeType) {
        this.currentPlayer = player;
        this.codeType = codeType;
        codeWord = requestCode(codeType);
        prevGuess = "";
    }

    /**
     * Request a new secret code for the game.
     * @return The secret code.
     */
    public SecretCode requestCode(SecretCodeType codeType) {
        return switch (codeType) {
            case WORD -> new LettersCode("src/words.txt");
            case NUMBER -> new NumbersCode();
        };
    }

    /**
     * Starts an instance of a game.
     * @return Whether the player got the secret code correct or not.
     */
    public GameStatus playGame() { //acts as a default parameter to playGame. guess being passed is for testing purposes
        return playGame("");
    }
    public GameStatus playGame(String testGuess) {
        String guess = testGuess.isEmpty() ? enterGuess().toLowerCase() : testGuess;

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
     * Uses a scanner to read input from user.
     * @return The input from the user.
     */
    public String enterGuess() { //acts as a default parameter to enterGuess. parameter being passed is for testing purposes
        return enterGuess("");
    }
    public String enterGuess(String testInput) {
        Scanner scanner = new Scanner(System.in); // TODO maybe cache this for performance? or move input reading to iomanager
        System.out.println("Enter guess:");

        String input = testInput.isEmpty() ? scanner.nextLine() : testInput;
        System.out.println("Inputted: " + input);
        return input;
    }

    /**
     * Undo a guess.
     */
    public String undoGuess() {
        if (!prevGuess.isEmpty()) {
            System.out.printf("your previous guess was: %s\n", prevGuess);
        } else {
            System.out.println("You have not entered a valid guess yet.");
        }
        return prevGuess; //for testing purposes. Checks what the previous guess was.
    }

    /**
     * Show solution.
     */
    public void showSolution() {
        System.out.printf("The secret code word was: %s\n", codeWord.getDecipheredCode());
    }
}
