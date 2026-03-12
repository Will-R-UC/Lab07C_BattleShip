public class BattleshipModel {
    private int gridWidth = 10;
    private int gridHeight = 10;
    private final Ship[][] shipGrid = new Ship[gridWidth][gridHeight];
    private final CellState[][] playerGrid = new CellState[gridWidth][gridHeight];

    private int missCounter = 0;
    private int strikeCounter = 0;
    private int totalMissCounter = 0;
    private int totalHitCounter = 0;

    private int sunkShips = 0;

    BattleshipModel() {
        reset();
    }

    BattleshipModel(int width, int height) {
        this.gridWidth = width;
        this.gridHeight = height;
        reset();
    }

    private enum CellState {
        FREE,
        MISS,
        HIT
    }


    /**
     * @return the hit ship at that coordinate or null
     **/
    public Ship attemptHit(int x, int y) {
        Ship returnShip = shipGrid[x][y];

        if(returnShip != null) {
            returnShip.recordHit();
            if (returnShip.isSunk()) {
                sunkShips++;
            }
            //todo: handle win of game!!
            updateStats(CellState.HIT);
            return returnShip;
        } else {
            updateStats(CellState.MISS);
            //todo: handle loss of game!!
            return null;
        }
    }

    public void updateStats(CellState state) {
        if (state == CellState.HIT) {
            missCounter = 0;
            totalHitCounter++;

        } else if (state == CellState.MISS) {
            missCounter++;
            totalMissCounter++;

            if (missCounter >= 5) {
                missCounter = 0;
                strikeCounter++;
            }
        }
    }

    public void reset() {
        //reset grid
        for (int x = 0; x < gridWidth; x++) {
            for (int y = 0; y < gridHeight; y++) {
                shipGrid[x][y] = null;
                playerGrid[x][y] = CellState.FREE;
            }
        }

        //reset stats
        missCounter = 0;
        strikeCounter = 0;
        totalMissCounter = 0;
        totalHitCounter = 0;

        //reset sunkShips
        sunkShips = 0;
    }

    public int getGridWidth() {
        return gridWidth;
    }

    public int getGridHeight() {
        return gridHeight;
    }
}
