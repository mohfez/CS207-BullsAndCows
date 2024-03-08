package org.twozeroseven.game;
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.regex.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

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
}
