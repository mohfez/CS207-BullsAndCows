package org.twozeroseven.game;
import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.regex.*;

public class IOManager {
    private final BufferedReader reader;

    /**
     * Prepare an instance of IOManager.
     * A helper for input/output.
     */
    public IOManager() {
        reader = new BufferedReader(new InputStreamReader(System.in));
    }

    /**
     * Get unrestricted/unvalidated input from the user.
     * @param prompt The prompt to ask the user.
     * @return The input from the user.
     * @throws IOException An error occurred with the bufferedreader.
     */
    public String getInput(String prompt) throws IOException {
        System.out.println(prompt);
        return reader.readLine();
    }

    /**
     * Get input from user that match a regex pattern.
     * @param pattern The regex pattern.
     * @param prompt The prompt to ask the user.
     * @param error An error occurred with the bufferedreader.
     * @return The input from the user.
     * @throws IOException An error occurred with the bufferedreader.
     */
    public String getInput(Pattern pattern, String prompt, String error) throws IOException {
        while (true) {
            String read = getInput(prompt);
            Matcher matcher = pattern.matcher(read);

            if (matcher.find()) return read;
            System.out.println(error);
        }
    }

    /**
     * Get input from user using a list of options.
     * @param prompt The prompt to ask the user.
     * @param error An error occurred with the bufferedreader.
     * @param options The options you want the user to pick from.
     * @return The input from the user.
     * @throws IOException An error occurred with the bufferedreader.
     */
    public String getInputFromOptions(String prompt, String error, String[] options) throws IOException {
        while (true) {
            System.out.println(prompt);
            String read = reader.readLine().toLowerCase();

            for (String option : options) {
                if (read.equals(option.toLowerCase())) return read;
            }

            System.out.println(error);
        }
    }

    /**
     * Assigns all lines to a file (overwriting its contents).
     * @param file_location The file location.
     * @param lines The array of string to add to the file.
     */
    public void setFileLines(String file_location, ArrayList<String> lines) throws IOException {
        FileWriter writer = new FileWriter(file_location);
        for (int i = 0; i < lines.size(); i++) {
            writer.write(lines.get(i) + "\n");
        }

        writer.close();
    }

    /**
     * Read all lines from a file.
     * @param file_location The file location.
     * @return All the lines in the file.
     */
    public ArrayList<String> getFileLines(String file_location) throws IOException {
        ArrayList<String> res = new ArrayList<>();
        File file = new File(file_location);
        Scanner reader = new Scanner(file);

        while (reader.hasNextLine()) {
            res.add(reader.nextLine());
        }

        reader.close();
        return res;
    }

    /**
     * Displays all of a player's statistics
     * @param player The player whose statistics are to be displayed
     */
    public void displayStatistics(Player player) {
        if (player.getCodesAttempted() == 0) {
            System.out.println("Could not display statistics for player " + player.getUsername() + " as they have played no games.");
        } else {
            System.out.println("Player " + player.getUsername() + " has guessed " + player.getBulls() + " bulls and " + player.getCows() + " cows. They have made a total of " + player.getGuesses() + " guesses.");

            if (player.getGuesses() != 0) {
                System.out.println("This gives them a bulls accuracy of " + (player.getBulls() * 100 / player.getGuesses()) + "% and a cows accuracy of " + (player.getCows() * 100 / player.getGuesses()) + "%.");
            } else {
                System.out.println("As no guesses have been made, the bulls accuracy and cows accuracy cannot be calculated.");
            }

            System.out.println("They have attempted to solve " + player.getCodesAttempted() + " secret codes, and successfully solved " + player.getCodesDeciphered() + " secret codes.");
            System.out.println("This gives them an accuracy of " + (player.getCodesDeciphered() * 100 / player.getCodesAttempted()) + "%.");
        }
    }
}
