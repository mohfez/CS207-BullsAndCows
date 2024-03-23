import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.twozeroseven.game.*;
import org.twozeroseven.secret_codes.SecretCode;
import org.twozeroseven.secret_codes.SecretCodeType;

import java.io.IOException;
import java.util.ArrayList;

public class Sprint2Test { //Sprint2Test. Keep in mind these have not been altered since Sprint2; I simply overhauled the test classes.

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
    public void userStory4_5Test() throws IOException { // testing if fileHandling works exactly as expected
        Game game = new Game(new Player("test"), SecretCodeType.NUMBER, players); //Game type shouldn't matter here. Number is faster to initialise.

        game.clearSavedGame(); //just so that if 'test' player has a saved game already, it clears it.

        assert(!game.loadGame()) : "loaded a codeword that shouldn't exist"; //load test

        game.playGame("/save"); //testing save function
        assert(game.loadGame()) : "codeword didn't load";

        game.playGame("/solution"); //should clear the code from save
        assert(!game.loadGame()) : "loaded a codeword that shouldn't exist";
    }

    @Test
    public void userStory7Test() throws IOException { //testing if saving and loading players work correctly
        initialiseTesting();
        Players players = new Players();
        Player player = new Player("test");  //initialising test player#
        removeTestPlayer(player); //removing any 'test' player (if they exist)

        assert (players.findPlayer("test") == null) : "test player exists in file when they shouldn't";
        players.addPlayer(player);
        assert (players.findPlayer("test") != null) : "test player doesn't exists in file";
        removeTestPlayer(player); //removing any 'test' player (if they exist)
    }

    @Test
    public void userStory8_9_10_11_12Test() throws IOException {
        initialiseTesting();
        Players players = new Players();
        Player player = new Player("test");//initialising test player
        players.addPlayer(player);
        players.savePlayers();

        Game game = new Game(player, SecretCodeType.NUMBER, players); //setting a custom code
        SecretCode sc = new SecretCode();
        sc.setDecipheredCode("12345678");
        game.customGame(sc);

        //format is saved as this: username, bulls, cows, guesses, codesAttempted, codesDeciphered;
        assert(lineFinder(player).equals("test 0 0 0 0 0")) : "player has statistics even though they haven't played a single game";
        //testing how it treats average game play
        game.playGame("43219867"); //increment cows
        game.playGame("02345678"); //increment bulls
        game.playGame("12435678"); //increment cows and bulls
        game.playGame("12345678"); //increment bulls (and solved game)
        players.savePlayers();
        assert(lineFinder(player).equals("test 3 2 4 1 1")) : "1. invalid statistics";

        //testing how it treats a game that wasn't finished
        //new game for the 'codesAttempted' counter
        game = new Game(player, SecretCodeType.NUMBER, players);
        sc.setDecipheredCode("12345678");
        game.customGame(sc);
        game.playGame("43219867");
        game.playGame("/solution");
        players.savePlayers();
        assert(lineFinder(player).equals("test 3 3 5 2 1")) : "2. invalid statistics";

        //testing how undos are treated
        game = new Game(player, SecretCodeType.NUMBER, players);
        sc.setDecipheredCode("12345678");
        game.customGame(sc);
        game.playGame("12546327");
        game.playGame("/undo");
        game.playGame("/solution");
        players.savePlayers();
        assert(lineFinder(player).equals("test 3 3 5 3 1")) : "2. invalid statistics";
    }




    //Functions to help with testing. you can ignore these





    public void initialiseTesting() throws IOException {
        Player player = new Player("test");  //initialising test player#
        removeTestPlayer(player); //removing any 'test' player (if they exist)
    }

    public void removeTestPlayer(Player player) throws IOException { //helper to remove the test player from file
        IOManager io = new IOManager();
        ArrayList<String> lines = io.getFileLines(Constants.PLAYERS_TXT_FILE);
        for (int i = lines.size() - 1; i >= 0; i--) {
            if ("test".equals(lines.get(i).substring(0, 4))) {
                lines.remove(i);
            }
        }
        io.setFileLines(Constants.PLAYERS_TXT_FILE, lines);
    }

    public String lineFinder(Player player) throws IOException { //helper to remove the test player from file
        IOManager io = new IOManager();
        ArrayList<String> lines = io.getFileLines(Constants.PLAYERS_TXT_FILE);
        for (int i = 0; i < lines.size(); i++) {
            if ("test".equals(lines.get(i).substring(0, 4))) {
                return lines.get(i);
            }
        }
        return "";
    }

}
