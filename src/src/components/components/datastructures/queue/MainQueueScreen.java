 package src.components.components.datastructures.queue;

import src.Config;
import src.components.base.Button;
import src.components.components.AbstractScreen;
import src.components.components.datastructures.queue.arrayqueue.ArrayQueueScreen;

public class MainQueueScreen extends AbstractScreen {

    @Override
    public void addButtons() {

        int numberButtonPerColumn = 2;   // 🔥 reduced
        int buttonWidth = 250;
        int buttonHeight = 50;
        int gapHeight = 40;

        int totalHeight = buttonHeight * numberButtonPerColumn
                + (numberButtonPerColumn - 1) * gapHeight;

        int initialY = (Config.HEIGHT - totalHeight) / 2;
        int initialX = (Config.WIDTH - buttonWidth) / 2;

        // ✅ only 2 buttons
        buttons = new Button[2];

        // Array Queue
        buttons[0] = new Button(
                initialX,
                initialY,
                buttonWidth,
                buttonHeight,
                "Array Queue"
        );

        // Back
        buttons[1] = new Button(
                initialX,
                initialY + (gapHeight + buttonHeight),
                buttonWidth,
                buttonHeight,
                "Back"
        );

        for (Button button : buttons) {
            add(button);
        }
    }

    @Override
    public void createDefaultScreens() {
        screens = new AbstractScreen[2];
    }

    @Override
    public void addActionListenerForButtons() {

        // Array Queue
        buttons[0].addActionListener(e -> {
            if (screens[0] == null) {
                screens[0] = new ArrayQueueScreen();
                screens[0].setVisible(false);
                getApp().addScreen(screens[0]);
            }
            setHidden(true);
            screens[0].setHidden(false);
        });

        // Back
        buttons[1].addActionListener(e -> {
            if (screens[1] == null) {
                screens[1] = getApp().getScreens().get("MainDataStructuresScreen");
            }
            setHidden(true);
            screens[1].setHidden(false);
        });
    }
}
