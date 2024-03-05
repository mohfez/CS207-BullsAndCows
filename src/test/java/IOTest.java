import org.junit.jupiter.api.Test;
import org.twozeroseven.game.IOManager;

import java.util.ArrayList;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.fail;

public class IOTest
{
    @Test
    public void GetUsernameInputTest()
    {
        // test 1
        assert(Pattern.compile("^\\w+$").matcher("test123").find());

        // test 2
        assert(!Pattern.compile("^\\w+$").matcher("").find());

        // test 3
        assert(!Pattern.compile("^\\w+$").matcher("hello world").find());
    }

    @Test
    public void GetFileLinesTest()
    {
        ArrayList<String> words = new IOManager().getFileLines("src/words.txt");

        for (String word : words)
        {
            assert(word.length() == 4);

            ArrayList<Character> chars = new ArrayList<>();
            for (int i = 0; i < word.length(); i++)
            {
                if (chars.contains(word.charAt(i))) fail("Word is not an isogram: " + word);
                else chars.add(word.charAt(i));
            }
        }
    }
}
