import org.junit.jupiter.api.Test;
import org.twozeroseven.game.IOManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class IOTest {
    @Test
    public void getUsernameInputTest() {
        // test 1
        assert(Pattern.compile("^\\w+$").matcher("test123").find());

        // test 2
        assert(!Pattern.compile("^\\w+$").matcher("").find());

        // test 3
        assert(!Pattern.compile("^\\w+$").matcher("hello world").find());
    }

    @Test
    public void getFileLinesTest() throws IOException {
        ArrayList<String> words = new IOManager().getFileLines("src/file_test.txt");

        assert(words.get(0).equals("test1"));
        assert(words.get(1).equals("test2"));
        assert(words.get(2).equals("test3"));
    }
}
