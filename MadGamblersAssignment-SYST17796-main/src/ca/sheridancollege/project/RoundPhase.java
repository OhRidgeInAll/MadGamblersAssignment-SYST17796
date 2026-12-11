/**
 * SYST 17796 Project.
 */
package ca.sheridancollege.project;

/**
 * This is just another simple enum to handle phases of the game
 * Settling and Round over are both part of resolution, basically the logic and output parts, they COULD be consolidated but this seemed easier to hand off to my partners.
 * 
 * @author Garrett Holland
 */
public enum RoundPhase {

    TABLE_READY,

    DEALING,

    PLAYER_TURN,

    DEALER_TURN,

    SETTLING,

    ROUND_OVER;


    //This just means there's no more cards to be played from anyone
    public boolean isTerminal() {
        return this == SETTLING || this == ROUND_OVER;
    }

    public boolean isPlayerTurn() {
        return this == PLAYER_TURN;
    }

}
