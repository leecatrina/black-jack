package com.pluralsight;

public class Player {
    //field members
    private String name;
    private Hand hand;

    //constructor
    public Player(String name) {
        this.name = name;
        this.hand = new Hand(); //gives each player a hand
    }
    //getters

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }
    public int getHandValue() {
        return hand.getValue();
    }
    public void showHand() {
        System.out.println(name + "'s hand:");
        hand.display();
    }

    public boolean isBusted() {
        return hand.isBusted();
    }

    public boolean hasBlackjack() {
        return hand.isBlackjack();
    }

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", hand=" + hand +
                '}';
    }
}
