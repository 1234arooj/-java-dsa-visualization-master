package src.services.serviceanimations;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Particle effect animation for creating floating particles in background
 */
public class ParticleEffect extends JComponent {
    private List<Particle> particles;
    private Timer animationTimer;
    private Random random;
    private volatile boolean running = false;

    public ParticleEffect(int width, int height, int particleCount) {
        setSize(width, height);
        setBounds(0, 0, width, height);
        setOpaque(false);
        
        particles = new ArrayList<>();
        random = new Random();
        
        // Create particles
        for (int i = 0; i < particleCount; i++) {
            particles.add(createRandomParticle());
        }
    }

    private Particle createRandomParticle() {
        int x = random.nextInt(getWidth());
        int y = random.nextInt(getHeight());
        float vx = (random.nextFloat() - 0.5f) * 2;
        float vy = (random.nextFloat() - 0.5f) * 2;
        int size = random.nextInt(3) + 1;
        Color color = getRandomColor();
        int opacity = random.nextInt(100) + 50;
        
        return new Particle(x, y, vx, vy, size, color, opacity);
    }

    private Color getRandomColor() {
        Color[] colors = {
            new Color(59, 130, 246),   // Blue
            new Color(34, 211, 238),   // Cyan
            new Color(139, 92, 246),   // Purple
            new Color(249, 115, 22),   // Orange
            new Color(16, 185, 129)    // Green
        };
        return colors[random.nextInt(colors.length)];
    }

    public void start() {
        if (running) return;
        running = true;
        
        animationTimer = new Timer();
        animationTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                updateParticles();
                SwingUtilities.invokeLater(() -> repaint());
            }
        }, 0, 30);
    }

    public void stop() {
        running = false;
        if (animationTimer != null) {
            animationTimer.cancel();
            animationTimer.purge();
        }
    }

    private void updateParticles() {
        for (Particle p : particles) {
            p.update(getWidth(), getHeight());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Particle p : particles) {
            p.draw(g2d);
        }
    }

    /**
     * Inner class representing a single particle
     */
    private static class Particle {
        float x, y;
        float vx, vy;
        int size;
        Color color;
        int opacity;
        float drift;

        Particle(int x, int y, float vx, float vy, int size, Color color, int opacity) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.size = size;
            this.color = color;
            this.opacity = opacity;
            this.drift = (float) Math.random() * 0.02f;
        }

        void update(int width, int height) {
            x += vx;
            y += vy;
            
            // Add slight drift for more organic movement
            vx += drift * (Math.random() - 0.5);
            vy += drift * (Math.random() - 0.5);
            
            // Limit velocity
            vx = Math.max(-2, Math.min(2, vx));
            vy = Math.max(-2, Math.min(2, vy));
            
            // Bounce off edges
            if (x < 0 || x > width) vx = -vx;
            if (y < 0 || y > height) vy = -vy;
            
            // Keep within bounds
            x = Math.max(0, Math.min(width, x));
            y = Math.max(0, Math.min(height, y));
        }

        void draw(Graphics2D g) {
            Color c = new Color(color.getRed(), color.getGreen(), color.getBlue(), opacity);
            g.setColor(c);
            g.fillOval((int) x, (int) y, size, size);
        }
    }
}
