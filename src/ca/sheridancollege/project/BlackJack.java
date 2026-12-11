/**
 * SYST 17796 Project.
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/*
 * Master class - This is the blackjack table
 * Teamwork ownership breakdown:
 * Garrett - this class: deal, player turn, dealer turn, resetting table, *UC 3, 4, 6, and part of 9*
 * Kelechi - card values and hands
 * Adam - play(): seating, wagers, starting and ending session
 *      - declareWinner() win/loss, push, payout
 * Lucas - draw from this class getters for frontend
 *
 * @author Garrett Holland
 */
public class BlackJack extends Game {

    public static final int DEALER_STAND_TOTAL = 17;
    public static final int OPENING_HAND_SIZE = 2;
    public static final int BLACKJACK_TOTAL = 21;

    private Deck deck;
    private Hand playerHand;
    private Hand dealerHand;
    private Profile player;
    private RoundPhase phase;
    private PlayerAction lastAction;
    private boolean doubledDown;
    private boolean holeCardHidden;
    
    private double wager;

    public BlackJack() {
        super("Blackjack");
        phase = RoundPhase.TABLE_READY;
        holeCardHidden = true;
    }

    public RoundPhase getPhase() {
        return phase;
    }

    public Profile getPlayer() {
        return player;
    }

    public Hand getPlayerHand() {
        return playerHand;
    }

    public Hand getDealerHand() {
        return dealerHand;
    }

    public boolean isHoleCardHidden() {
        return holeCardHidden;
    }

    public PlayerAction getLastAction() {
        return lastAction;
    }

    public boolean isDoubledDown() {
        return doubledDown;
    }

    /**
     * This is essentially player priority. When the player is allowed to make input vs the game logic resolving
     */
    public boolean isPlayerTurn() {
        return phase.isPlayerTurn();
    }

    public boolean isHandInProgress() {
        return phase != RoundPhase.TABLE_READY && phase != RoundPhase.ROUND_OVER;
    }

    public boolean isPlayerBust() {
        return playerHand != null && playerHand.isBust();
    }

    public boolean isPlayerBlackjack() {
        return playerHand != null && isNaturalBlackjack(playerHand);
    }

    /**
     * Dealer policy: hit on 16 or less, stand on 17 or more (UC 6.1, 6.2).
     */
    public static boolean dealerShouldHit(int total) {
        return total < DEALER_STAND_TOTAL;
    }

    public boolean dealerShouldHit() {
        if (dealerHand == null) {
            throw new IllegalStateException("The dealer has no hand yet.");
        }
        return dealerShouldHit(dealerHand.getTotal());
    }

    public void startHand(Profile player) {
        if (player == null) {
            throw new IllegalArgumentException("A hand needs a seated player.");
        }
        if (isHandInProgress()) {
            throw new IllegalStateException(
                    "The previous hand is still in progress (" + phase + ").");
        }

        clearTable();
        this.player = player;
        transitionTo(RoundPhase.DEALING);

        for (int dealt = 0; dealt < OPENING_HAND_SIZE; dealt++) {
            playerHand.addCard(deck.draw());
            dealerHand.addCard(deck.draw());
        }

        if (isPlayerBlackjack()) {
            settle();
        } else {
            transitionTo(RoundPhase.PLAYER_TURN);
        }
    }

    public void playerHit() {
        requirePlayerTurn();
        playerHand.addCard(deck.draw());
        lastAction = PlayerAction.HIT;

        if (playerHand.isBust()) {
            settle();
        }
    }

    public void playerStand() {
        requirePlayerTurn();
        lastAction = PlayerAction.STAND;
        transitionTo(RoundPhase.DEALER_TURN);
    }
    
    public boolean canDoubleWager (){
        if (player.getBalance() >= wager*2) {
            return true;
        }
        return false;
    }

    public void playerDoubleDown() {
        requirePlayerTurn();
        if (!isFirstAction()) {
            throw new IllegalStateException(
                    "Double down is only available on the first action of a hand.");
        }
        if (!canDoubleWager()) {
            throw new IllegalStateException(
                    "Seems you're a little short on cash.");
        }

        wager *= 2;
        playerHand.addCard(deck.draw());
        doubledDown = true;
        lastAction = PlayerAction.DOUBLE_DOWN;

        if (playerHand.isBust()) {
            settle();
        } else {
            transitionTo(RoundPhase.DEALER_TURN);
        }
    }

    /**
     * The legal actions right now, view drives buttons from here Lucas
     */
    public List<PlayerAction> getAvailableActions() {
        if (!isPlayerTurn()) {
            return Collections.emptyList();
        }

        List<PlayerAction> actions = new ArrayList<>();
        actions.add(PlayerAction.HIT);
        actions.add(PlayerAction.STAND);
        if (isFirstAction() && canDoubleWager()) {
            actions.add(PlayerAction.DOUBLE_DOWN);
        }
        return Collections.unmodifiableList(actions);
    }

    public void clearTable() {
        playerHand = new Hand();
        dealerHand = new Hand();
        deck = new Deck();
        deck.shuffle();
        lastAction = null;
        doubledDown = false;
        holeCardHidden = true;
        phase = RoundPhase.TABLE_READY;
    }

    /**
     * TODO(ADAM): seat the gambler, take and validate the wager, then loop hands
     * (UC 1, 2, 7, 8, 9).
     */
    @Override
    public void play() {
        // LUCAS TODO: Implement title screen and inputs and all that such
         
        Scanner SCANNER = new Scanner(System.in);
        
        System.out.println("\nEnter player name: ");
        String name = SCANNER.nextLine();
        player = new Profile(name);
        
        boolean done = false;
        
        while (done != true) {
            System.out.println("\nCurrent profile balance: " + player.getBalance());

            System.out.println("\nEnter wager (as floating point): ");
            wager = SCANNER.nextDouble();
            
            // Dealing and displaying cards
            startHand(player);
            
            
            
            List<PlayerAction> actions = getAvailableActions();
            
            
        }
        
        SCANNER.close();
    }

    /**
     * TODO(ADAM): compare the hands and pay out win/loss/push (UC 7.1 - 7.3).
     * By the time this runs the phase is SETTLING and the hole card is shown.
     */
    @Override
    public void declareWinner() {
        throw new UnsupportedOperationException(
                "TODO(Adam): compare hands and pay out win/loss/push.");
    }

    private boolean isFirstAction() {
        return !doubledDown
                && lastAction == null
                && playerHand.getCards().size() == OPENING_HAND_SIZE;
    }

    private void settle() {
        holeCardHidden = false;
        transitionTo(RoundPhase.SETTLING);
    }

    private static boolean isNaturalBlackjack(Hand hand) {
        return hand.getTotal() == BLACKJACK_TOTAL
                && hand.getCards().size() == OPENING_HAND_SIZE;
    }

    private void requirePlayerTurn() {
        if (!isPlayerTurn()) {
            throw new IllegalStateException(
                    "The player cannot act during " + phase + ".");
        }
    }

    // hands only run forward, so a backwards move is a bug
    private void transitionTo(RoundPhase next) {
        // ordinal() can see order of an enum. this just means if the phase is before this phase you cant go that way.
        // I don't work with enums a lot but i think this is the most concise way to do it?
        if (next.ordinal() <= phase.ordinal()) {
            throw new IllegalStateException(
                    "Cannot move the hand from " + phase + " back to " + next + ".");
        }
        this.phase = next;
    }

}//end class
