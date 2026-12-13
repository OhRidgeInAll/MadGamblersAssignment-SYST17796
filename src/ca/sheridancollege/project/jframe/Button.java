/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.jframe;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.concurrent.Callable;
import javax.swing.JComponent;
import jdk.dynalink.Operation;

/**
 *
 * @author Lucas
 */
public class Button extends JComponent implements MouseListener {
    
    // Test Logging for me :)
    private static final Boolean DEBUG_LOGGING = false;
    
    private Runnable onClickOperation;
    private String displayText;
    private int width;
    private int height;
    private int x;
    private int y;
    private Color color;
    private boolean enabled = true;
    
    
    public Button(int width, int height, int x, int y, String text, Color color, Runnable onClickOperation) {
        this.onClickOperation = onClickOperation;
        
        this.width = width;
        this.height = height;
        this.displayText = text;
        this.x = x;
        this.y = y;
        this.color = color;
        
        setBounds(x, y, width, height);
        
        this.addMouseListener(this); // Legendary line of code
    }
    
    // Make our button colored & visible on the screen.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // BG
        g.setColor(enabled ? color : Color.GRAY);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.BLACK);
        g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);

        // Set Button Text
        g.setColor(Color.BLACK);

        Font font = FontManager.FONTS.get(0).deriveFont(18f);
        FontMetrics fm = g.getFontMetrics();

        g.setFont(font);

        int textX = (getWidth() - fm.stringWidth(displayText)) / 2;
        int textY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

        g.drawString(displayText, textX, textY);
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        repaint();
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (isEnabled()) {
            onClickOperation.run();
            if (DEBUG_LOGGING) { System.out.println("Button Click Recognized"); }
        }
    }
    
//    // Returns whether or not the mouse is actually over the button or not.
//    // Un-used now, because after re-working my code to use Swing instead of fully relying on JFrame
//    // the mouseClicked event now works PROPERLY and has actually been doing that the whole time.
//    private boolean isMouseOverElement(MouseEvent e) {
//        if (e.getX() > x && e.getX() < x + width) {
//            
//            // Check if its within on the Y-Axis
//            if (e.getY() > y && e.getY() < y + height) {
//                return true;
//            }
//        }
//        return false;
//    }
    
    // Ignored methods
    @Override public void mouseEntered(MouseEvent e) { }
    @Override public void mouseExited(MouseEvent e) { }
    @Override public void mousePressed(MouseEvent e) { }
    @Override public void mouseReleased(MouseEvent e) { }
}
