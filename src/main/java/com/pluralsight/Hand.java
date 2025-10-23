package com.pluralsight;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    // A Card is dealt to the Hand and the Hand is responsible
// to store the card
    public void deal(Card card) {
        cards.add(card);
    }

    public int getSize() {
        return cards.size();
    }

    // The Hand uses the methods of each card to determine
// the value of each card - and adds up all values
    public int getValue() {
        int value = 0;
        int aceCount = 0;
        for (Card card : cards) {
            card.flip(); // turn the card over to see the value
            value += card.getPointValue();

            if (card.getValue().equals("A")) {
                aceCount++;
            }
            card.flip(); // hide the card again

        }while (value > 21 && aceCount > 0) {
            value -= 10;  // Convert one Ace from 11 to 1
            aceCount--;
        }
        return value;
    }


    public void showHand(String playerName) {
        System.out.print(playerName + "'s hand: ");
        for (Card card : cards) {
            card.flip();  // Show card
            System.out.print(card.getValue() + " of " + card.getSuit() + " | ");
            card.flip();  // Hide again
        }
        System.out.println("Total: " + getValue());
    }
}


