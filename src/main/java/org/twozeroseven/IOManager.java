package org.twozeroseven;
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.regex.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class IOManager {
    private BufferedReader reader;
    public IOManager() {
        reader = new BufferedReader(new InputStreamReader(System.in));
    }
    public String getInput(Pattern pattern, String prompt, String error) throws IOException {
        while (true) {
            System.out.println(prompt);
            String read = reader.readLine();
            Matcher matcher = pattern.matcher(read);
            if (matcher.find()) return read;
            System.out.println(error);
        }
    }
    public ArrayList<String> getFileLines(String file_location) { // do proper error handling later
        ArrayList<String> res = new ArrayList<String>();
        try {
            File file = new File(file_location);
            Scanner Reader = new Scanner(file);
            while (Reader.hasNextLine()) {
                res.add(Reader.nextLine());
            }
            Reader.close();
        } catch (Exception e) {
            System.out.println("Failed when working with file " + file_location + " with error message: " + e.getMessage());
        }
        return res;
    }
}
