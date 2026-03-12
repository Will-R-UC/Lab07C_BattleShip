public class Ship {
    private final String name;
    private final int length;
    private int hits = 0;

    public Ship(String name, int length) {
        this.name = name;
        this.length = length;
    }

    public void recordHit() { hits++; }
    public boolean isSunk() { return hits >= length; }

    public String getName() {
        return name;
    }

    public int getLength() {
        return length;
    }

    public void reset() {
        hits = 0;
    }
}
