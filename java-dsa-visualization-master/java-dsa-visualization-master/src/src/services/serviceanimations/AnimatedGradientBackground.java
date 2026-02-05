package src.services.serviceanimations;

import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.*;

/**
 * Animated gradient background that smoothly transitions through colors
 */
public class AnimatedGradientBackground extends JPanel {
    private float hue = 0;
    private float saturation = 0.7f;
    private float brightness = 0.15f;
    private Timer animationTimer;
    private volatile boolean running = false;
    private Color[] colorPalette;
    private int colorIndex = 0;

    public AnimatedGradientBackground() {
        setOpaque(true);
        
        // Modern color palette
        colorPalette = new Color[]{
            new Color(26, 32, 44),      // Dark blue-gray
            new Color(30, 35, 50),      // Darker blue
            new Color(35, 45, 65),      // Deep blue
            new Color(25, 35, 55),      // Ocean blue
            new Color(28, 40, 60),      // Navy
        };
    }

    public void start() {
        if (running) return;
        running = true;
        
        animationTimer = new Timer();
        animationTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                hue = (hue + 0.3f) % 360;
                SwingUtilities.invokeLater(() -> repaint());
            }
        }, 0, 50);
    }

    public void stop() {
        running = false;
        if (animationTimer != null) {
            animationTimer.cancel();
            animationTimer.purge();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        int width = getWidth();
        int height = getHeight();

        // Create gradient with animated colors
        Color color1 = HSBtoRGB(hue, saturation, brightness);
        Color color2 = HSBtoRGB((hue + 60) % 360, saturation * 0.8f, brightness + 0.05f);
        Color color3 = HSBtoRGB((hue + 120) % 360, saturation * 0.9f, brightness + 0.02f);

        // Draw gradient background
        GradientPaint gradient1 = new GradientPaint(0, 0, color1, width, height, color2);
        g2d.setPaint(gradient1);
        g2d.fillRect(0, 0, width, height);

        // Add subtle radial gradient for depth
        RadialGradientPaint radial = new RadialGradientPaint(
                width / 2f, height / 2f, 
                (float) Math.max(width, height) / 2,
                new float[]{0f, 1f},
                new Color[]{new Color(80, 100, 150, 50), new Color(20, 25, 40, 100)}
        );
        g2d.setPaint(radial);
        g2d.fillRect(0, 0, width, height);
    }

    private Color HSBtoRGB(float hue, float saturation, float brightness) {
        return new Color(Color.HSBtoRGB(hue / 360f, saturation, brightness));
    }
}
