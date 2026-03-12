import javax.swing.*;
import java.awt.*;

public class BattleshipView extends JFrame {
    private final Font titleFont = new Font("Roboto", Font.PLAIN, 20);
    private final Font statsFont = new Font("Roboto", Font.PLAIN, 20);
    private final Font buttonFont = new Font("Roboto", Font.PLAIN, 14);


    private int gridWidth = 10;
    private int gridHeight = 10;

    BattleshipGrid grid;

    JLabel missLabel = createStatsLabel("Misses: 0");
    JLabel strikeLabel = createStatsLabel("Strikes: 0");
    JLabel totalMissLabel = createStatsLabel("Total Misses: 0");
    JLabel totalHitLabel = createStatsLabel("Total Hits: 0");

    JButton playAgainButton = createSideButton("Play Again?");
    JButton quitButton = createSideButton("Quit?");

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
        title.setFont(titleFont);
        title.setPreferredSize(new Dimension(Short.MAX_VALUE, 70));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        grid = new BattleshipGrid(gridWidth, gridHeight);

        JPanel statsPanel = new JPanel(new GridLayout(1, 1, 5, 0));
        statsPanel.setPreferredSize(new Dimension(Short.MAX_VALUE, 70));

        JPanel sidePanel = new JPanel(new GridLayout(2, 1, 5, 0));
        sidePanel.setPreferredSize(new Dimension(110, Short.MAX_VALUE));

        add(main);
            main.add(title, BorderLayout.NORTH);
            main.add(grid, BorderLayout.CENTER);
            main.add(statsPanel, BorderLayout.SOUTH);
                statsPanel.add(missLabel);
                statsPanel.add(strikeLabel);
                statsPanel.add(totalMissLabel);
                statsPanel.add(totalHitLabel);
            main.add(sidePanel, BorderLayout.WEST);
                sidePanel.add(playAgainButton);
                sidePanel.add(quitButton);
    }

    private JLabel createStatsLabel(String text) {
       JLabel label = new JLabel(text);

       label.setFont(statsFont);
       label.setHorizontalAlignment(SwingConstants.CENTER);

       return label;
    }

    private JButton createSideButton(String text) {
        JButton button = new JButton(text);

        button.setFont(buttonFont);

        return button;
    }

    public void updateStats(int misses, int strikes, int totalMisses, int totalHits) {
        this.missLabel.setText("Misses: " + misses);
        this.strikeLabel.setText("Strikes: " + strikes);
        this.totalMissLabel.setText("Total Misses: " + totalMisses);
        this.totalHitLabel.setText("Total Hits: " + totalHits);
    }

    public void reset() {
        updateStats(0,0,0,0);
        grid.reset();
    }

    public BattleshipGrid getGrid() {
        return grid;
    }

    public JButton getPlayAgainButton() {
        return playAgainButton;
    }

    public JButton getQuitButton() {
        return quitButton;
    }
}
