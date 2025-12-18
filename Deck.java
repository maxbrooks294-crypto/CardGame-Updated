// DeckAndHand.java
import java.util.*;

/**
 * Represents a standard 52-card deck.
 */
public class Deck {

    private final List<Card> cards = new ArrayList<>();
    private final Random random = new Random();

    public Deck() {
        reset();
    }

    /**
     * Reset deck to full 52 cards and shuffle.
     */
    public final void reset() {
        cards.clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(rank, suit));
            }
        }
        shuffle();
    }

    public void shuffle() {
        Collections.shuffle(cards, random);
    }

    public Card draw() {
        return cards.isEmpty() ? null : cards.remove(cards.size() - 1);
    }

    public int size() {
        return cards.size();
    }
}

/**
 * Represents a player's hand of cards.
 */
class Hand {

    private final List<Card> cards = new ArrayList<>();

    public void add(Card card) {
        if (card != null) cards.add(card);
    }

    public void clear() {
        cards.clear();
    }

    public int size() {
        return cards.size();
    }

    public Card highestCard() {
        return cards.isEmpty() ? null : Collections.max(cards);
    }

    @Override
    public String toString() {
        if (cards.isEmpty()) return "[empty]";
        return String.join(", ", cards.stream().map(Card::toString).toList());
    }
}
