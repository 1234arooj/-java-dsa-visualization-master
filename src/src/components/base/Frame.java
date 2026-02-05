package src.components.base;

import java.awt.*;
import javax.swing.*;
import src.Config;

public class Frame extends JFrame {
    public Frame(String title, int x, int y, int width, int height, Color backgroundColor, Font font) {
        super(title);
        setSize(width, height);
        setResizable(false);
        setAlwaysOnTop(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(backgroundColor);
        setFont(font);
        setLocation(x, y);
        
        // Modern UI enhancements
        setIconImage(Config.LOGO != null ? Config.LOGO.getImage() : null);
        
        // Enable anti-aliasing
        System.setProperty("sun.java2d.noddraw", "true");
        
        setVisible(true);
    }
}
