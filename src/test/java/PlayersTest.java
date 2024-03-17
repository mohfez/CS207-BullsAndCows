import org.junit.jupiter.api.Test;
import org.twozeroseven.game.*;
import org.twozeroseven.secret_codes.SecretCode;
import org.twozeroseven.secret_codes.SecretCodeType;

import java.io.IOException;
import java.util.ArrayList;

public class PlayersTest {

    @Test
    public void fileHandlingPlayerTest() throws IOException { //testing if saving and loading players work correctly
        initialiseTesting();
        Players players = new Players();
        Player player = new Player("test");  //initialising test player#
        removeTestPlayer(player); //removing any 'test' player (if they exist)

        assert (players.findPlayer("test") == null) : "test player exists in file when they shouldn't";
        players.addPlayer(player);
        assert (players.findPlayer("test") != null) : "test player doesn't exists in file";
        removeTestPlayer(player); //removing any 'test' player (if they exist)
    }
    public void initialiseTesting() throws IOException {
        Players players = new Players();
        Player player = new Player("test");  //initialising test player#
        removeTestPlayer(player); //removing any 'test' player (if they exist)
    }

    public void removeTestPlayer(Player player) throws IOException { //helper to remove the test player from file
        IOManager io = new IOManager();
        String removeItem = player.getUsername();
        ArrayList<String> lines = io.getFileLines(Constants.PLAYERS_TXT_FILE);
        for (int i = 0; i < lines.size(); i++) {
            if ("test".equals(lines.get(i).substring(0, 4))) {
                lines.remove(i);
            }
        }
        io.setFileLines(Constants.PLAYERS_TXT_FILE, lines);
    }

    @Test
    public void statsTest() throws IOException {
        initialiseTesting();
        Players players = new Players();
        Player player = new Player("test");//initialising test player
        players.addPlayer(player);
        players.savePlayers();

        Game game = new Game(player, SecretCodeType.NUMBER); //setting a custom code
        SecretCode sc = new SecretCode();
        sc.setDecipheredCode("1234");
        game.customGame(sc);

        //format is saved as this: username, bulls, cows, guesses, codesAttempted, codesDeciphered;
        assert(lineFinder(player).equals("test 0 0 0 0 0")) : "player has statistics even though they haven't played a single game";
        //testing how it treats average game play
        game.playGame("4321"); //increment cows
        game.playGame("0234"); //increment bulls
        game.playGame("1243"); //increment cows and bulls
        game.playGame("1234"); //increment bulls (and solved game)
        players.savePlayers();
        assert(lineFinder(player).equals("test 3 2 4 1 1")) : "1. invalid statistics";

        //testing how it treats a game that wasn't finished
        //new game for the 'codesAttempted' counter
        game = new Game(player, SecretCodeType.NUMBER);
        sc.setDecipheredCode("1234");
        game.customGame(sc);
        game.playGame("4389");
        game.playGame("/solution");
        players.savePlayers();
        assert(lineFinder(player).equals("test 3 3 5 2 1")) : "2. invalid statistics";

        //testing how undos are treated
        game = new Game(player, SecretCodeType.NUMBER);
        sc.setDecipheredCode("1234");
        game.customGame(sc);
        game.playGame("1254");
        game.playGame("/undo");
        game.playGame("/solution");
        players.savePlayers();
        assert(lineFinder(player).equals("test 3 3 5 3 1")) : "2. invalid statistics";
    }

    public String lineFinder(Player player) throws IOException { //helper to remove the test player from file
        IOManager io = new IOManager();
        String removeItem = player.getUsername();
        ArrayList<String> lines = io.getFileLines(Constants.PLAYERS_TXT_FILE);
        for (int i = 0; i < lines.size(); i++) {
            if ("test".equals(lines.get(i).substring(0, 4))) {
                return lines.get(i);
            }
        }
        return "";
    }
}
