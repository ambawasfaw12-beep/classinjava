package folder;
import java.util.Scanner;

public class Guessinggame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int secretNumber = 7;
        int guess;
        int count = 0;
        boolean isGuessing = true;
        System.out.println("*************************");
        System.out.println("Guessing the number game");
        System.out.println("*************************");


        while (isGuessing) {
            System.out.print("Enter you'r guess ");
            guess = scanner.nextInt();

            if (guess == secretNumber) {
                System.out.println("Congra you Got it");
               isGuessing = false;
               System.out.println("It took you " + count + " Guess");
               // break;
            } else if (guess > secretNumber) {
                System.out.println("Too high");
                count++;
            } else if (guess < secretNumber) {
                System.out.println("Too low");
                count++;
            }
        }
        scanner.close();
    }
}
