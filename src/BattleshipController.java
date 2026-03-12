import javax.swing.*;

public class BattleshipController {
    private final BattleshipModel model;
    private final BattleshipView view;

    BattleshipController(BattleshipModel model, BattleshipView view) {
        this.model = model;
        this.view = view;

        BattleshipGrid grid = view.getGrid();
        int gridWidth = model.getGridWidth();
        int gridHeight = model.getGridHeight();


        for (int x = 0; x < gridWidth; x++) {
            for (int y = 0; y < gridHeight; y++) {
                int posX = x;
                int posY = y;
                grid.getBattleshipButtonAt(x,y).addActionListener(e -> {
                    BattleshipButton button = (BattleshipButton) e.getSource();
                    handleBattleshipButtonClick(button, posX, posY);
                });
            }
        }

        view.getPlayAgainButton().addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(null, "Play Another Game of Battleship? (Progress on the current game will not be saved)", "Play Again?", JOptionPane.OK_CANCEL_OPTION);
            if (answer == JOptionPane.OK_OPTION) {
                reset();
            }
        });

        view.getQuitButton().addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(null, "Quit Battleship? (Progress on the current game will not be saved)", "Quit?", JOptionPane.OK_CANCEL_OPTION);
            if (answer == JOptionPane.OK_OPTION) {
                System.exit(0);
            }
        });
    }

    private void handleBattleshipButtonClick(BattleshipButton button, int x, int y) {
        if (model.allShipsSunk()) return; //not needed, but a useful safeguard for any future updates to the game

        Ship ship = model.attemptHit(x,y);
        view.updateStats(model.getMissCounter(), model.getStrikeCounter(), model.getTotalMissCounter(), model.getTotalHitCounter());

        if (ship == null) {
            button.setDisplayStyle("MISS");

            //check loss
            if (model.gameLoss()) {
                int answer = JOptionPane.showConfirmDialog(null, "You Lost :(. Play Another Game of Battleship?", "Play Again?", JOptionPane.YES_NO_OPTION);
                if(answer == JOptionPane.YES_OPTION) {
                    reset();
                } else {
                    System.exit(0);
                }
            }
        } else {
            button.setDisplayStyle("HIT");
            if (ship.isSunk()) {
                JOptionPane.showMessageDialog(null, "You sunk a " + ship.getName() + "!");
            }

            //check win
            if (model.allShipsSunk()) {
                int answer = JOptionPane.showConfirmDialog(null, "You Won! Play Another Game of Battleship?", "Play Again?", JOptionPane.YES_NO_OPTION);
                if(answer == JOptionPane.YES_OPTION) {
                    reset();
                } else {
                    System.exit(0);
                }
            }
        }
    }

    public void reset() {
        model.reset();
        view.reset();
    }
}
