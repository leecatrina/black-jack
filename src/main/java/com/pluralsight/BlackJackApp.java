package com.pluralsight;

import com.pluralsight.Card;

import java.util.ArrayList;
import java.util.Scanner;


public class BlackJackApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Welcome to BlackJack =====\n");

        //play again loop
        boolean playAgain = true;
        while (playAgain) {
            playGame(scanner);  // Play one round

            System.out.print("\nPlay again? (Y/N): ");
            String answer = scanner.nextLine().trim().toUpperCase();

            if (answer.equals("Y")) {
                playAgain = true;
            } else if (answer.equals("N")) {
                playAgain = false;
            } else {
                System.out.println("Invalid input. Please enter Y or N. ");
                playAgain = true;
            }
        }

        System.out.println("\nThanks for playing!");
    }
    private static void playGame(Scanner scanner) {


        // Create deck and shuffle
        Deck deck = new Deck();
        deck.shuffle();

        // Get player name
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // Create player and dealer
        Player player = new Player(name);
        Player dealer = new Player("Dealer");

        // Deal 2 cards to player (both face-up)
        for (int i = 0; i < 2; i++) {
            Card card = deck.deal();
            card.flip();
            player.getHand().deal(card);
        }

        // Deal 2 cards to dealer (1 face-up, 1 face-down)
        Card dealerCard1 = deck.deal();
        dealerCard1.flip();
        dealer.getHand().deal(dealerCard1);

        Card dealerCard2 = deck.deal();
        dealer.getHand().deal(dealerCard2);

        // Show initial hands
        System.out.println("\n=== Initial Deal ===");
        System.out.println();
        player.showHand();
        System.out.println();
        dealer.showHand();

        // Check for blackjack
        if (player.hasBlackjack()) {
            System.out.println("\n🎉 Blackjack! You win!");
            return;
        }

        // Player's turn
        while (true) {
            System.out.print("\nHit or Stand? (H/S): ");
            String choice = scanner.nextLine().trim().toUpperCase();

            if (choice.equals("S")) {
                System.out.println("You stand.");
                break;
            } else if (choice.equals("H")) {
                Card newCard = deck.deal();
                newCard.flip();
                player.getHand().deal(newCard);
                player.showHand();

                if (player.isBusted()) {
                    System.out.println("\n💥 Busted! Dealer wins.");
                    return;
                }
            }
        }

        // Dealer's turn
        System.out.println("\n=== Dealer's Turn ===");
        dealerCard2.flip();
        dealer.showHand();

        while (dealer.getHandValue() < 17) {
            System.out.println("\nDealer hits...");
            Card dealerCard = deck.deal();
            dealerCard.flip();
            dealer.getHand().deal(dealerCard);
            dealer.showHand();
        }

        if (dealer.isBusted()) {
            System.out.println("\n💥 Dealer busted! You win!");
            return;
        }

        System.out.println("\nDealer stands at " + dealer.getHandValue());

        // Determine winner
        System.out.println("\n=== Final Results ===");
        int playerValue = player.getHandValue();
        int dealerValue = dealer.getHandValue();

        if (playerValue > dealerValue) {
            System.out.println("🎉 You Win! " + playerValue + " beats " + dealerValue);
        } else if (playerValue < dealerValue) {
            System.out.println("😞 Dealer Wins. " + dealerValue + " beats " + playerValue);
        } else {
            System.out.println("🤝 It's a tie at " + playerValue);
        }
    }
}