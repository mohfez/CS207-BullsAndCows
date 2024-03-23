import org.junit.jupiter.api.Test;
import org.twozeroseven.game.Constants;
import org.twozeroseven.game.IOManager;
import org.twozeroseven.secret_codes.LettersCode;
import org.twozeroseven.secret_codes.NumbersCode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.fail;

public class AuxillaryTest {

    /*
     ** TESTING IOMANAGER
     */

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

    /*
    ** TESTING LETTERSCODE
     */

    @Test
    public void validWordTest() throws IOException {
        // test 20 times
        for (int j = 0; j < 20; j++) {
            ArrayList<Character> chars = new ArrayList<>();
            String word = new LettersCode(Constants.WORDS_TXT_FILE).getDecipheredCode();

            assert(word.length() == Constants.SECRET_CODE_LENGTH);

            for (int i = 0; i < word.length(); i++) {
                if (chars.contains(word.charAt(i))) fail("Word is not an isogram: " + word);
                else chars.add(word.charAt(i));
            }
        }
    }

    @Test
    public void allValidWordsTest() throws IOException {
        ArrayList<String> words = new IOManager().getFileLines(Constants.WORDS_TXT_FILE);

        for (String word : words) {
            assert(word.length() == Constants.SECRET_CODE_LENGTH);

            ArrayList<Character> chars = new ArrayList<>();
            for (int i = 0; i < word.length(); i++) {
                if (chars.contains(word.charAt(i))) fail("Word is not an isogram: " + word);
                else chars.add(word.charAt(i));
            }
        }
    }

    /*
     ** TESTING NUMBERSCODE
     */

    @Test
    public void validNumberTest() {
        for (int j = 0; j < 20; j++) {
            ArrayList<Character> chars = new ArrayList<>();
            String number = new NumbersCode().getDecipheredCode();

            assert(number.length() == Constants.SECRET_CODE_LENGTH);

            for (int i = 0; i < number.length(); i++) {
                if (chars.contains(number.charAt(i))) fail("Number is not an isogram: " + number);
                else chars.add(number.charAt(i));
            }
        }
    }
}
