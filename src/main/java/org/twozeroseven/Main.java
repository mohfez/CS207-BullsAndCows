package org.twozeroseven;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Hello world!");
        NumbersCode numbersCode = new NumbersCode(4); // Generates a 4-digit random numbers code
        System.out.println("Random numbers code: " + numbersCode.getDecipheredCode());

        LettersCode lettersCode = new LettersCode(6); // Generates a 6-letter random letters code
        System.out.println("Random letters code: " + lettersCode.getDecipheredCode());

        LettersCode loadedLettersCode = new LettersCode("file.txt"); // Load letters code from file
        System.out.println("Loaded letters code: " + loadedLettersCode.getDecipheredCode());
    }
}