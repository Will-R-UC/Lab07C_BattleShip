import javax.swing.*;
import java.awt.*;

public class BattleshipGrid extends JPanel {
    private final int gridWidth;
    private final int gridHeight;
    BattleshipButton[][] allButtons;

    BattleshipGrid(int width, int height) {
        this.gridWidth = width;
        this.gridHeight = height;

        allButtons = new BattleshipButton[gridWidth][gridHeight];

        setLayout(new GridLayout(gridWidth, gridHeight));

        for (int x = 0; x < gridWidth; x++) {
            for (int y = 0; y < gridHeight; y++) {
                BattleshipButton button = new BattleshipButton();
                allButtons[x][y] = button;
                add(button);
            }
        }
    }

    public BattleshipButton getBattleshipButtonAt(int x, int y) {
        return allButtons[x][y];
    }

    public void reset() {
        for (int x = 0; x < gridWidth; x++) {
            for (int y = 0; y < gridHeight; y++) {
                BattleshipButton button = allButtons[x][y];
                button.setDisplayStyle("FREE");
            }
        }
    }
}
