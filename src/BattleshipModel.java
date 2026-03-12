import java.util.Random;

public class BattleshipModel {
    private int gridWidth = 10;
    private int gridHeight = 10;
    private final Ship[][] shipGrid = new Ship[gridWidth][gridHeight];
    private final CellState[][] playerGrid = new CellState[gridWidth][gridHeight];
    private final int[] shipSizes = {2, 3, 3, 4, 5};

    private int missCounter = 0;
    private int strikeCounter = 0;
    private int totalMissCounter = 0;
    private int totalHitCounter = 0;

    private final int strikeLossCondition = 3;

    private int sunkShipsCounter = 0;

    private final Ship[] ships = {
            new Ship("Five Battleship", 5),
            new Ship("Four Battleship", 4),
            new Ship("Three Battleship", 3),
            new Ship("Three Battleship", 3),
            new Ship("Two Battleship", 2),
    };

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
        if (allShipsSunk()) return null;

        Ship returnShip = shipGrid[x][y];

        if(returnShip != null) {
            returnShip.recordHit();
            if (returnShip.isSunk()) {
                sunkShipsCounter++;
            }
            updateStats(CellState.HIT);
            return returnShip;
        } else {
            updateStats(CellState.MISS);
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

        //reset sunkShipsCounter
        sunkShipsCounter = 0;

        //reset ships
        for (Ship ship : ships) {
            ship.reset();
        }

        //place ships
        placeShips();
    }

    private void placeShips() {
        Random rand = new Random();

        //simple random placement of ships, with infinite loop safeguards
        //the likelihood that the loop doesn't find a valid placement if it exists
        //is astronomically low, effectively 0%
        //Almost all placements take less than 3 iterations
        for(Ship ship: ships) {
            for(int i = 0; i < 10000; i++) {
                int direction = rand.nextInt(0, 2);
                int dX = (direction == 0) ? 1 : 0;
                int dY = (direction == 1) ? 1 : 0;

                int x = rand.nextInt(0, gridWidth - (ship.getLength() * dX));
                int y = rand.nextInt(0, gridHeight - (ship.getLength() * dY));

                int posX = x;
                int posY = y;
                boolean failedPlacement = false;

                //check if all spots are free
                for(int j = 0; j < ship.getLength(); j++) {
                    if (posX < 0 || posX >= gridWidth || posY < 0 || posY >= gridHeight || shipGrid[posX][posY] != null) {
                        failedPlacement = true;
                        break;
                    } else {
                        posX += dX;
                        posY += dY;
                    }
                }
                if (failedPlacement) continue;

                //finally actually place the ship
                posX = x;
                posY = y;

                for(int j = 0; j < ship.getLength(); j++) {
                    shipGrid[posX][posY] = ship;
                    posX += dX;
                    posY += dY;
                }

                if (i == 9999) {
                    //this should never trigger
                    System.out.println("Woah! Something went wrong. Probably, the board is too small to fit all ships.");
                    System.out.println("You cannot win this game. Try again or change the board size in the model.");
                }
                break;
            }
        }
    }

    public boolean gameLoss() {
        return strikeCounter >= strikeLossCondition;
    }

    public int getGridWidth() {
        return gridWidth;
    }

    public int getGridHeight() {
        return gridHeight;
    }

    public int getMissCounter() {
        return missCounter;
    }

    public int getStrikeCounter() {
        return strikeCounter;
    }

    public int getTotalMissCounter() {
        return totalMissCounter;
    }

    public int getTotalHitCounter() {
        return totalHitCounter;
    }

    public boolean allShipsSunk() {
        return sunkShipsCounter == ships.length;
    }
}
