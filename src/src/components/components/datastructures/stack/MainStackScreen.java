 package src.components.components.datastructures.stack;

import src.Config;
import src.components.base.Button;
import src.components.components.AbstractScreen;
import src.components.components.datastructures.stack.arraystack.ArrayStackScreen;

public class MainStackScreen extends AbstractScreen {

    @Override
    public void addButtons() {

        int numberButtonPerColumn = 2;   // 🔥 reduced
        int numberButtonPerRow = 1;
        int buttonWidth = 250;
        int buttonHeight = 50;
        int gapHeight = 40;

        int totalHeight = buttonHeight * numberButtonPerColumn
                + (numberButtonPerColumn - 1) * gapHeight;

        int initialY = (Config.HEIGHT - totalHeight) / 2;
        int initialX = (Config.WIDTH - buttonWidth) / 2;

        // ✅ only 2 buttons now
        buttons = new Button[2];

        // Back
        buttons[0] = new Button(
                initialX,
                initialY + (gapHeight + buttonHeight),
                buttonWidth,
                buttonHeight,
                "Back"
        );

        // Array Stack
        buttons[1] = new Button(
                initialX,
                initialY,
                buttonWidth,
                buttonHeight,
                "Array Stack"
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

        // Back
        buttons[0].addActionListener(e -> {
            if (screens[0] == null) {
                screens[0] = getApp().getScreens().get("MainDataStructuresScreen");
            }
            setHidden(true);
            screens[0].setHidden(false);
        });

        // Array Stack
        buttons[1].addActionListener(e -> {
            if (screens[1] == null) {
                screens[1] = new ArrayStackScreen();
                screens[1].setVisible(false);
                getApp().addScreen(screens[1]);
            }
            setHidden(true);
            screens[1].setHidden(false);
        });
    }
}
