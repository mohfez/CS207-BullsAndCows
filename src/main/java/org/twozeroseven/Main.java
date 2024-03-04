package org.twozeroseven;
import java.io.IOException;
import java.util.regex.Pattern;
public class Main
{
    public static void main(String[] args) throws IOException {
        IOManager io = new IOManager();
        String username = io.getInput(Pattern.compile("^\\w+$"), "Please enter your username", "Username must consist of one or more alphanumeric characters.");
        String type = io.getInputFromOptions("Please enter the type of game (word or number)", "Did not receive valid option. Please enter word or number e.g. 'word' (without quotation marks)", new String[]{"word", "number"});
        Game game = new Game(new Player(username), type);
        while (true) {
            game.playGame();
        }
    }
}