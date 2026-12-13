package ca.sheridancollege.project;

import java.util.Scanner;
import ca.sheridancollege.project.jframe.WindowManager;

/**
 * Initial skeleton for gameLoop
 *
 * each use case step is labelled
 * 
 * @author Mad Gamblers
 * 
 */
public class Main {

//    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        
        // **Below code is handled by the start button in the main menu.**
//        BlackJack bj = new BlackJack();
//        bj.play();
        
        WindowManager.getInstance().startWindowManager();

//        boolean playAgain = true;
//
//        // our jumpback point for playing additional games
//        while (playAgain) {

//            System.out.println("\n===============================");
//            System.out.println("  BLACKJACK  -  Mad Gamblers");
//            System.out.println("===============================");
//
//            // Use Case step 0
//            System.out.println("Starting state");
//
//            // UC1
//            System.out.print("Press ENTER to take a seat at the table...");
//            SCANNER.nextLine();
//            System.out.println("you have joined the table");
//
//            // UC2
//            System.out.print("Enter your wager: $");
//            String wagerInput = SCANNER.nextLine();
//            System.out.println("placeBet(" + wagerInput + ") Player will enter wager, it's validated by game");
//
//            // UC3
//            System.out.println("\n--- DEAL ---");
//            System.out.println("Player : [ ?? ] [ ?? ]");
//            System.out.println("Dealer : [ ?? ] [ ## ]");
//            System.out.println();
//
//            // check for UC3.1
//            System.out.println("if you were dealt 21 we'll jump to win state here");
//
//            // UC4 (game start)
//            boolean playerTurn = true;
//            boolean firstAction = true;
//
//            while (playerTurn) {
//                System.out.println("\n--- YOUR TURN ---");
//                System.out.println("Player : [ ?? ] [ ?? ]   total: ??");
//                System.out.println(firstAction
//                        ? "Actions: (H)it   (D)ouble Down   (S)tand"
//                        : "Actions: (H)it   (S)tand");
//                System.out.print("> ");
//
//                String action = SCANNER.nextLine().trim().toLowerCase();
//
//                switch (action) {
//
//                    case "h":
//                        System.out.println("Player draws here");
//                        break;
//
//                    case "d":
//                        if (!firstAction) {
//                            System.out.println("you cannot double down after your first action");
//                            continue;
//                        }
//                        System.out.println("Doublin' down! One deal, double wager, double payout. Feeling lucky?");
//                        playerTurn = false;
//                        break;
//
//                    case "s":
//                        System.out.println("player turn end");
//                        playerTurn = false;
//                        break;
//
//                    default:
//                        System.out.println("invalid, please try again");
//                        continue;
//                }
//
//                firstAction = false;
//            }
//
//            // UC6
//            // while (dealerHand.getTotal() <= 16) draw
//            System.out.println("\n--- DEALER'S TURN ---");
//            System.out.println("Dealer reveals: [ ?? ] [ ?? ]   total: ??");
//            // TODO: loop -> hits on 16 or less, stands on 17-21
//            // TODO: if (dealerHand.isBust()) -> all remaining players win (UC 6.3)
//            System.out.println("Dealer hits on 16 or less, stands on 17+.");
//
//            // UC 7 and 8
//            System.out.println("\n--- RESULT ---");
//            System.out.println("this is where we'll handle player vs dealer logic");
//            System.out.println("Win - Here is your payout");
//            System.out.println("Loss - Better Luck Next Time");
//            System.out.println("Push - Wager goes to next hand");
//            System.out.println("*** RESULT: [ WIN / LOSS / PUSH ] ***");
//
//
//            //UC9
//            System.out.print("\nPlay another hand? (Y/N): ");
//            playAgain = SCANNER.nextLine().trim().equalsIgnoreCase("y");
//        }
//
//        System.out.println("\nThanks for playing - Mad Gamblers.");
//        SCANNER.close();
    }
}
