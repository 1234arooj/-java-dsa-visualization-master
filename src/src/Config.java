package src;

import java.awt.*;
import java.util.Objects;
import javax.swing.*;

public class Config {
    public static Config instance = null;

    // Size
    public static int DEVICE_WIDTH = (int) (GraphicsEnvironment.getLocalGraphicsEnvironment()
            .getMaximumWindowBounds().getWidth());
    public static int DEVICE_HEIGHT = (int) ((GraphicsEnvironment.getLocalGraphicsEnvironment()
            .getMaximumWindowBounds().getHeight()));
    public static int WIDTH = DEVICE_WIDTH - 14;
    public static int HEIGHT = DEVICE_HEIGHT - 36;
    public static int HEIGHT_VIEW_CONTROLLER = HEIGHT / 7;
    public static int HEIGHT_DESCRIPTION = 40;

    // Color - Modern Dark Theme
    public static Color COLOR_TEXT = new Color(240, 240, 240);
    public static Color BACKGROUND_COLOR_APP = new Color(26, 32, 44);  // Dark blue-gray
    public static Color COLOR_SECONDARY_BG = new Color(45, 55, 72);    // Slightly lighter
    
    // Accent colors - Vibrant but professional
    public static Color COLOR_GREEN = new Color(16, 185, 129);         // Emerald
    public static Color COLOR_BLUE = new Color(59, 130, 246);          // Modern blue
    public static Color COLOR_CYAN = new Color(34, 211, 238);          // Cyan
    public static Color COLOR_PURPLE = new Color(139, 92, 246);        // Purple
    
    public static Color COLOR_GRAY_1 = new Color(107, 114, 128);
    public static Color COLOR_GRAY_2 = new Color(75, 85, 99);
    public static Color COLOR_RED = new Color(239, 68, 68);            // Modern red
    public static Color COLOR_WHITE = new Color(255, 255, 255);
    public static Color COLOR_YELLOW = new Color(250, 204, 21);        // Modern yellow
    public static Color COLOR_ORANGE = new Color(249, 115, 22);        // Modern orange

    public static Color COLOR_BAR_PLAIN = new Color(55, 65, 81);
    public static Color COLOR_BAR_CHECKING = COLOR_YELLOW;
    public static Color COLOR_BAR_DONE = COLOR_GREEN;
    public static Color COLOR_BAR_TEMP_SORTED = COLOR_BLUE;
    public static Color COLOR_BAR_FLAG = COLOR_RED;
    public static Color COLOR_PINK = new Color(236, 72, 153);

    public static int DEFAULT_ANIMATION_SPEED = 500;
    public static int MIN_ALGORITHM_ANIMATION_SPEED = 10;
    public static int MIN_DATASTRUCTURES_ANIMATION_SPEED = 10;
    public static int MAX_NODE_TYPE_1 = 16;
    public static int MAX_NODE_TYPE_2 = 8;

    // Font - Modern and Clean
    public static final Font MONOSPACED_BOLD_6 = new Font(Font.MONOSPACED, Font.BOLD, 6);
    public static final Font MONOSPACED_BOLD_10 = new Font(Font.MONOSPACED, Font.BOLD, 10);
    public static final Font MONOSPACED_BOLD_12 = new Font(Font.MONOSPACED, Font.BOLD, 12);
    public static final Font MONOSPACED_BOLD_14 = new Font(Font.MONOSPACED, Font.BOLD, 14);
    public static final Font MONOSPACED_BOLD_16 = new Font(Font.MONOSPACED, Font.BOLD, 16);
    public static final Font MONOSPACED_BOLD_18 = new Font(Font.MONOSPACED, Font.BOLD, 18);
    
    // Sans-serif fonts for modern look
    public static final Font SANS_BOLD_20 = new Font(Font.SANS_SERIF, Font.BOLD, 20);
    public static final Font SANS_BOLD_24 = new Font(Font.SANS_SERIF, Font.BOLD, 24);
    public static final Font SANS_BOLD_28 = new Font(Font.SANS_SERIF, Font.BOLD, 28);
    public static final Font SANS_REGULAR_14 = new Font(Font.SANS_SERIF, Font.PLAIN, 14);

    // Image
    public static ImageIcon LOGO = null;

    public Config() {
        instance = this;
        try {
            LOGO = new ImageIcon(
                    Objects.requireNonNull(instance.getClass().getResource("assets/images/logo.png")));
        } catch (Exception e) {
            System.out.println("Error when read img");
        }
    }
}