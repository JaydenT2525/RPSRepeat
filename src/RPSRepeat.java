// src/RPSRepeat.java
import java.util.Scanner;

public class RPSRepeat {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String player1 = "";
        String player2 = "";
        String playAgain = "";
        boolean done = false;
        String trash = "";

        do {
            // Input for Player 1
            done = false;
            do {
                System.out.print("Player 1 - Enter your choice (rock, paper, or scissors): ");
                if (in.hasNextLine()) {
                    player1 = in.nextLine().trim().toLowerCase();
                    if (player1.equals("rock") || player1.equals("paper") || player1.equals("scissors")) {
                        done = true;
                    } else {
                        System.out.println("Invalid choice. Please enter rock, paper, or scissors.");
                    }
                } else {
                    trash = in.nextLine();
                    System.out.println("Illegal input: " + trash + ". Please enter a valid choice.");
                }
            } while (!done);

            // Input for Player 2
            done = false;
            do {
                System.out.print("Player 2 - Enter your choice (rock, paper, or scissors): ");
                if (in.hasNextLine()) {
                    player2 = in.nextLine().trim().toLowerCase();
                    if (player2.equals("rock") || player2.equals("paper") || player2.equals("scissors")) {
                        done = true;
                    } else {
                        System.out.println("Invalid choice. Please enter rock, paper, or scissors.");
                    }
                } else {
                    trash = in.nextLine();
                    System.out.println("Illegal input: " + trash + ". Please enter a valid choice.");
                }
            } while (!done);

            // Determine the winner
            if (player1.equals(player2)) {
                System.out.println("It's a tie!");
            } else if ((player1.equals("rock") && player2.equals("scissors")) ||
                    (player1.equals("paper") && player2.equals("rock")) ||
                    (player1.equals("scissors") && player2.equals("paper"))) {
                System.out.println("Player 1 wins!");
            } else {
                System.out.println("Player 2 wins!");
            }

            // Ask to play again
            done = false;
            do {
                System.out.print("Do you want to play again? (yes or no?): ");
                if (in.hasNextLine()) {
                    playAgain = in.nextLine().trim().toLowerCase();
                    if (playAgain.equals("yes") || playAgain.equals("no")) {
                        done = true;
                    } else {
                        System.out.println("Invalid input. Please enter yes or no.");
                    }
                } else {
                    trash = in.nextLine();
                    System.out.println("Illegal input: " + trash + ". Please enter yes or no.");
                }
            } while (!done);
        } while (playAgain.equals("yes"));
    }
}
