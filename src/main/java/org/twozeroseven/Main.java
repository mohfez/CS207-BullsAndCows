package org.twozeroseven;
import org.twozeroseven.game.Game;
import org.twozeroseven.game.IOManager;
import org.twozeroseven.game.Player;
import org.twozeroseven.secret_codes.SecretCodeType;

import java.io.IOException;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws IOException {
        IOManager io = new IOManager();
        String username = io.getInput(Pattern.compile("^\\w+$"), "Please enter your username", "Username must consist of one or more alphanumeric characters.");
        String typeInput = io.getInputFromOptions("Please enter the type of game (word or number)", "Did not receive valid option. Please enter word or number e.g. 'word' (without quotation marks)", new String[] { "word", "number" });

        SecretCodeType type = SecretCodeType.valueOf(typeInput.toUpperCase());
        Game game = new Game(new Player(username), type);
        game.playGame();
    }
}