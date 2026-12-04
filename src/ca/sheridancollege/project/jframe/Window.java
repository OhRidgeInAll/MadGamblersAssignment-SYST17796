package ca.sheridancollege.project.jframe;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author Lucas
 */
public class Window {
    private static final JFrame window = new JFrame("");

    public static void OpenWindow() {
        ChangeWindowTitle("Mad Blackjack ");
        window.setSize(480, 360);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
//        JLabel label = new JLabel("test");
//        window.add(label);

        ChangeScene("MAIN_MENU");
        window.setVisible(true);
    }
    
    public static void ChangeWindowTitle(String newTitle) {
        window.setTitle(newTitle);
    }
    
    public static void ChangeScene(String newScene) {
        
        switch (newScene) {
            default:
            case "MAIN":
            case "MAIN_MENU":
                SetupMainMenu();
        }
    }
    
    // Going to the main menu
    private static void SetupMainMenu() {
        // Perhaps you could call something like Game.Reset() here?
        // Clear scores and whatnot.
        
        
    }
}
