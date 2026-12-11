/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.jframe;

import java.awt.Color;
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
    private static final Boolean DEBUG_LOGGING = true;
    
    Runnable onClickOperation;
    String displayText;
    int width;
    int height;
    int x;
    int y;
    Color color;
    
    public Button(int width, int height, int x, int y, String text, Color color, Runnable onClickOperation) {
        this.onClickOperation = onClickOperation;
        
        this.width = width;
        this.height = height;
        this.displayText = text;
        this.x = x;
        this.y = y;
        this.color = color;
        
        WindowManager.getContainer().add(this);
        this.addMouseListener(this); // Legendary line of code
    }
    
    // Make our button colored & visible on the screen.
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        g.setColor(color);
        g.drawRect(x, y, width, height);
        g.fillRect(x, y, width, height);
        
        FontManager.getInstance().displayText(x, y, width, height, displayText, color, FontManager.FONTS.getFirst());
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        
        if (isMouseOverElement(e)) {
            onClickOperation.run();
            if (DEBUG_LOGGING) { System.out.println("Button Click Recognized"); }
        }
    }
    
    // Returns whether or not the mouse is actually over the button or not.
    private boolean isMouseOverElement(MouseEvent e) {
        if (e.getX() > x && e.getX() < x + width) {
            
            // Check if its within on the Y-Axis
            if (e.getY() > y && e.getY() < y + height) {
                return true;
            }
        }
        return false;
    }
    
    // Ignored methods
    @Override public void mouseEntered(MouseEvent e) { }
    @Override public void mouseExited(MouseEvent e) { }
    @Override public void mousePressed(MouseEvent e) { }
    @Override public void mouseReleased(MouseEvent e) { }
}
