/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.jframe;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.List;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.JLabel;

/**
 *
 * @author Lucas
 * 
 * A SINGLETON class that makes displaying text on screen a lot easier, and a lot cooler.
 * Not majorly needed, but will be helpful for me in the long run.
 */
public class FontManager {
    
    private static FontManager instance;
    
    private static final ArrayList<String> FONT_FILES = new ArrayList<>(
        Arrays.asList(
            "fonts/Montserrat-Regular.ttf"
        )
    );
    public static final ArrayList<Font> FONTS = new ArrayList<Font>();
            
    private FontManager() {
        initializeFonts();
    }
    
    private void initializeFonts() {
        
        for (String fontFile : FONT_FILES) {
            boolean fontLoadingSuccess = false;
            String fontName = "";
            
            try {
                // InputStream to make reading file paths relative to the project.
                InputStream is = FontManager.class.getClassLoader().getResourceAsStream(fontFile);
                Font FONT = Font.createFont(Font.TRUETYPE_FONT, is);
                fontName = is.toString();
                
                FONTS.add(FONT);
                fontLoadingSuccess = true;
                
            // Error Handling
            } catch (FontFormatException | IOException exception) {
                System.out.println("Exception in Font Loading: " + fontName + ", " + exception);
            } finally {
                System.out.println("Loaded Font: " + fontName + ", Success: " + fontLoadingSuccess);
            }
        }
        
//        System.out.println("Fonts: " + FONTS.toString() + " have been Loaded.");
    }
    
    public void displayText(int x, int y, int width, int height, String text, Color color, Font font) {
        JLabel label = new JLabel();
        
        label.setLocation(x, y);
        label.setText(text);
        label.setFont(font);
        label.setSize(width, height);
        
        WindowManager.getContainer().add(label);
    }
    
    // TODO: Custom font loading
    public static Font loadFont(){
        return new Font("null", 0, 0);
    }
    
    // Making it a Singleton
    public static FontManager getInstance() {
        if (instance == null) {
            instance = new FontManager();
        }
        return instance;
    }
}
