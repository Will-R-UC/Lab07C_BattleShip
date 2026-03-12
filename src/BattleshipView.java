import javax.swing.*;
import java.awt.*;

public class BattleshipView extends JFrame {

    BattleshipView() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        adjustSelf();
        createGUI();
    }

    private void adjustSelf() {
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;

        setSize(3 * screenWidth / 4, 3 * screenHeight / 4);
        setLocation(screenWidth / 8, screenHeight / 8);

        setTitle("Battleship");
    }

    private void createGUI() {

    }
}
