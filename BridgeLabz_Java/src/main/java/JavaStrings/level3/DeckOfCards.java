package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: DeckOfCards
 *
 * Explanation:
 * This program creates a standard deck of 52 playing cards, shuffles it, and distributes a requested number of cards among players.
 * The suits array stores Hearts, Diamonds, Clubs, and Spades, while the ranks array stores values from 2 through Ace.
 * The initializeDeck() method combines every rank with every suit and returns a String array in which each element represents one card.
 * The shuffleDeck() method uses the Fisher-Yates approach: it visits each deck position, selects a random position from the remaining cards, and swaps the two cards.
 * The distributeCards() method checks that the requested card count is between 1 and 52, the player count is positive, and the cards can be divided equally among the players.
 * It then creates a two-dimensional String array and deals cards in round-robin order so that each player receives the same number of cards.
 * The printPlayers() method displays every player's cards, while the main() method accepts the distribution details, calls the methods, displays the result, and closes the Scanner object.
 */

import java.util.Scanner;

public class DeckOfCards {

    // Create and return a complete deck of 52 cards
    public static String[] initializeDeck(String[] suits, String[] ranks) {
        int numberOfCards = suits.length * ranks.length;
        String[] deck = new String[numberOfCards];
        int index = 0;

        // Combine every rank with every suit
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }
        return deck;
    }

    // Shuffle the deck using the Fisher-Yates shuffle algorithm
    public static String[] shuffleDeck(String[] deck) {

        // Visit each card and swap it with a random card from the remaining section
        for (int i = 0; i < deck.length; i++) {
            int randomCardNumber = i + (int) (Math.random() * (deck.length - i));

            // Swap the current card with the randomly selected card
            String temporary = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temporary;
        }
        return deck;
    }

    // Distribute the requested number of cards equally among the players
    public static String[][] distributeCards(String[] deck, int numberOfCards, int numberOfPlayers) {

        // Check whether the requested distribution is possible
        if (numberOfCards <= 0 || numberOfCards > deck.length ||
                numberOfPlayers <= 0 || numberOfCards % numberOfPlayers != 0) {
            return null;
        }

        // Create one row for each player and one column for each card
        int cardsPerPlayer = numberOfCards / numberOfPlayers;
        String[][] players = new String[numberOfPlayers][cardsPerPlayer];

        // Deal the requested cards in round-robin order
        int cardIndex = 0;
        for (int card = 0; card < cardsPerPlayer; card++) {
            for (int player = 0; player < numberOfPlayers; player++) {
                players[player][card] = deck[cardIndex++];
            }
        }
        return players;
    }

    // Display the cards held by every player
    public static void printPlayers(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("\nPlayer " + (i + 1) + ":");
            for (String card : players[i]) {
                System.out.println(card);
            }
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept the distribution details
        Scanner sc = new Scanner(System.in);

        // Define the four suits and thirteen ranks of a standard deck
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10",
                "Jack", "Queen", "King", "Ace"};

        // Create and shuffle the complete deck
        String[] deck = initializeDeck(suits, ranks);
        shuffleDeck(deck);

        // Accept the number of cards and number of players
        System.out.print("Enter the number of cards to distribute: ");
        int numberOfCards = sc.nextInt();

        System.out.print("Enter the number of players: ");
        int numberOfPlayers = sc.nextInt();

        // Distribute the cards when the requested values are valid
        String[][] players = distributeCards(deck, numberOfCards, numberOfPlayers);

        // Display the players' cards or an error message
        if (players == null) {
            System.out.println("Distribution is not possible. Use 1-52 cards and a positive player count that divides the card count.");
        } else {
            printPlayers(players);
        }

        // Close the Scanner object
        sc.close();
    }
}