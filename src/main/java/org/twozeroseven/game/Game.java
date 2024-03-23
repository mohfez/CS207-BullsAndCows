package org.twozeroseven.game;
import org.twozeroseven.secret_codes.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Game {
    private final Player currentPlayer;
    private SecretCode codeWord;
    private SecretCodeType codeType;
    private String prevGuess;
    private boolean undoUsed;
    private final Pattern pattern;
    private final IOManager io;
    private final Players players;
    private final HashSet<Integer> hintsUsed;

    /**
     * Prepare an instance of a game.
     * @param player The current player.
     */
    public Game(Player player, SecretCodeType codeType, Players players) throws IOException {
        currentPlayer = player;
        currentPlayer.incrementCodesAttempted();
        this.codeType = codeType;
        this.players = players;
        codeWord = requestCode(codeType);
        prevGuess = "";
        undoUsed = false;
        pattern = Pattern.compile("^(\\w+)\\s+([a-zA-Z\\d]+)\\s+(WORD|NUMBER)$"); // for caching
        io = new IOManager();
        hintsUsed = new HashSet<Integer>();
    }

    /**
     * Prepare an instance of a game.
     * @param player The current player.
     * @throws IOException Failed to load code.
     */
    public Game(Player player, Players players) throws IOException {
        currentPlayer = player;
        this.codeType = SecretCodeType.WORD;
        this.players = players;
        codeWord = requestCode(this.codeType);
        prevGuess = "";
        undoUsed = false;
        pattern = Pattern.compile("^(\\w+)\\s+([a-zA-Z\\d]+)\\s+(WORD|NUMBER)$"); // for caching
        io = new IOManager();
        hintsUsed = new HashSet<Integer>();
    }

    /**
     * load game data from file
     * @return boolean indicating if there was a matching user found
     */
    public boolean loadGame() throws IOException {
        ArrayList<String> lines = io.getFileLines(Constants.GAME_DATA_TXT_FILE);
        for (int i = 0; i < lines.size(); i++) {
            Matcher matcher = pattern.matcher(lines.get(i));
            if (!matcher.find()) throw new IOException("Line in file game_data did not match expected format");

            if (!matcher.group(1).equals(currentPlayer.getUsername())) continue;
            codeType = SecretCodeType.valueOf(matcher.group(3));
            codeWord = new SecretCode();

            if (!isGuessValid(matcher.group(2))) throw new IOException("Invalid code provided");
            codeWord.setDecipheredCode(matcher.group(2));

            return true;
        }
        return false;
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
    public GameStatus playGame(String input) throws IOException {
        String guess = enterGuess(input);

        // command handler
        switch (guess) {
            case "/save": // save secret code and end game
                try {
                    saveGame();
                    System.out.println("Quitting game...");
                    return GameStatus.QUIT;
                } catch (IOException err) {
                    return GameStatus.GAME_DATA_FILE_INVALID;
                }
            case "/solution": // show solution
                showSolution();
                clearSavedGame();
                return GameStatus.SHOW_SOLUTION;
            case "/undo": // undo
                undoGuess();
                return GameStatus.IN_GAME;
            case "/lb": // leaderboard
                players.showLeaderboard(players.getAllPlayers());
                return GameStatus.IN_GAME;
            case "/hint":
                if (hintsUsed.size() == Constants.SECRET_CODE_LENGTH) {
                    System.out.println("Used up all the hints.");
                } else {
                    String hint = getHint();
                    System.out.printf(hint.isEmpty() ? "You have not entered a guess yet.\n" : hint.equals("_".repeat(Constants.SECRET_CODE_LENGTH)) ? "Cannot give any more hints for this guess.\n" : "Hint: %s\n", hint);
                }
                return GameStatus.IN_GAME;
            case "/quit": // quit game
                System.out.println("Quitting game...");
                return GameStatus.QUIT;
        }

        // is guess valid?
        if (!isGuessValid(guess)) return GameStatus.IN_GAME;

        // calculate bulls and cows
        BullsAndCowsTuple bullsAndCowsTuple = calculateBullsAndCows(guess, codeWord.getDecipheredCode());

        // update bulls, cows, and guesses
        if (bullsAndCowsTuple.bulls() > 0) currentPlayer.incrementBulls();
        if (bullsAndCowsTuple.cows() > 0) currentPlayer.incrementCows();
        currentPlayer.incrementGuesses();

        // got guess correct
        if (guess.equals(codeWord.getDecipheredCode())) {
            System.out.printf("Nice! you got the correct word: %s\n", guess);
            currentPlayer.incrementCodesDeciphered();
            clearSavedGame();
            return GameStatus.CORRECT_GUESS;
        }

        prevGuess = guess; // set previous guess
        undoUsed = false; // allows calculation to be reversed later if needed
        System.out.printf("%s bulls and %s cows\n", bullsAndCowsTuple.bulls(), bullsAndCowsTuple.cows()); // print bulls and cows
        return GameStatus.IN_GAME;
    }

    /**
     * @return Get a hint using the previous guess.
     */
    public String getHint() {
        if (prevGuess.isEmpty()) return "";
        StringBuilder output = new StringBuilder();
        boolean gaveHint = false;

        for (int i = 0; i < codeWord.getDecipheredCode().length(); i++) {
            char prevGuessChar = prevGuess.charAt(i);
            char secretWordChar = codeWord.getDecipheredCode().charAt(i);

            if (!gaveHint && !hintsUsed.contains(i) && prevGuessChar != secretWordChar) {
                output.append(secretWordChar);
                hintsUsed.add(i);
                gaveHint = true;
            } else {
                output.append('_');
            }
        }

        return output.toString();
    }

    /**
     * Saves the user's secret code to a file
     */
    public void saveGame() throws IOException {
        IOManager io = new IOManager();
        ArrayList<String> lines = io.getFileLines(Constants.GAME_DATA_TXT_FILE);
        boolean assigned = false;
        for (int i = 0; i < lines.size() && !assigned; i++) {
            Matcher matcher = pattern.matcher(lines.get(i));
            if (!matcher.find()) throw new IOException("Invalid line format provided in GAME_DATA file");

            if (matcher.group(1).equals(currentPlayer.getUsername())) {
                String chooseContinue = io.getInputFromOptions("You currently have a game saved. Would you like to overwrite this? (yes or no)", "Invalid option provided. Please enter yes or no. E.g. 'yes' (without the quotation marks)", new String[]{"yes", "no"});
                if (chooseContinue.equals("no")) {
                    System.out.println("The player's stored secret code was not overwritten");
                    return;
                }

                lines.set(i, currentPlayer.getUsername() + " " + codeWord.getDecipheredCode() + " " + codeType.name());
                assigned = true;
            }
        }

        if (!assigned) lines.add(currentPlayer.getUsername() + " " + codeWord.getDecipheredCode() + " " + codeType.name());
        io.setFileLines(Constants.GAME_DATA_TXT_FILE, lines);
        System.out.println("Saved game successfully...");
    }

    /**
     * Is the guess made by the user valid?
     * @param guess The guess.
     * @return Whether it's valid or not.
     */
    public boolean isGuessValid(String guess) {
        // guess must be x chars long
        if (guess.length() != Constants.SECRET_CODE_LENGTH) {
            System.out.printf("invalid length. Guess must be length %s\n", Constants.SECRET_CODE_LENGTH);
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

            // undoing calculations for the guess
            if (!undoUsed) {
                BullsAndCowsTuple bullsAndCowsTuple = calculateBullsAndCows(prevGuess, codeWord.getDecipheredCode());
                if (bullsAndCowsTuple.bulls() > 0) currentPlayer.decrementBulls();
                if (bullsAndCowsTuple.cows() > 0) currentPlayer.decrementCows();
                currentPlayer.decrementGuesses();
                undoUsed = true;
            }
        } else {
            System.out.println("You have not entered a valid guess yet.");
        }

        return prevGuess;
    }

    /**
     * Show solution.
     */
    public String showSolution() {
        System.out.printf("The secret code word was: %s\n", codeWord.getDecipheredCode());
        return codeWord.getDecipheredCode();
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
