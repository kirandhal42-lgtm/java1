import java.util.Scanner;
import java.util.Random;

class GuessingGame
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();

        int number = ran.nextInt(10)+1;
        int guess;

        System.out.println("Welcome to the guess game");
        System.out.println("Guess Number between 1 to 10");

        guess = sc.nextInt();
        if(guess == number)
        {
            System.out.println("you guessed the right number");
        }
        else if(guess>number)
        {
            System.out.println("too high to be the number!! better luck next time");
        }
        else
        {
            System.out.println("too low to be the number!! better luck next time");
        }
    }
}