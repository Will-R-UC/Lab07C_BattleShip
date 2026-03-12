import javax.swing.*;
import java.awt.*;

public class BattleshipView extends JFrame {
    private int gridWidth = 10;
    private int gridHeight = 10;

    BattleshipGrid grid;

    BattleshipView(int width, int height) {
        this.gridWidth = width;
        this.gridHeight = height;

        setupGUI();
    }

    BattleshipView() {
        setupGUI();
    }

    private void setupGUI() {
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
        JPanel main = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Battleship");
        title.setFont(new Font("Roboto", Font.PLAIN, 20));
        title.setPreferredSize(new Dimension(Short.MAX_VALUE, 70));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        grid = new BattleshipGrid(gridWidth, gridHeight);

        add(main);
        main.add(title, BorderLayout.NORTH);
        main.add(grid, BorderLayout.CENTER);
    }

    public BattleshipGrid getGrid() {
        return grid;
    }
}
