package org.twozeroseven.game;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Players { // TODO not finished, need to restart most of it
    private static List<Player> allPlayers = new ArrayList<>();
    private static final String playersFile = "players.txt";

    public static List<Player> getAllPlayers() {
        return allPlayers;
    }

    public static void addPlayer(Player player) {
        allPlayers.add(player);
    }

    public static void savePlayers() { // replace with IOManager file handling later
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(playersFile))) {
            oos.writeObject(allPlayers);
            System.out.println("Players saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving players: " + e.getMessage());
        }
    }

    public static Player findPlayer(Player player) { // low priority, support .equals in Player later
        for (Player p : allPlayers) {
            if (p.equals(player)) {
                return p;
            }
        }
        return null;
    }

    public static int getAllPlayersBulls() { // fixing later
        int totalBulls = 0;
        for (Player player : allPlayers) {
            totalBulls += player.getBulls();
        }
        return totalBulls;
    }

    public static int getAllPlayersCows() { // fixing later
        int totalCows = 0;
        for (Player player : allPlayers) {
            totalCows += player.getCows();
        }
        return totalCows;
    }

    public static List<String> getAllPlayersSecretCodesAttempted() { // fixing later
        List<String> secretCodesAttempted = new ArrayList<>();
        /*for (Player player : allPlayers) {
            secretCodesAttempted.addAll(player.getSecretCodesAttempted());
        }*/
        return secretCodesAttempted;
    }

    public static List<String> getAllPlayersSecretCodesDeciphered() { // fixing later
        List<String> secretCodesDeciphered = new ArrayList<>();
        /* for (Player player : allPlayers) {
            secretCodesDeciphered.addAll(player.getSecretCodesDeciphered());
        }*/
        return secretCodesDeciphered;
    }
}