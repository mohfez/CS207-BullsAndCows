package org.twozeroseven;
import java.util.ArrayList;
import java.util.Scanner;  // Import the Scanner class
import java.util.Random;
import java.util.regex.Pattern;

public class Game
{
    private String codeWord;
    private Player player;
    private String codeType;
    public Game(Player player, String type)
    {
        this.player = player;
        codeWord = requestCode(type);
        codeType = type;
    }
    String requestCode(String codeType)
    {
        SecretCode code = new SecretCode();
        if(codeType.equals("word"))
        {
            code = new LettersCode();
        }
        else if(codeType.equals("number"))
        {
            code = new NumbersCode(4);
        }
        return code.getDecipheredCode();
    }

    public boolean playGame() {
        System.out.println("Starting game. To undo guess, input /u, and to look at solution, /s");
        String prevGuess = "";
        boolean undo = false;
        while(true)
        {
            String input = enterGuess(undo ? prevGuess : "");
            undo = undoGuess(input, prevGuess);
            if(undo)
                continue;

            if (input.equals("/s")) return showSolution();

            if(input.equals(codeWord))
            {
                System.out.printf("Nice! you got the correct word: %s\n", input);
                return true;
            }
            String bc = bullsAndCows(input);
            if(bc.equals("invalid"))
                continue;
            System.out.printf("%s: %s\n", input, bullsAndCows(input));
            prevGuess = input;

        }
    }

    String bullsAndCows(String guess)
    {
        if(guess.length() != 4)
        {
            System.out.println("invalid length. Guess must be length 4");
            return "invalid";
        }

        guess = guess.toLowerCase();

        if (codeType.equals("word")) {
            if (Pattern.compile("[^a-zA-Z]").matcher(guess).find()) {
                System.out.println("Invalid character detected. Only english letters are allowed (a-zA-Z)");
                return "invalid";
            }
        } else if (codeType.equals("number")) {
            if (Pattern.compile("\\D").matcher(guess).find()) {
                System.out.println("Invalid character detected. Only numerical digits are allowed (0-9)");
                return "invalid";
            }
        }

        int[] nums = new int[100];
        boolean[] found = new boolean[codeWord.length()];

        for(int i = 0; i < 4; i++)
            nums[codeWord.charAt(i)-'0']++;

        int cows = 0;
        int bulls = 0;

        for(int i = 0; i < 4; i++)
        {
            if(codeWord.charAt(i) - guess.charAt(i) == 0)
            {
                bulls++;
                found[i] = true;
                nums[guess.charAt(i) - '0']--;
            }
        }
        for(int i = 0; i < 4; i++)
        {
            int num = guess.charAt(i) - '0';
            if(!found[i] && nums[num] > 0)
            {
                cows++;
                nums[num]--;
            }
        }

        return "" + bulls + " bulls, " + cows + " cows";
    }

    String enterGuess(String old)
    {
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Enter guess:");

        String input = scanner.nextLine();  // Read user input
        System.out.println("inputted: " + input);  // Output user input
        return input;
    }

    boolean undoGuess(String input, String prevGuess)
    {
        if(input.equals("/u"))
        {
            if (prevGuess.isEmpty()) {
                System.out.println("You have not enterred a valid previous guess.");
            } else {
                System.out.printf("your previous valid guess was: %s\n", prevGuess);
            }
            return true;
        }
        return false;
    }

    Boolean showSolution()
    {
        System.out.printf("The secret code word was %s\n", codeWord);
        return false;
    }
}
