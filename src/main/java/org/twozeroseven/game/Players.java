package org.twozeroseven.game;

import java.io.*;
import java.sql.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Players {
    private final ArrayList<Player> allPlayers;

    private final IOManager io;

    /**
     * Prepare an instance of Players
     */
    public Players() throws IOException {
        io = new IOManager(); // cached for efficiency reasons
        allPlayers = getPlayersFromFile(Constants.PLAYERS_TXT_FILE);
    }

    /**
     * Retrieves players from a file
     * @param file The file location.
     * @return The players found in the file
     */

    //made public for the timeBeing to test fetching from a file.
    public ArrayList<Player> getPlayersFromFile(String file) throws IOException {
        ArrayList<String> lines = io.getFileLines(file);
        // simple regex to validate that the strings end in 5 whole numbers, and takes any continuous word character at the start as the username
        Pattern pattern = Pattern.compile("^(\\w+)\\s+([+-]?\\d+)\\s+([+-]?\\d+)\\s+([+-]?\\d+)\\s+([+-]?\\d+)\\s+([+-]?\\d+)$");
        ArrayList<Player> players = new ArrayList<Player>();
        HashSet<String> usernames = new HashSet<String>();

        for (int i = 0; i < lines.size(); i++) {
            Matcher matcher = pattern.matcher(lines.get(i));
            if (!matcher.find()) throw new IOException("Failed to parse a line");

            if (usernames.contains(matcher.group(1))) throw new IOException("Repeated player");
            Player player = new Player(matcher.group(1));

            player.updateBulls(Integer.parseInt(matcher.group(2)));
            if (player.getBulls() < 0) throw new IOException("Bulls cannot be negative");

            player.updateCows(Integer.parseInt(matcher.group(3)));
            if (player.getCows() < 0) throw new IOException("Cows cannot be negative");

            player.updateGuesses(Integer.parseInt(matcher.group(4)));
            if (player.getGuesses() < 0) throw new IOException("Guesses cannot be negative");

            if (player.getGuesses() < player.getBulls() || player.getGuesses() < player.getCows()) throw new IOException("Guesses cannot be less than bulls or cows");
            player.updateCodesAttempted(Integer.parseInt(matcher.group(5)));

            if (player.getCodesAttempted() < 0) throw new IOException("Codes attempted cannot be negative");
            player.updateCodesDeciphered(Integer.parseInt(matcher.group(6)));

            if (player.getCodesDeciphered() < 0) throw new IOException("Codes deciphered cannot be negative");
            if (player.getCodesAttempted() < player.getCodesDeciphered()) throw new IOException("Cannot have less attempts than codes deciphered");

            usernames.add(player.getUsername());
            players.add(player);
        }

        return players;
    }

    /**
     * @return Get the list of players.
     */
    public ArrayList<Player> getAllPlayers() {
        return allPlayers;
    }

    /**
     * Show the player the top 10 leaderboard.
     */
    public ArrayList<Player> showLeaderboard() { //to ensure code doesn't break when not testing.
        return showLeaderboard(new ArrayList<Player>(), false);
    }
    public ArrayList<Player> showLeaderboard(ArrayList<Player> custPlayers, boolean emptyCheck) {
        ArrayList<Player> getTop10 = emptyCheck ? getTop10(emptyCheck) : getTop10(custPlayers);
        if(getTop10.isEmpty()) {
            System.out.println("No players have set a high score yet. Be the first!");
            return new ArrayList<Player>();
        }

        System.out.println("Leaderboard for the top 10 scorers:");
        System.out.println("Username\t\t\tCodes Deciphered");

        for (Player p : getTop10) {
            System.out.printf("%-15s\t\t%d\n", p.getUsername().length() > 11 ? p.getUsername().substring(0, 11) + "..." : p.getUsername(), p.getCodesDeciphered());
        }

        return getTop10;
    }

    /**
     * @return Gets the top 10 players in the leaderboard.
     */
    public ArrayList<Player> getTop10(boolean empty) {//for the empty check during testing.
        return new ArrayList<Player>();
    }
    public ArrayList<Player> getTop10(ArrayList<Player> custPlayers) {

        if(!custPlayers.isEmpty()) //for testcases. Otherwise empty.
            return (ArrayList<Player>) custPlayers.stream().sorted().limit(10).collect(Collectors.toList());

        return (ArrayList<Player>) allPlayers.stream().sorted().limit(10).collect(Collectors.toList());
    }

    /**
     * Adds a player to the player list.
     * @param player The player object.
     */
    public void addPlayer(Player player) {
        allPlayers.add(player);
    }

    /**
     * Saves the player list to a file.
     * @throws IOException Could not write to file.
     */
    public void savePlayers() throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        for (Player player : allPlayers) {
            lines.add(player.getUsername() + " " + player.getBulls() + " " + player.getCows() + " " + player.getGuesses() + " " + player.getCodesAttempted() + " " + player.getCodesDeciphered());
        }

        io.setFileLines(Constants.PLAYERS_TXT_FILE, lines);
    }

    /**
     * Find a player using their username.
     * @param username The target username
     * @return The target player, could be null if it does not exist.
     */
    public Player findPlayer(String username) {
        for (Player player : allPlayers) {
            if (player.getUsername().equals(username)) {
                return player;
            }
        }

        return null;
    }
}