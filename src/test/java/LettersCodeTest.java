import org.junit.jupiter.api.Test;
import org.twozeroseven.game.Constants;
import org.twozeroseven.game.IOManager;
import org.twozeroseven.secret_codes.LettersCode;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.fail;

public class LettersCodeTest {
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
}
