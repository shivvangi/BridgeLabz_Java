package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: RockPaperScissors
 *
 * Explanation:
 * This program allows the user to play a specified number of Rock-Paper-Scissors games against the computer.
 * The getComputerChoice() method uses Math.random() to generate one of three choices: Rock, Paper, or Scissors.
 * The findWinner() method compares the numeric choices, applies the game rules, and returns Player, Computer, or Draw.
 * The main() method accepts the number of games, validates it, and uses a for loop to play each game.
 * For every round, it accepts and validates the player's choice, generates the computer's choice, determines the winner, updates the win or draw counters, and displays both choices and the round result.
 * After all rounds, the program displays player wins, computer wins, draws, and each side's win percentage calculated using the total number of games.
 * Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class RockPaperScissors {

    // Generate a random computer choice: 0 = Rock, 1 = Paper, 2 = Scissors
    public static int getComputerChoice() {
        return (int) (Math.random() * 3);
    }

    // Decide the winner of one game
    public static String findWinner(int player, int computer) {
        if (player == computer) return "Draw";
        if ((player == 0 && computer == 2) ||
                (player == 1 && computer == 0) ||
                (player == 2 && computer == 1)) {
            return "Player";
        }
        return "Computer";
    }

    // Convert a numeric choice into its display name
    public static String getChoiceName(int choice) {
        String[] choices = {"Rock", "Paper", "Scissors"};
        return choices[choice];
    }

    // Calculate total wins and win percentages
    public static String[][] calculateStatistics(int playerWins, int computerWins, int draws, int totalGames) {
        String[][] stats = new String[3][2];
        stats[0][0] = "Player";
        stats[0][1] = String.valueOf(playerWins);
        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[2][0] = "Draws";
        stats[2][1] = String.valueOf(draws);
        return stats;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask how many games should be played
        System.out.print("Enter the number of games: ");
        int games = sc.nextInt();

        // Validate the number of games
        if (games <= 0) {
            System.out.println("Number of games must be positive.");
            sc.close();
            return;
        }

        int playerWins = 0, computerWins = 0, draws = 0;

        // Display the choice mapping before starting the games
        System.out.println("0 = Rock, 1 = Paper, 2 = Scissors");

        // Play the requested number of games
        for (int i = 1; i <= games; i++) {
            System.out.print("Game " + i + " - Enter your choice (0, 1, 2): ");
            int player = sc.nextInt();

            // Validate the player's choice
            if (player < 0 || player > 2) {
                System.out.println("Invalid choice. This game is not counted.");
                i--;
                continue;
            }

            // Generate the computer choice and decide the winner
            int computer = getComputerChoice();
            String winner = findWinner(player, computer);

            // Update the appropriate game counter
            if (winner.equals("Player")) playerWins++;
            else if (winner.equals("Computer")) computerWins++;
            else draws++;

            // Display the choices and result for this game
            System.out.println("You: " + getChoiceName(player) +
                    " | Computer: " + getChoiceName(computer) +
                    " | Result: " + winner);
        }

        // Calculate and display the win statistics
        System.out.println("\nPlayer wins: " + playerWins);
        System.out.println("Computer wins: " + computerWins);
        System.out.println("Draws: " + draws);
        System.out.printf("Player win percentage: %.2f%%%n", playerWins * 100.0 / games);
        System.out.printf("Computer win percentage: %.2f%%%n", computerWins * 100.0 / games);

        // Close the Scanner object
        sc.close();
    }
}