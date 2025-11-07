import java.util.Random;
import java.util.Scanner;

public class DieRoller {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        boolean playAgain = true;

        System.out.println("Welcome to the Die Roller!");

        while (playAgain) {
            int rollCount = 0;
            int die1, die2, die3;

            System.out.printf("%-5s %-5s %-5s %-5s %-5s\n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("--------------------------------------");

            // keep rolling until triple
            do {
                rollCount++;
                die1 = rand.nextInt(6) + 1;
                die2 = rand.nextInt(6) + 1;
                die3 = rand.nextInt(6) + 1;
                int sum = die1 + die2 + die3;

                System.out.printf("%-5d %-5d %-5d %-5d %-5d\n", rollCount, die1, die2, die3, sum);
            } while (!(die1 == die2 && die2 == die3));

            // input validation loop
            while (true) {
                System.out.print("\nWould you like to roll again? (Y/N): ");
                String response = input.next().trim().toUpperCase();

                if (response.equals("Y")) {
                    playAgain = true;
                    break; // valid input, continue
                } else if (response.equals("N")) {
                    playAgain = false;
                    System.out.println("Thanks for playing Die Roller!");
                    break; // valid input, exit
                } else {
                    System.out.println("Error: Invalid input. Please enter only 'Y' or 'N'.");
                }
            }
        }

        input.close();
    }
}