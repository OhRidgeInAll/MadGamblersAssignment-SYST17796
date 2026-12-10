/**
 * SYST 17796 Project.
 */
package ca.sheridancollege.project;

/**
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

    public static final int STAND_VALUE = 17;

    public static final int OPENING_HAND_SIZE = 2;

    public static final int BLACKJACK_TOTAL = 21;

    private Deck deck;              // the shoe for the current hand
    private Hand playerHand;        // the gambler's cards
    private Hand dealerHand;        // the dealer's cards
    private Profile player;         // the gambler at this table (see contract)
    private RoundPhase phase;       // where the hand currently is
    private PlayerAction lastAction;
    private boolean doubledDown;    // true once the player has doubled this hand
    private boolean holeCardHidden; // the dealer's second card stays face down


    public BlackJack() {
        super("Blackjack");
        this.phase = RoundPhase.TABLE_READY;
        this.holeCardHidden = true;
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

    /**
     * if true don't display, this just checks for the gui's sake where we're at in the round
     */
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

    public static boolean dealerShouldHit(int total) {
        return total < STAND_VALUE;
    }


    public boolean dealerShouldHit() {
        if (dealerHand == null) {
            throw new IllegalStateException("The dealer has no hand yet.");
        }
        return dealerShouldHit(dealerHand.getTotal());
    }

    //TODO(ADAM): play logic
    @Override
    public void play() {
        throw new UnsupportedOperationException(
                "TODO(Adam): seat players, take wagers and loop hands.");
    }

    //TODO(ADAM): outcome logic
    @Override
    public void declareWinner() {
        throw new UnsupportedOperationException(
                "TODO(Adam): compare hands and pay out win/loss/push.");
    }

    
    private void transitionTo(RoundPhase next) {
        // ordinal() can see order of an enum. this just means if the phase is before this phase you cant go that way.
        // I don't work with enums a lot but i think this is the most concise way to do it?
        if (next.ordinal() <= phase.ordinal()) {
            throw new IllegalStateException(
                    "Cannot move the hand from " + phase + " back to " + next + ".");
        }
        this.phase = next;
    }

}
