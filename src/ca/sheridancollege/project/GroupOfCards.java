/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;

/**
 * A concrete class that represents any grouping of cards for a Game. HINT, you might want to subclass this more than
 * once. The group of cards has a maximum size attribute which is flexible for reuse.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */
public class GroupOfCards {

    //The group of cards, stored in an ArrayList
    private final ArrayList<BlackJackCard> cards;
    private int size;//the size of the grouping

    public GroupOfCards(int size) {
        this.size = size;
        this.cards = new ArrayList<>();
    }
    
     // Generate a standard 52-card Blackjack deck
    public void generateDeck() {

        cards.clear();

        for (BlackJackCard.Suit suit : BlackJackCard.Suit.values()) {

            for (BlackJackCard.Rank rank : BlackJackCard.Rank.values()) {

                BlackJackCard card = new BlackJackCard(suit, rank);

                addCard(card);
            }
        }
    }
    
    // Add a card to the deck
    public void addCard(BlackJackCard card) {

        if (card != null && cards.size() < size) {
            cards.add(card);
        }
    }

    // Remove and return the top card
    public BlackJackCard draw() {

        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }
    
    //missing functionality added - Garrett
    public int getTotal() {

        int total = 0;
        int aces = 0;

        for (Card card : cards) {

            BlackJackCard blackJackCard = (BlackJackCard) card;
            total += blackJackCard.getValue();

            if (blackJackCard.isAce()) {
                aces++;
            }
        }

        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }

        return total;
    }

    //missing functionality added - Garrett
    public boolean isBust() {

        return getTotal() > 21;
    }
    
    /**
     * A method that will get the group of cards as an ArrayList
     *
     * @return the group of cards.
     */
    public ArrayList<BlackJackCard> getCards() {
        return cards;
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * @return the size of the group of cards
     */
    public int getSize() {
        return size;
    }

    /**
     * @param size the max size for the group of cards
     */
    public void setSize(int size) {
        this.size = size;
    }

}//end class