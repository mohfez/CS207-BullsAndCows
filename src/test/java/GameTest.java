import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.twozeroseven.game.*;
import org.twozeroseven.secret_codes.SecretCodeType;

import java.io.IOException;

public class GameTest {
    private static Players players;

    @BeforeAll
    public static void initialise() {
        try {
            players = new Players();
        } catch (IOException err) {
            System.out.println("Failed to read from player file: " + err.getMessage());
        }
    }

    @Test
    public void requestCodeTest() throws IOException {
        // check if requesting codeword works
        Game game = new Game(new Player("test"), SecretCodeType.WORD, players); //word test

        for (int i = 0; i < 20; i++) {
            assert(requestCodeHelper(game.requestCode(SecretCodeType.WORD).getDecipheredCode(), false)) : "didn't request code in proper format (word)";
        }

        for (int i = 0; i < 20; i++) {
            assert(requestCodeHelper(game.requestCode(SecretCodeType.NUMBER).getDecipheredCode(), true)) : "didn't request code in proper format (number)";
        }
    }

    public boolean requestCodeHelper(String curr, boolean isNumber) { //for checking if the requested code is in the right format
        if (curr.length() != Constants.SECRET_CODE_LENGTH)
            return false;

        for (int i = 0; i < Constants.SECRET_CODE_LENGTH && isNumber; i++) {
            int temp = curr.charAt(i) - '0';
            if (temp < 0 || temp > 9) return false;
        }

        for (int i = 0; i < Constants.SECRET_CODE_LENGTH && !isNumber; i++) {
            int temp = curr.charAt(i) - 'a';
            if (temp < 0 || temp > 26) return false;
        }

        return true;
    }

    @Test
    public void enterGuessTest() throws IOException {
        // check if entering guesses work
        Game game = new Game(new Player("test"), SecretCodeType.WORD, players); //word test

        assert(game.enterGuess("ABCDEFGH").equals("abcdefgh")) : "didn't parse input correctly";
        assert(game.enterGuess("aybgwert").equals("aybgwert")) : "didn't parse input correctly";

        game = new Game(new Player("test"), SecretCodeType.NUMBER, players); //number test

        assert(game.enterGuess("12345678").equals("12345678")) : "didn't parse input correctly";
    }

    @Test
    public void isGuessValidTest() throws IOException {
        //Valid tests
        Game game = new Game(new Player("test"), SecretCodeType.NUMBER, players); //Numbers test

        assert(game.isGuessValid("41235678")) : "didn't accept valid input";
        assert(game.isGuessValid("01892345")) : "didn't accept valid input";

        game = new Game(new Player("test"), SecretCodeType.WORD, players); //Words test

        assert(game.isGuessValid("tyxwabcd")) : "didn't accept valid input";
        assert(game.isGuessValid("AGRQBCDE")) : "uppercase should be accepted as well";

        //Invalid tests
        assert(!game.isGuessValid("srt")) : "accepted input that was too short"; //length test
        assert(!game.isGuessValid("longerabcd")) : "accepted input that was too long";
        assert(!game.isGuessValid("")) : "accepted empty input";

        assert(!game.isGuessValid("41236789")) : "accepted wrong characters" ; //character(s) test
        assert(!game.isGuessValid("b67amnop")) : "accepted wrong characters";
        assert(!game.isGuessValid("c oldany")) : "accepted invalid characters";
        assert(!game.isGuessValid("cooleste")) : "accepted duplicate characters"; //duplicate characters count as invalid
    }

    @Test
    public void commandsTest() throws IOException { //Putting the command clauses together seems better.
        Game game = new Game(new Player("test"), SecretCodeType.NUMBER, players); //Game type shouldn't matter here. Number is faster to initialise.


        // check if it shows last inputted (valid) guess. Why valid? It's more consistent that way.
        assert(game.playGame("/undo") == GameStatus.IN_GAME) : "doesn't continue game after /u is inputted"; //ensures game continues (returns IN_GAME) if /u is inputted
        assert(game.undoGuess().equals("")); //empty guess check

        game.playGame("12345678"); //valid guess check
        assert(game.undoGuess().equals("12345678")) : "didn't show previous valid guess";
        game.playGame("53412978");
        assert(game.undoGuess().equals("53412978")) : "didn't show previous valid guess";

        game.playGame("12"); //invalid guess check; ensure it shows the previous valid guess (in this case:5341)
        assert(game.undoGuess().equals("53412978")) : "displayed invalid guess";
        game.playGame("abcdefgh");
        assert(game.undoGuess().equals("53412978")) : "displayed invalid guess";

        // check if it shows the solution when requested
        assert(game.playGame("/solution") == GameStatus.SHOW_SOLUTION) : "didn't show solution"; //returns SHOW_SOLUTION if the solution was shown

        // check if game exits as expected.
        assert(game.playGame("/quit") == GameStatus.QUIT) : "didn't quit game"; //returns QUIT if the game exits
        assert(game.playGame("/save") == GameStatus.QUIT) : "didn't quit game after saving"; //returns QUIT if the game exits
    }

    @Test
    public void fileHandlingGameTest() throws IOException { // testing if fileHandling works exactly as expected
        Game game = new Game(new Player("test"), SecretCodeType.NUMBER, players); //Game type shouldn't matter here. Number is faster to initialise.

        game.clearSavedGame(); //just so that if 'test' player has a saved game already, it clears it.

        assert(!game.loadGame()) : "loaded a codeword that shouldn't exist"; //load test

        game.playGame("/save"); //testing save function
        assert(game.loadGame()) : "codeword didn't load";

        game.playGame("/solution"); //should clear the code from save
        assert(!game.loadGame()) : "loaded a codeword that shouldn't exist";
    }
}

