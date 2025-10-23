package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        homeScreen();

        // STEP 1: Ask for number of players
        System.out.print("How many players will be participating? ");
        int numPlayers = scanner.nextInt();
        scanner.nextLine();  // Clear the buffer

        // STEP 2: Create ArrayLists to store names and hands
        ArrayList<String> playerNames = new ArrayList<>();
        ArrayList<Hand> playerHands = new ArrayList<>();

        // STEP 3: Get each player's name and create their hand
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter player " + (i + 1) + "'s name: ");
            String name = scanner.nextLine();
            playerNames.add(name);
            playerHands.add(new Hand());
        }

        // STEP 4: Create and shuffle deck
        Deck deck = new Deck();
        deck.shuffle();

        // STEP 5: Deal 2 cards to each player
        System.out.println("\nDealing cards...\n");
        for (int i = 0; i < 2; i++) {
            for (Hand hand : playerHands) {
                hand.deal(deck.deal());
            }
        }

        // STEP 6: Show everyone's hand
        System.out.println("=== HANDS ===");
        for (int i = 0; i < numPlayers; i++) {
            int score = playerHands.get(i).getValue();
            String bustStatus = (score > 21) ? " (BUST!)" : "";
            System.out.println(playerNames.get(i) + ": " + score + bustStatus);
        }

        // STEP 7: Determine winner
        findWinner(playerNames, playerHands);

        scanner.close();
    }

    public static void findWinner(ArrayList<String> names, ArrayList<Hand> hands) {
        int bestScore = 0;
        String winner = "";
        int winnerCount = 0;

        // Find the highest score that's 21 or under
        for (int i = 0; i < names.size(); i++) {
            int score = hands.get(i).getValue();

            if (score <= 21) {  // Only consider non-bust hands
                if (score > bestScore) {
                    // New best score!
                    bestScore = score;
                    winner = names.get(i);
                    winnerCount = 1;
                } else if (score == bestScore) {
                    // Tie with current best
                    winnerCount++;
                    winner += " and " + names.get(i);
                }
            }
        }

        // Display results
        System.out.println("\n=== RESULTS ===");
        if (bestScore == 0) {
            System.out.println("Everyone busted! No winner. 💥");
        } else if (winnerCount == 1) {
            if (bestScore == 21) {
                System.out.println("🎉 BLACKJACK! " + winner + " wins with 21! 🎉");
            } else {
                System.out.println("🏆 " + winner + " wins with " + bestScore + "! 🏆");
            }
        } else {
            System.out.println("🤝 It's a tie! " + winner + " all have " + bestScore + "!");
        }
    }

    public static void homeScreen() {
        System.out.println("╔════════════════════════════════╗");
        System.out.println("║   Welcome to BLACKJACK! 🃏     ║");
        System.out.println("╚════════════════════════════════╝");
        System.out.println("Hope you're ready to lose some money");
        System.out.println("Or go home a Millionaire!");
        System.out.println();
    }
}
