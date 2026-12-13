/**
 * SYST 17796 Project.
 */
package ca.sheridancollege.project;

import ca.sheridancollege.project.jframe.WindowManager;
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
 * @author Garrett Holland, Adam Babister, Lucas Brdar, Kelechi Anele
 */
public class BlackJack extends Game {

    public static final int DEALER_STAND_TOTAL = 17;
    public static final int OPENING_HAND_SIZE = 2;
    public static final int BLACKJACK_TOTAL = 21;
    public Profile player;

    private GroupOfCards deck;
    private GroupOfCards playerHand;
    private GroupOfCards dealerHand;
    private RoundPhase phase;
    private PlayerAction lastAction;
    private boolean doubledDown;
    private boolean holeCardHidden;
    private boolean active = false;
    
    private double wager;

    public BlackJack() {
        super("Blackjack");
        phase = RoundPhase.TABLE_READY;
        holeCardHidden = true;
    }

    public RoundPhase getPhase() {
        return phase;
    }
    
    public double getWager() {
        return this.wager;
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    public void setActive(boolean activeness) {
        this.active = activeness;
    }
    
    public void setWager(double newWager) {
        if (player == null) { throw new IllegalArgumentException("NO PLAYER! (This is a problem)"); }
        
        // Maybe temporary code that just throws an exception
        // if I have time I may do other methods of validation
        if (newWager <= 0 || newWager > player.getBalance()) {
            throw new IllegalArgumentException("INVALID WAGER!");
        }
        
        this.wager = newWager;
    }

    public Profile getPlayer() {
        return player;
    }

    public GroupOfCards getPlayerHand() {
        return playerHand;
    }

    public GroupOfCards getDealerHand() {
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
    
    public boolean isDealerBust() {
        return dealerHand != null && dealerHand.isBust();
    }

    public boolean isPlayerBlackjack() {
        return playerHand != null && isNaturalBlackjack(playerHand);
    }
    
    public boolean isDealerBlackjack() {
        return dealerHand != null && isNaturalBlackjack(dealerHand);
    }
    
    /**
     * Dealer policy: hit on 16 or less, stand on 17 or more (UC 6.1, 6.2).
     */
    public boolean dealerShouldHit() {
        if (dealerHand == null) {
            throw new IllegalStateException("The dealer has no hand yet.");
        }
        return (dealerHand.getTotal() < DEALER_STAND_TOTAL);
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
        playerHand.setSize(playerHand.getSize() + 1);
        playerHand.addCard(deck.draw());
        lastAction = PlayerAction.HIT;
        System.out.println("\n\nYour hand:");
        System.out.println(getPlayerHand().getCards());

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
        return ( player.getBalance() >= wager*2 );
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
     * (THANK YOU SO MUCH) - Lucas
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
    
    public boolean getChoiceAndExecute(List<PlayerAction> actions, Scanner SCANNER){
        
        boolean hit_valid = false;
        boolean stand_valid = false;
        boolean dd_valid = false;
        
        System.out.println("\nSELECT CHOICE:");
        
        if ( actions.contains(PlayerAction.HIT ) ) {
            System.out.println("H - Hit");
            hit_valid = true;
        }
        
        if ( actions.contains(PlayerAction.STAND ) ) {
            System.out.println("S - Stand");
            stand_valid = true;
        }
        
        if ( actions.contains(PlayerAction.DOUBLE_DOWN) ) {
            System.out.println("D - Double Down");
            dd_valid = true;
        }
        System.out.println("");
   
        while (true) {
            System.out.println("Enter choice:");
            String choice = SCANNER.nextLine().toLowerCase();

            if ( choice.equals("h") && hit_valid == true) {
                playerHit();
                return false;
            } else if ( choice.equals("s") && stand_valid == true) {
                playerStand();
                return true;
            } else if ( choice.equals("d") && dd_valid == true) {
                playerDoubleDown();
                return false;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
            
    }

    public void clearTable() {
        playerHand = new GroupOfCards(2);
        dealerHand = new GroupOfCards(2);
        deck = new GroupOfCards(52);
        deck.generateDeck();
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
        WindowManager.changeScene("GAME");
        
        if (true) { return; } // nuh-uh!
        
//        System.out.println("\nEnter player name: ");
//        String name = SCANNER.nextLine();
//        
//        boolean done = false;
//        while (done != true) {
//            
//            //Getting bets
//            System.out.println("\nCurrent profile balance: " + player.getBalance());
//            System.out.println("Enter wager (as floating point): ");
//            setWager(SCANNER.nextDouble());
//            // Dealing and displaying cards
//            startHand(player);
//            
//            // Printing hand 
//            System.out.println("\n\nYour hand:");
//            System.out.println(getPlayerHand().getCards());
//            if (isNaturalBlackjack(getPlayerHand())) {
//                settle();
//                declareWinner();
//            } else {
//            
//                System.out.println("\nDealers hand:");
//                System.out.println(getDealerHand().getCards().get(0));
//                
//                boolean isStanding = false;
//                while ( isStanding == false ) {
//                    if ( playerHand.isBust() || isPlayerBlackjack()) {
//                        isStanding = true;
//                    } else {
//                        // Getting the availble actions a user can make, printing them, 
//                        // getting user input, and executing the choice made
//                        List<PlayerAction> actions = getAvailableActions();
//                        isStanding = getChoiceAndExecute(actions, SCANNER);
//                    }
//                }
//                
//                // Deal remaining dealer cards
//                playDealersTurn();
////                phase = RoundPhase.DEALER_TURN;
////                System.out.println("Dealer hand before:");
////                System.out.println(getDealerHand().getCards());
////                while (dealerShouldHit()) {
////                    dealerHand.setSize(playerHand.getSize() + 1);
////                    dealerHand.addCard(deck.draw());
////                }
////                System.out.println("\n\nDealer hand after draws:");
////                System.out.println(getDealerHand().getCards());
////                
////                settle();
////                declareWinner();
//            }
//            System.out.println("\nPlay again? (Y/N): ");
//            String yn = SCANNER.nextLine();
//            if ( yn.equals("y") ) {
//                done = false;
//                phase = RoundPhase.TABLE_READY;
//            } else {
//                done = true;
//            }
//        }
//        SCANNER.close();
    }

    // To make UI-Integration easier, I have separated the dealers turn from the overall
    // play method.
    public void playDealersTurn() {
        holeCardHidden = false;
        
        int antiStall = 0;
        
        while (dealerShouldHit()) {
            dealerHand.setSize(playerHand.getSize() + 1);
            dealerHand.addCard(deck.draw());
            
            antiStall++;
            if (antiStall > 30) {
                // This shouldn't be possible.
                throw new IllegalStateException("The Dealer has nothing to choose from?");
            }
        }
        
        settle();
        declareWinner();
        
    }
    
    // Making it return String may seem strange but it is for the display "console"
    // for the UI.
    @Override
    public String declareWinner() {
        setActive(false);
        transitionTo(RoundPhase.ROUND_OVER);

        if ( playerHand.isBust()) {
            player.setBalance(player.getBalance() - wager);
            return ("The dealer wins!\nLost: " + wager + "\nNew total: " + player.getBalance());
        }
        else if ( isPlayerBlackjack() || dealerHand.getTotal() < playerHand.getTotal()) {
            player.setBalance(player.getBalance() + wager);
            return ("The player wins!\nWon " + wager + "\nNew total: " + player.getBalance());
        } else {
            player.setBalance(player.getBalance() - wager);
            return ("The dealer wins!\nLost: " + wager + "\nNew total: " + player.getBalance()); 
        } 
    }

    private boolean isFirstAction() {
        return !doubledDown
                && lastAction == null
                && playerHand.getCards().size() == OPENING_HAND_SIZE;
    }

    public void settle() {
        holeCardHidden = false;
//        transitionTo(RoundPhase.SETTLING);
    }

    public static boolean isNaturalBlackjack(GroupOfCards hand) {
        return hand.getTotal() == BLACKJACK_TOTAL
                && hand.getCards().size() == OPENING_HAND_SIZE;
    }

    private void requirePlayerTurn() {
        if (!isPlayerTurn()) {
            throw new IllegalStateException("The player cannot act during " + phase + ".");
        }
    }

    // hands only run forward, so a backwards move is a bug
    private void transitionTo(RoundPhase next) {
        // ordinal() can see order of an enum. this just means if the phase is before this phase you cant go that way.
        // I don't work with enums a lot but i think this is the most concise way to do it?
        if (next.ordinal() <= phase.ordinal()) {
            throw new IllegalStateException("Cannot move the hand from " + phase + " back to " + next + ".");
        }
        this.phase = next;
        
        if (this.phase == RoundPhase.DEALER_TURN) {
            this.playDealersTurn();
        }
    }

}//end class
