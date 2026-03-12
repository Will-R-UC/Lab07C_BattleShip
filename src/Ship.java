public class Ship {
    private String name;
    private int length;
    private int hits = 0;

    public Ship(String name, int length) {
        this.name = name;
        this.length = length;
    }

    public void recordHit() { hits++; }
    public boolean isSunk() { return hits >= length; }
}
