package org.twozeroseven;
import java.util.Scanner;  // Import the Scanner class
import java.util.regex.Pattern;

public class Game
{
    private SecretCode codeWord;
    private Player player;
    private String codeType;

    public Game(Player player, String type)
    {
        this.player = player;
        codeWord = requestCode(type);
        codeType = type;
    }

    public SecretCode requestCode(String codeType)
    {
        if(codeType.equals("word"))
        {
            return new LettersCode();
        }
        else if(codeType.equals("number"))
        {
            return new NumbersCode(4);
        }

        return null;
    }

    public boolean playGame()
    {
        System.out.println("Starting game. To undo guess, input /u, and to look at solution, /s");
        String prevGuess = "";
        boolean undo = false;
        boolean not_first = false;
        while(true)
        {
            String input = enterGuess();
            undo = undoGuess(not_first, input, prevGuess);
            if(undo)
                continue;

            if (input.equals("/s")) return showSolution();
            not_first = true;
            prevGuess = input;

            if(input.equals(codeWord.getDecipheredCode()))
            {
                System.out.printf("Nice! you got the correct word: %s\n", input);
                return true;
            }
            String bc = bullsAndCows(input);
            if(bc.equals("invalid"))
                continue;
            System.out.printf("%s: %s\n", input, bullsAndCows(input));

        }
    }

    public String bullsAndCows(String guess)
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

        // checking for repetitions in the guess
        for (int i = 0; i < guess.length(); i++) {
            for (int j = i + 1; j < guess.length(); j++) {
                if (guess.charAt(i) == guess.charAt(j)) {
                    System.out.println("Invalid guess provided. Cannot contain repeated characters");
                    return "invalid";
                }
            }
        }

        int[] nums = new int[100];
        boolean[] found = new boolean[codeWord.getDecipheredCode().length()];

        for(int i = 0; i < 4; i++)
            nums[codeWord.getDecipheredCode().charAt(i)-'0']++;

        int cows = 0;
        int bulls = 0;

        for(int i = 0; i < 4; i++)
        {
            if(codeWord.getDecipheredCode().charAt(i) - guess.charAt(i) == 0)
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

    public String enterGuess()
    {
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Enter guess:");

        String input = scanner.nextLine();  // Read user input
        System.out.println("inputted: " + input);  // Output user input
        return input;
    }

    public boolean undoGuess(boolean not_first, String input, String prevGuess)
    {
        if(input.equals("/u"))
        {
            if (not_first) {
                System.out.printf("your previous guess was: %s\n", prevGuess);
            } else {
                System.out.println("You have not entered a guess yet.");
            }
            return true;
        }
        return false;
    }

    public Boolean showSolution()
    {
        System.out.printf("The secret code word was %s\n", codeWord.getDecipheredCode());
        return false;
    }
}
