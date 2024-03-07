import org.junit.jupiter.api.Test;
import org.twozeroseven.game.Constants;
import org.twozeroseven.game.IOManager;
import org.twozeroseven.secret_codes.LettersCode;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.fail;

public class LettersCodeTest {
    @Test
    public void validWordTest() {
        ArrayList<Character> chars = new ArrayList<>();
        String word = new LettersCode(Constants.WORDS_TXT_FILE).getDecipheredCode();

        assert(word.length() == 4);

        for (int i = 0; i < word.length(); i++) {
            if (chars.contains(word.charAt(i))) fail("Word is not an isogram: " + word);
            else chars.add(word.charAt(i));
        }
    }

    @Test
    public void allValidWordsTest() {
        ArrayList<String> words = new IOManager().getFileLines(Constants.WORDS_TXT_FILE);

        for (String word : words) {
            assert(word.length() == 4);

            ArrayList<Character> chars = new ArrayList<>();
            for (int i = 0; i < word.length(); i++) {
                if (chars.contains(word.charAt(i))) fail("Word is not an isogram: " + word);
                else chars.add(word.charAt(i));
            }
        }
    }
}
