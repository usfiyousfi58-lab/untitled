package map;

import java.io.Serializable;

public enum TileType implements Serializable {


    GRASS('.', true, 1),
    FOREST('F', true, 2),
    MOUNTAIN('M', false, 999),
    WATER('W', false, 999);

    private char symbol;
    private boolean walkable;
    private int moveCost;

    TileType(char symbol, boolean walkable, int moveCost) {
        this.symbol = symbol;
        this.walkable = walkable;
        this.moveCost = moveCost;
    }

    public char getSymbol() { return symbol; }
    public boolean isWalkable() { return walkable; }
    public int getMoveCost() { return moveCost; }
}