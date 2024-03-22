import org.junit.jupiter.api.Test;
import org.twozeroseven.game.*;
import org.twozeroseven.secret_codes.SecretCode;
import org.twozeroseven.secret_codes.SecretCodeType;

import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Sprint3Test {
    private static Players players;

    @Test
    public void userStory6Test() throws IOException {
        Game game = new Game(new Player("test"), SecretCodeType.NUMBER, players); //Game type shouldn't matter here. Number is faster to initialise.

        // SCENARIO A
        assert(game.playGame("/solution") == GameStatus.SHOW_SOLUTION) : "didn't show solution"; //returns SHOW_SOLUTION if the solution was shown

        // check if the retrieved solution is the same as the codeWord
        SecretCode sc = new SecretCode();
        sc.setDecipheredCode("12345678");
        game.customGame(sc);
        // SCENARIO A (PT 2)
        assert(game.showSolution().equals("12345678")) : "solution retrieved is not the same as the actual codeWord";

    }

    @Test
    public void userStory13Test() throws IOException {
        ArrayList<testDetails> testList = new ArrayList<testDetails>();

        testList.add(new testDetails("test1", 0));
        testList.add(new testDetails("test2", 3));
        testList.add(new testDetails("test3", 7));
        testList.add(new testDetails("test4", 2));
        testList.add(new testDetails("test5", 4));
        testList.add(new testDetails("test6", 1));
        testList.add(new testDetails("test7", 1));
        testList.add(new testDetails("test8", 2));
        testList.add(new testDetails("test9", 0));
        testList.add(new testDetails("test10", 5));
        testList.add(new testDetails("test11", 1));
        testList.add(new testDetails("test12", 2));
        testList.add(new testDetails("test13", 4));
        testList.add(new testDetails("test14", 2));
        testList.add(new testDetails("test15", 12));

        addToTestFile(testList);
        //ALL for testing purposes, trust me on this.
        sortList(testList); // for comparing.


        //SCENARIO A

        Players players = new Players();
        ArrayList<Player> plyrs = players.getPlayersFromFile("src/test/testPlayers.txt"); //should not throw an error.
        //this simply just fetches the data from the test file.

        ArrayList<Player> lb = players.showLeaderboard(plyrs, false); //testing how the leaderboard is laid out.

        //checking if the ordering of the leaderboard is correct
        for(int i = 0; i < 10; i++) {
            testDetails tD = testList.get(i);
            Player player = lb.get(i);
            System.out.println(tD.user + "," + player.getUsername());
            if(!(player.getUsername().equals(tD.user()) && player.getCodesDeciphered() == tD.codes)) {
                assert(false) : "invalid player found in leaderboard";
            }
        }

        //SCENARIO B

        addToTestFile(new ArrayList<testDetails>());
        lb =  players.getPlayersFromFile("src/test/testPlayers.txt"); //should not throw an error.
        //checking if the empty leaderboard is handled correctly
        System.out.println(players.showLeaderboard(lb, true).size());
        assert(players.showLeaderboard(lb, true).size() == 0) : "leaderboard did not throw an error message when empty.";

    }

    @Test
    public void userStory14Test() throws IOException {
        Game game = new Game(new Player("test"), SecretCodeType.NUMBER, players);
        SecretCode sc = new SecretCode();
        sc.setDecipheredCode("12345678");
        game.customGame(sc);

        //No guess provided, so hints shouldn't work until a guess is given.
        assert(game.getHint().isEmpty()) : "hint was provided although no guess was provided";

        //SCENARIO A TEST
        game.playGame("01234567");
        assert(game.getHint().equals("1_______")) : "1. invalid hint";

        //SCENARIO B TEST
        assert(game.getHint().equals("_2______")) : "2. invalid hint";
        assert(game.getHint().equals("__3_____")) : "3. invalid hint";
        assert(game.getHint().equals("___4____")) : "4. invalid hint";

        //OTHER TESTS:

        game.playGame("12345689");

        //testing if it ignores the previous correct characters (if they are bulls)
        assert(game.getHint().equals("______7_")) : "5. invalid hint";
        assert(game.getHint().equals("_______8")) : "6. invalid hint";
        assert(game.getHint().equals("________")) : "7. invalid hint"; //when all hints are exhausted, the game shouldn't provide any more hints
    }



    //functions for helping with testing.




    private record testDetails(String user, int codes) {}
    public void addToTestFile(ArrayList<testDetails> testList) throws IOException {
        IOManager io = new IOManager();
        ArrayList<String> lines = new ArrayList<>();
        for (testDetails td : testList) {
            lines.add(td.user + " 0 0 0 " + td.codes()*2 + " " + td.codes);
        }
        io.setFileLines("src/test/testPlayers.txt", lines);
    }
    public void sortList(ArrayList<testDetails> testList)
    {
        boolean swap = true;
        while(swap)
        {
            swap = false;
            for(int i = 0; i < testList.size()-1; i++)
            {
                if(testList.get(i).codes < testList.get(i+1).codes)
                {
                    testDetails tmp = testList.get(i);
                    testList.set(i, testList.get(i+1));
                    testList.set(i+1, tmp);
                    swap = true;
                }
            }
        }

        for(testDetails td : testList)
        {
            System.out.println(", td:" + td.codes + "," + td.user);
        }
    }
}
