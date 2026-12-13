
package ca.sheridancollege.project.jframe;

import ca.sheridancollege.project.BlackJack;
import ca.sheridancollege.project.Profile;
import ca.sheridancollege.project.PlayerAction;
import ca.sheridancollege.project.RoundPhase;

import javax.swing.*;
import java.awt.*;

// the beating heart of the games visuals.
// Contains all player input that you'd possibly want.
public class BlackJackPanel extends JPanel {

    private BlackJack game;
    private Profile player;

    private JTextArea console;
    private JTextField nameInput;
    private JTextField wagerInput;

    private Button startButton;
    private Button hitButton;
    private Button standButton;
    private Button doubleButton;

    public BlackJackPanel() {

        game = new BlackJack();

        setLayout(null);
        setBackground(Color.DARK_GRAY);

        // Main display
        console = new JTextArea();
        console.setEditable(false);
        
        
        // The font "Monospace"
        // Should be available on every device, so no custom loading like "Montserrat" needed.
        console.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(console);
        scrollPane.setBounds(20, 20, 420, 180);

        add(scrollPane);

        // Input fields
        nameInput = new JTextField(10);
        nameInput.setBounds(20, 215, 130, 30);
        nameInput.setText("John Doe");
        add(nameInput);

        wagerInput = new JTextField(6);
        wagerInput.setBounds(160, 215, 80, 30);
        wagerInput.setText("25");
        add(wagerInput);

        // Start button
        startButton = new Button(
            120, 40, 260, 210, "START", Color.GREEN, () -> startGame()
        );

        add(startButton);

        // Game action button(s)
        hitButton = new Button(
            100, 45, 30, 270, "Hit", Color.GREEN, () -> {
                game.playerHit();
                updateDisplay();
            }
        );

        standButton = new Button(
            100, 45, 145, 270, "Stand", Color.YELLOW, () -> {
                game.playerStand();
                updateDisplay();
            }
        );

        doubleButton = new Button(
            150, 45, 260, 270, "Double Down", Color.ORANGE,
            () -> {
                game.playerDoubleDown();
                updateDisplay();
            }
        );

        add(hitButton);
        add(standButton);
        add(doubleButton);

        updateDisplay();
    }

    private void startGame() {
        try {
            String name = nameInput.getText().trim();

            double wagerInputFromText = Double.parseDouble(wagerInput.getText());
            if (name.isEmpty() || wagerInputFromText <= 0) { throw new IllegalArgumentException("Enter a valid name AND wager!!"); }

            if (player == null) {
                player = new Profile(name);
            }
            game.player = player;  
            
            game.setWager(wagerInputFromText);
            game.startHand(player);

            updateDisplay();

        } catch (NumberFormatException ex) {
            // What are we doing here you fool, bet what you have!
            JOptionPane.showMessageDialog(this, "Enter a valid wager!!!");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateDisplay() {
        String output = "";

        if (player == null) {
            output = "Welcome to Mad Blackjack!\n";
            output += "Made for the Group Project!\n";
            output += "\n";
            output += "Enter your name and wager to begin.\n";
            output += "Right now, you start with $500\n";
            game.setActive(false);
        } else {
            game.setActive(true);
            output += "YOU ARE:  " + player.getName() + "\n";
            output += "YOU HAVE: $" + player.getBalance() + ", WAGER: " + game.getWager() + "\n\n";

            if (game.getPlayerHand() != null) {
                output += "YOUR HAND:\n";
                output += game.getPlayerHand().getCards() + "\n";
                output += "Total: " + game.getPlayerHand().getTotal() + "\n\n";
            }

            if (game.getDealerHand() != null) {
                output += "DEALER HAND:\n";

                if (game.isHoleCardHidden()) {
                    output += game.getDealerHand().getCards().get(0) + "\n";
                    output += "[Hidden card]";
                } else {
                    output += game.getDealerHand().getCards() + "\n";
                    output += "Total: " + game.getDealerHand().getTotal();
                }
            }
            
            output += "\n";
            
            // If the player busts
            if (game.isPlayerBust()) {
                output += "\nBUST! ";
                game.settle();
                output += game.declareWinner();
            }
            
            else if (!game.dealerShouldHit() && !game.isPlayerTurn()) {
                output += "\nGAME! ";
                game.settle();
                output += game.declareWinner();
            }
            
            // If player got a 21!
            else if (game.isNaturalBlackjack(game.getPlayerHand())) {
                output += "\nBLACKJACK! ";
                game.settle();
                output += game.declareWinner();
            }
            
            // Dealer busts
            else if (game.isDealerBust()) {
                output += "DEALER BUSTS! ";
                game.settle();
                output += game.declareWinner();
            }
            
            // Dealer gets 21!
            else if (game.isDealerBlackjack()) {
                output += "YOU LOSE! The HOUSE ALWAYS WINS!";
                game.settle();
                output += game.declareWinner();
            }
        }

        console.setText(output);

        // Let player do things only if they can do the things.
        startButton.setEnabled(!game.isActive());
        hitButton.setEnabled(game.getAvailableActions().contains(PlayerAction.HIT));
        standButton.setEnabled(game.getAvailableActions().contains(PlayerAction.STAND));
        doubleButton.setEnabled(game.getAvailableActions().contains(PlayerAction.DOUBLE_DOWN));
    }
}
