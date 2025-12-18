// CardGameDemo.java
import java.util.List;

/**
 * Demonstrates basic card game functionality.
 */
public class CardGameDemo {

    public static void main(String[] args) {
        Deck deck = new Deck();
        System.out.println("Deck created with " + deck.size() + " cards.");

        Player p1 = new Player("Alice");
        Player p2 = new Player("Bob");

        deal(deck, List.of(p1, p2), 5);

        System.out.println("\nHands:");
        System.out.println(p1);
        System.out.println(p2);

        System.out.println("\nHigh Card Round:");
        playHighCard(deck, List.of(p1, p2));

        System.out.println("\nCards remaining in deck: " + deck.size());
    }

    private static void deal(Deck deck, List<Player> players, int count) {
        players.forEach(p -> p.hand.clear());
        for (int i = 0; i < count; i++) {
            for (Player p : players) {
                p.hand.add(deck.draw());
            }
        }
    }

    private static void playHighCard(Deck deck, List<Player> players) {
        Player winner = null;
        Card best = null;

        for (Player p : players) {
            Card c = deck.draw();
            System.out.println(p.name + " draws " + c);

            if (best == null || c.compareTo(best) > 0) {
                best = c;
                winner = p;
            }
        }

        System.out.println("Winner: " + winner.name + " with " + best);
    }
}

/**
 * Represents a player.
 */
class Player {
    final String name;
    final Hand hand = new Hand();

    Player(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name + ": " + hand;
    }
}
