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
            if (card.isFaceUp()) // turn the card over to see the value
                value += card.getPointValue();
            if (card.getValue().equals("A")) {
                aceCount++;
            }
        }

        while (value > 21 && aceCount > 0) {
            value -= 10; //converts an ace from 11 to 1
            aceCount--;
        }
        return value;
    }

    public boolean isBusted() {
        return getValue() > 21;
    }

    public boolean isBlackjack() {
        return getSize() == 2 && getValue() == 21;
    }

    // Display the hand
    public void display() {
        for (Card card : cards) {
            if (card.isFaceUp()) {
                System.out.println(card.getValue() + " of " + card.getSuit());
            } else {
                System.out.println("[Hidden Card]");
            }
        }
        System.out.println("Hand value: " + getValue());
    }
}
