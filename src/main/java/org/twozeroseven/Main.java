package org.twozeroseven;
import org.twozeroseven.game.Game;
import org.twozeroseven.game.GameStatus;
import org.twozeroseven.game.IOManager;
import org.twozeroseven.game.Player;
import org.twozeroseven.secret_codes.SecretCodeType;

import java.io.IOException;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws IOException {
        IOManager io = new IOManager();
        String username = io.getInput(Pattern.compile("^\\w+$"), "Please enter your username", "Username must consist of one or more alphanumeric characters.");

        while (true) { //while true, will repeat the game until the user quits.
            String typeInput = io.getInputFromOptions("Please enter the type of game (word or number)", "Did not receive valid option. Please enter word or number e.g. 'word' (without quotation marks)", new String[] {"word", "number"});
            SecretCodeType type = SecretCodeType.valueOf(typeInput.toUpperCase());

            try {
                Game game = new Game(new Player(username), type);
                System.out.println("Starting game... To undo a guess, input /u, to look at solution, input /s, to quit, /q");

                GameStatus status = GameStatus.IN_GAME;
                while (status == GameStatus.IN_GAME) { // while game hasn't ended
                    String guess = io.getInput("Enter guess:");
                    status = game.playGame(guess);
                }

                if (status == GameStatus.QUIT) break;
            }
            catch (IOException err) {
                System.out.println("Could not access words file, might be missing.");
                break;
            }
        }
    }
}
