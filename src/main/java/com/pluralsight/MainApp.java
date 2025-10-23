package com.pluralsight;

import com.sun.jdi.Value;

import java.util.Scanner;

public class MainApp {
    public static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Deck deck = new Deck();
        Hand player1hand = new Hand();
        Hand player2hand = new Hand();


        homeScreen();
        System.out.print("Please enter player 1's name: ");
        String player1Name = scanner.nextLine();//dot notation

        System.out.print("Please enter player 2's name: ");
        String player2Name = scanner.nextLine(); //dot notation

        deck.shuffle();
// deal 5 cards
        for (int i = 0; i < 2; i++) {
// get a card from the deck
            Card card = deck.deal();
// deal that card to the hand
            player1hand.deal(card);
            player2hand.deal(card);
        }
        int player1Score = player1hand.getValue();
        int player2Score = player2hand.getValue();

        System.out.println(player1Name + ", hand is worth " + player1Score);
        System.out.println(player2Name + ", hand is worth " + player2Score);

        determineWinner(player1Name, player1Score, player2Name, player2Score);
        scanner.close();

    }
    public static void determineWinner(String player1Name, int player1Score,
                                       String player2Name, int player2Score) {
        boolean player1Bust = player1Score > 21;
        boolean player2Bust = player2Score > 21;

        System.out.println("\n=== RESULTS ===");

        if (player1Bust && player2Bust) {
            System.out.println("Both players bust! No winner.");
        } else if (player1Bust) {
            System.out.println(player2Name + " wins! " + player1Name + " busted.");
        } else if (player2Bust) {
            System.out.println(player1Name + " wins! " + player2Name + " busted.");
        } else if (player1Score > player2Score) {
            System.out.println(player1Name + " wins with " + player1Score + "!");
        } else if (player2Score > player1Score) {
            System.out.println(player2Name + " wins with " + player2Score + "!");
        } else {
            System.out.println("It's a tie! Both have " + player1Score);
        }
    }

public static void players(){
    System.out.println("How many players will be participating: ");
}

    public static void homeScreen() {
           System.out.println("Welcome to blackjack");
           System.out.println("Hope you're ready to lose some money");
           System.out.println("Or go home a Millionaire");
           System.out.println("Let's blackjack");
        System.out.println();
    }

}