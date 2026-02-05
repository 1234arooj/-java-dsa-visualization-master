package src.services.serviceanimations;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Ripple effect animation for button clicks
 */
public class RippleEffect extends JComponent {
    private List<Ripple> ripples;
    private Timer animationTimer;
    private volatile boolean running = false;
    private final int duration = 600; // milliseconds

    public RippleEffect() {
        setOpaque(false);
        ripples = new ArrayList<>();
    }

    public void createRipple(int x, int y) {
        ripples.add(new Ripple(x, y, System.currentTimeMillis(), duration));
        
        if (!running) {
            running = true;
            startAnimation();
        }
    }

    private void startAnimation() {
        animationTimer = new Timer();
        animationTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                updateRipples();
                SwingUtilities.invokeLater(() -> repaint());
            }
        }, 0, 20);
    }

    private void updateRipples() {
        ripples.removeIf(r -> r.isFinished());
        
        if (ripples.isEmpty()) {
            running = false;
            animationTimer.cancel();
            animationTimer.purge();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Ripple r : ripples) {
            r.draw(g2d);
        }
    }

    /**
     * Inner class representing a single ripple
     */
    private static class Ripple {
        int x, y;
        long startTime;
        int duration;

        Ripple(int x, int y, long startTime, int duration) {
            this.x = x;
            this.y = y;
            this.startTime = startTime;
            this.duration = duration;
        }

        boolean isFinished() {
            return System.currentTimeMillis() - startTime > duration;
        }

        void draw(Graphics2D g) {
            long elapsed = System.currentTimeMillis() - startTime;
            float progress = (float) elapsed / duration;
            
            if (progress > 1) progress = 1;
            
            int maxRadius = 150;
            int radius = (int) (maxRadius * progress);
            
            // Opacity decreases as ripple expands
            int opacity = (int) (200 * (1 - progress));
            Color rippleColor = new Color(59, 130, 246, opacity); // Blue
            
            g.setColor(rippleColor);
            g.setStroke(new BasicStroke(2));
            g.drawOval(x - radius, y - radius, radius * 2, radius * 2);
        }
    }
}
