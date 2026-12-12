package ca.sheridancollege.project.jframe;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author Lucas
 * 
 * A SINGLETON class that should manage most things with visuals on the highest level
 */
public class WindowManager {
    private static final JFrame window = new JFrame("");
    private static WindowManager instance;
    private static FontManager fonts;

    // Making it a Singleton
    public static WindowManager getInstance() {
        if (instance == null) {
            instance = new WindowManager();
        }
        return instance;
    }

    public void openWindow() {
        changeWindowTitle("Mad Blackjack");
        window.setSize(480, 360);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fonts = FontManager.getInstance();
        
//        JLabel label = new JLabel("test");
//        window.add(label);

        changeScene("MAIN_MENU");
        window.setResizable(false);
        window.setVisible(true);
    }
    
    public static void changeWindowTitle(String newTitle) {
        window.setTitle(newTitle);
    }
    
    public static Container getContainer() {
        return window.getContentPane();
    }
    
    public static JFrame getWindow() {
        return window;
    }
    
    public static void changeScene(String newScene) {
        clearWindow();
        
        switch (newScene) {
            default:
            case "MAIN":
            case "MAIN_MENU":
                setupMainMenu();
                break;
                
            case "GAME":
                setupGameScreen();
                break;
        }
    }
    
    // Going to the main menu
    private static void setupMainMenu() {
        JPanel mainPane = new JPanel();
        mainPane.setLayout(null);

        Button startButton = new Button(
            120, 50, 120, 80, "Start", Color.GREEN,
            () -> {
                System.out.println("Start-Test");
            }
        );

        Button exitButton = new Button(
            120, 50, 120, 150, "Exit", Color.RED,
            () -> {
                clearWindow();
                System.exit(0);
            }
        );

        mainPane.add(startButton);
        mainPane.add(exitButton);

        window.setContentPane(mainPane);

        window.revalidate();
        window.repaint();
    }
    
    // Wipes everything from the screen.
    public static void clearWindow() {
        window.getContentPane().removeAll();
        window.revalidate();
        window.repaint();
    }
    
    // Starting the main game
    private static void setupGameScreen() {
        JPanel gamePane = new JPanel();
        gamePane.setLayout(null);
        
        // ...
        
        window.setContentPane(gamePane);

        window.revalidate();
        window.repaint();
    }

}
