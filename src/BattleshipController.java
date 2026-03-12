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
    }

    private void handleBattleshipButtonClick(BattleshipButton button, int x, int y) {
        Ship ship = model.attemptHit(x,y);
        view.updateStats(model.getMissCounter(), model.getStrikeCounter(), model.getTotalMissCounter(), model.getTotalHitCounter());
        if (ship == null) {
            button.setDisplayStyle("MISS");
        } else {
            button.setDisplayStyle("HIT");
            if (ship.isSunk()) {
                //todo: display popup for sunk ship
            }
            //todo: display popup for game win
            //todo: display popup for game loss
        }
    }
}
