package src.components.components.datastructures;

import java.awt.*;
import src.Config;
import src.components.base.Button;
import src.components.components.AbstractScreen;
import src.components.components.datastructures.list.MainListScreen;
import src.components.components.datastructures.queue.MainQueueScreen;
import src.components.components.datastructures.stack.MainStackScreen;
import src.components.components.datastructures.tree.MainTreeScreen;

public class MainDataStructuresScreen extends AbstractScreen {

    // Modern dark theme
    private static final Color BG_COLOR = Config.BACKGROUND_COLOR_APP;

    // Color palette for buttons
    private static final Color[] BTN_COLORS = {
        Config.COLOR_RED,         // Back - Red
        Config.COLOR_BLUE,        // List - Blue
        Config.COLOR_ORANGE,      // Stack - Orange
        Config.COLOR_CYAN,        // Queue - Cyan
        Config.COLOR_PURPLE       // Tree - Purple
    };

    private static final Color[] BTN_HOVER_COLORS = {
        new Color(220, 38, 38),   // Back hover
        new Color(96, 165, 250),  // List hover
        new Color(251, 146, 60),  // Stack hover
        new Color(67, 229, 245),  // Queue hover
        new Color(168, 85, 247)   // Tree hover
    };

    private static final String[] BUTTON_LABELS = {
        "Back",
        "Lists",
        "Stacks",
        "Queues",
        "Trees"
    };

    public MainDataStructuresScreen() {
        super();
        setBackground(BG_COLOR);
    }

    @Override
    public void addButtons() {

        int numberButtonPerColumn = 5;
        int buttonWidth = 280;
        int buttonHeight = 65;
        int gapHeight = 25;

        int totalHeight = buttonHeight * numberButtonPerColumn
                + (numberButtonPerColumn - 1) * gapHeight;

        int initialY = (Config.HEIGHT - totalHeight) / 2;
        int initialX = (Config.WIDTH - buttonWidth) / 2;

        buttons = new Button[5];

        for (int i = 0; i < 5; i++) {
            buttons[i] = new Button(
                    initialX,
                    initialY + i * (gapHeight + buttonHeight),
                    buttonWidth,
                    buttonHeight,
                    BUTTON_LABELS[i]
            );
            styleButton(buttons[i], i);
            add(buttons[i]);
        }
    }

    private void styleButton(Button button, int index) {
        button.setBackground(BTN_COLORS[index]);
        button.setBackgroundColorEntered(BTN_HOVER_COLORS[index]);
        button.setForeground(Config.COLOR_WHITE);
        button.setFont(Config.MONOSPACED_BOLD_16);
        button.setCornerRadius(10);
        button.setShadowOffset(4);
    }

    @Override
    public void createDefaultScreens() {
        screens = new AbstractScreen[5];
    }

    @Override
    public void addActionListenerForButtons() {

        // Back
        buttons[0].addActionListener(e -> {
            if (screens[0] == null) {
                screens[0] = getApp().getScreens().get("MainScreen");
            }
            setHidden(true);
            screens[0].setHidden(false);
        });

        // List
        buttons[1].addActionListener(e -> {
            if (screens[1] == null) {
                screens[1] = new MainListScreen();
                screens[1].setVisible(false);
                getApp().addScreen(screens[1]);
            }
            setHidden(true);
            screens[1].setHidden(false);
        });

        // Stack
        buttons[2].addActionListener(e -> {
            if (screens[2] == null) {
                screens[2] = new MainStackScreen();
                screens[2].setVisible(false);
                getApp().addScreen(screens[2]);
            }
            setHidden(true);
            screens[2].setHidden(false);
        });

        // Queue
        buttons[3].addActionListener(e -> {
            if (screens[3] == null) {
                screens[3] = new MainQueueScreen();
                screens[3].setVisible(false);
                getApp().addScreen(screens[3]);
            }
            setHidden(true);
            screens[3].setHidden(false);
        });

        // Tree
        buttons[4].addActionListener(e -> {
            if (screens[4] == null) {
                screens[4] = new MainTreeScreen();
                screens[4].setVisible(false);
                getApp().addScreen(screens[4]);
            }
            setHidden(true);
            screens[4].setHidden(false);
        });
    }
}
