import org.junit.jupiter.api.Test;
import org.twozeroseven.game.Constants;
import org.twozeroseven.secret_codes.NumbersCode;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.fail;

public class NumbersCodeTest {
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
