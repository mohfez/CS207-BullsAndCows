import org.junit.jupiter.api.Test;
import org.twozeroseven.secret_codes.NumbersCode;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.fail;

public class NumbersCodeTest
{
    @Test
    public void NumberTest()
    {
        ArrayList<Character> chars = new ArrayList<>();
        String number = new NumbersCode().getDecipheredCode();

        assert(number.length() == 4);

        for (int i = 0; i < number.length(); i++)
        {
            if (chars.contains(number.charAt(i))) fail("Number is not an isogram: " + number);
            else chars.add(number.charAt(i));
        }
    }
}
