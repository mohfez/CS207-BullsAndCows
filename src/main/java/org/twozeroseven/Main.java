package org.twozeroseven;
import org.twozeroseven.game.*;
import org.twozeroseven.secret_codes.SecretCodeType;

import java.io.IOException;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws IOException {
        IOManager io = new IOManager();
        Players players;

        try {
            players = new Players();
        } catch (IOException err) {
            System.out.println("Failed to read from player file: " + err.getMessage());
            return;
        }

        String username = io.getInput(Pattern.compile("^\\w+$"), "Please enter your username", "Username must consist of one or more alphanumeric characters.");
        Player player = players.findPlayer(username);

        if (player != null) {
            System.out.println("Found player " + player.getUsername() + " in the file.");
        } else {
            System.out.println("Creating new player " + username);
            player = new Player(username);
            players.addPlayer(player);
        }

        while (true) {
            String choice = io.getInputFromOptions("Please enter if you would like to view your statistics, view the leaderboard or play a game? (statistics, leaderboard or game)", "Did not receive a valid option. Please enter statistics or game e.g. 'game' (without quotation marks)", new String[] {"statistics", "leaderboard", "game"});
            GameStatus status = GameStatus.IN_GAME;

            switch (choice) {
                case "statistics":
                    io.displayStatistics(player);
                    break;
                case "leaderboard":
                    players.showLeaderboard(players.getAllPlayers());
                    break;
                case "game":
                    String typeInput = io.getInputFromOptions("Please enter the type of game ('word' or 'number') or 'load' to load the stored game", "Did not receive valid option. Please enter word, 'load' or 'number' e.g. 'word' (without quotation marks)", new String[] {"word", "number", "load"});
                    Game game;
                    if (typeInput.equals("load")) {
                        try {
                            game = new Game(player, players);
                        } catch (IOException err) {
                            status = GameStatus.WORD_FILE_MISSING;
                            break;
                        }

                        boolean success;
                        try {
                            success = game.loadGame();
                        } catch (IOException err) {
                            status = GameStatus.GAME_DATA_FILE_INVALID;
                            break;
                        }

                        if (!success) {
                            System.out.println("Could not find a game linked to the player.");
                            break;
                        }
                    } else {
                        try {
                            game = new Game(player, SecretCodeType.valueOf(typeInput.toUpperCase()), players);
                        } catch (IOException err) {
                            status = GameStatus.WORD_FILE_MISSING;
                            break;
                        }
                    }
                    System.out.println("Starting game... To save the current game, input /save, to view the leaderboard, input /lb, to get a hint, input /hint, to undo a guess, input /undo, to look at solution, input /solution, to quit, /quit");

                    while (status == GameStatus.IN_GAME) { // while game hasn't ended
                        String guess = io.getInput("Enter guess:");
                        status = game.playGame(guess);
                    }
                    break;
            }

            if (status == GameStatus.GAME_DATA_FILE_INVALID) {
                System.out.println("Could not access game_data file or it may be corrupted");
                break;
            }
            if (status == GameStatus.WORD_FILE_MISSING) {
                System.out.println("Could not access words file, might be missing.");
                break;
            }
            if (status == GameStatus.QUIT) break;
        }

        try {
            players.savePlayers();
        } catch (IOException err) {
            System.out.println("Failed to write to players file");
        }
    }
}
