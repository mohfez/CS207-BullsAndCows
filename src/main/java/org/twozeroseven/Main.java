package org.twozeroseven;
import java.io.IOException;
import java.util.regex.Pattern;
public class Main
{
    public static void main(String[] args) throws IOException {
        IOManager io = new IOManager();
        String username = io.getInput(Pattern.compile("^\\w+$"), "Please enter your username", "Username must consist of one or more alphanumeric characters.");
        Game game = new Game(new Player(username));
        while (true) {
            game.playGame();
        }
    }
}