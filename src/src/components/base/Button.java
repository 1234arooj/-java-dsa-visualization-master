package src.components.base;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import src.Config;
import src.services.serviceanimations.TransitionColor;

public class Button extends JButton {
    private int x;
    private int y;
    private int width;
    private int height;
    private TransitionColor tempTransitionColor;
    private Color backgroundColorEntered;
    private Color backgroundColorClicked;
    private Color backgroundColor;
    private Color shadowColor;
    private int borderWidth;
    private Color borderColor;
    private boolean isClicked;
    private boolean hasStatusClicked = false;
    private int cornerRadius = 8;
    private int shadowOffset = 3;

    public Button(int x, int y, int width, int height, String text) {
        super(text);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.backgroundColor = Config.COLOR_BLUE;
        this.backgroundColorEntered = Config.COLOR_CYAN;
        this.backgroundColorClicked = Config.COLOR_PURPLE;
        this.shadowColor = new Color(0, 0, 0, 100);
        this.borderWidth = 0;
        this.borderColor = Color.BLACK;
        this.isClicked = false;

        setLayout(null);
        setSize(width, height);
        setBounds(x, y, width, height);
        setFocusPainted(false);
        setFont(Config.SANS_BOLD_20);
        setUI(new BasicButtonUI());
        addMouseListener(new MouseHandler());
        setBackground(backgroundColor);
        setForeground(Config.COLOR_WHITE);
        setBorder(BorderFactory.createEmptyBorder());
        setContentAreaFilled(false);
        setOpaque(false);
        setVisible(true);
    }

    public void setBackgroundColorEntered(Color backgroundColorEntered) {
        this.backgroundColorEntered = backgroundColorEntered;
    }

    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public void setBorderWidth(int borderWidth) {
        this.borderWidth = borderWidth;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
    }

    public void setCornerRadius(int radius) {
        this.cornerRadius = radius;
    }

    public void setShadowOffset(int offset) {
        this.shadowOffset = offset;
    }

    public void setEnabledButton(boolean enable) {
        setEnabled(enable);
        setBackground(backgroundColor);
    }

    public void setIsClicked(boolean isClicked) {
        if (isEnabled() && hasStatusClicked) {
            this.isClicked = isClicked;
            if (isClicked) {
                setBackground(backgroundColorClicked);
            } else {
                setBackground(backgroundColor);
            }
        }
    }

    public void setHasStatusClicked(boolean hasStatusClicked) {
        this.hasStatusClicked = hasStatusClicked;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Draw shadow
        g2d.setColor(shadowColor);
        g2d.fillRoundRect(shadowOffset, shadowOffset, getWidth() - shadowOffset * 2, getHeight() - shadowOffset * 2, cornerRadius, cornerRadius);

        // Draw button background
        g2d.setColor(getBackground());
        g2d.fillRoundRect(0, 0, getWidth() - shadowOffset, getHeight() - shadowOffset, cornerRadius, cornerRadius);

        // Draw border if enabled
        if (borderWidth > 0) {
            g2d.setColor(borderColor);
            g2d.setStroke(new BasicStroke(borderWidth));
            g2d.drawRoundRect(borderWidth / 2, borderWidth / 2, getWidth() - shadowOffset - borderWidth, getHeight() - shadowOffset - borderWidth, cornerRadius, cornerRadius);
        }

        // Draw text
        super.paintComponent(g);
    }

    private Component getInstance() {
        return this;
    }

    private class MouseHandler implements MouseListener {

        @Override
        public void mouseClicked(MouseEvent e) {
            if (hasStatusClicked) {
                if (tempTransitionColor != null) {
                    tempTransitionColor.stop();
                }
                if (getInstance().isEnabled()) {
                    isClicked = true;
                    tempTransitionColor = new TransitionColor(
                            getInstance(),
                            backgroundColorEntered,
                            backgroundColorClicked,
                            0, 300
                    );
                    tempTransitionColor.start();
                }
            }
        }

        @Override
        public void mousePressed(MouseEvent e) {

        }

        @Override
        public void mouseReleased(MouseEvent e) {

        }

        @Override
        public void mouseEntered(MouseEvent e) {
            if (tempTransitionColor != null) {
                tempTransitionColor.stop();
            }
            if (getInstance().isEnabled()) {
                if (isClicked) {
                    getInstance().setCursor(new Cursor(Cursor.HAND_CURSOR));
                    tempTransitionColor = new TransitionColor(
                            getInstance(),
                            backgroundColor,
                            backgroundColorClicked,
                            0, 300
                    );
                } else {
                    getInstance().setCursor(new Cursor(Cursor.HAND_CURSOR));
                    tempTransitionColor = new TransitionColor(
                            getInstance(),
                            backgroundColor,
                            backgroundColorEntered,
                            0, 300
                    );
                }
                tempTransitionColor.start();
            } else {
                getInstance().setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                setBackground(backgroundColor);
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {
            if (tempTransitionColor != null) {
                tempTransitionColor.stop();
            }
            if (getInstance().isEnabled()) {
                if (isClicked) {
                    tempTransitionColor = new TransitionColor(
                            getInstance(),
                            backgroundColorEntered,
                            backgroundColorClicked,
                            0, 300
                    );
                } else {
                    tempTransitionColor = new TransitionColor(
                            getInstance(),
                            backgroundColorEntered,
                            backgroundColor,
                            0, 300
                    );
                }
                tempTransitionColor.start();
            } else {
                setBackground(backgroundColor);
            }

        }
    }
}
