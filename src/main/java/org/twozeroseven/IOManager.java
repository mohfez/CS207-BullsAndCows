package org.twozeroseven;
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
public class IOManager {
    public IOManager() {}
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
