import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rnd = new Random();
        String playAgain;

        do {
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int roll = die1 + die2;

            System.out.println("You rolled: " + die1 + " + " + die2 + " = " + roll);

            if (roll == 2 || roll == 3 || roll == 12) {
                System.out.println("Craps! You crapped out. You lose.");
            } else if (roll == 7 || roll == 11) {
                System.out.println("Natural! You win!");
            } else {
                int point = roll;
                System.out.println("The point is " + point + ". Keep rolling!");

                boolean gameOver = false;
                while (gameOver == false) {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(ff6) + 1;
                    roll = die1 + die2;

                    System.out.println("You rolled: " + die1 + " + " + die2 + " = " + roll);

                    if (roll == 7) {
                        System.out.println("Rolled a 7. You lose!");
                        gameOver = true;
                    } else if (roll == point) {
                        System.out.println("Made the point! You win!");
                        gameOver = true;
                    } else {
                        System.out.println("Trying for point " + point + "...");
                    }
                }
            }

            do {
                System.out.print("Play again? [Y/N]: ");
                playAgain = scanner.nextLine();
                if (!playAgain.equalsIgnoreCase("Y") && !playAgain.equalsIgnoreCase("N")) {
                    System.out.println("Invalid input. Please enter Y or N.");
                }
            } while (!playAgain.equalsIgnoreCase("Y") && !playAgain.equalsIgnoreCase("N"));

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("Thanks for playing!");
    }
}
