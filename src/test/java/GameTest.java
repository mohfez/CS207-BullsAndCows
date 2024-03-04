import org.junit.jupiter.api.Test;
import org.twozeroseven.Game;

public class GameTest
{
    @Test
    public void RequestCodeTest()
    {
        assert(new Game(null, "non-existent").requestCode("non-existent") == null);
        assert(new Game(null, "number").requestCode("number") != null);
        assert(new Game(null, "word").requestCode("word") != null);
    }
}
