import java.util.Scanner;

public class DeckOfCards {

    // Initialize deck
    public static String[] initializeDeck() {

        String[] suits = {
            "Hearts", "Diamonds", "Clubs", "Spades"
        };

        String[] ranks = {
            "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "Jack", "Queen",
            "King", "Ace"
        };

        int numberOfCards = suits.length * ranks.length;

        String[] deck = new String[numberOfCards];

        int index = 0;

        for (int i = 0; i < suits.length; i++) {

            for (int j = 0; j < ranks.length; j++) {

                deck[index] = ranks[j] + " of " + suits[i];

                index++;
            }
        }

        return deck;
    }

    // Shuffle deck
    public static String[] shuffleDeck(String[] deck) {

        int numberOfCards = deck.length;

        for (int i = 0; i < numberOfCards; i++) {

            int randomCardNumber =
                    i + (int) (Math.random() * (numberOfCards - i));

            String temporary = deck[i];

            deck[i] = deck[randomCardNumber];

            deck[randomCardNumber] = temporary;
        }

        return deck;
    }

    // Distribute cards equally among players
    public static String[][] distributeCards(
            String[] deck, int numberOfPlayers, int cardsPerPlayer) {

        int totalCards = numberOfPlayers * cardsPerPlayer;

        if (numberOfPlayers <= 0 || cardsPerPlayer <= 0
                || totalCards > deck.length) {

            return null;
        }

        String[][] players =
                new String[numberOfPlayers][cardsPerPlayer];

        int index = 0;

        for (int i = 0; i < numberOfPlayers; i++) {

            for (int j = 0; j < cardsPerPlayer; j++) {

                players[i][j] = deck[index];

                index++;
            }
        }

        return players;
    }

    // Display player cards
    public static void displayPlayers(String[][] players) {

        for (int i = 0; i < players.length; i++) {

            System.out.println("\nPlayer " + (i + 1) + ":");

            for (int j = 0; j < players[i].length; j++) {

                System.out.println(players[i][j]);
            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int numberOfPlayers = scanner.nextInt();

        System.out.print("Enter number of cards per player: ");
        int cardsPerPlayer = scanner.nextInt();

        String[] deck = initializeDeck();

        shuffleDeck(deck);

        String[][] players = distributeCards(
                deck, numberOfPlayers, cardsPerPlayer);

        if (players == null) {

            System.out.println("Invalid distribution.");

            System.out.println("Maximum available cards: 52");

        } else {

            displayPlayers(players);
        }

        scanner.close();
    }
}