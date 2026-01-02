package map;

import units.Unit;
import buildings.Building;
import java.io.Serializable;
import java.util.Random;

public class GameMap implements Serializable {

    private int width, height;
    private TileType[][] tiles;
    private Unit[][] units;
    private Building[][] buildings;

    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;

        tiles = new TileType[width][height];
        units = new Unit[width][height];
        buildings = new Building[width][height];

        generateTerrain();
    }

    private void generateTerrain() {
        Random r = new Random();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                int v = r.nextInt(4);
                tiles[x][y] = TileType.values()[v];
            }
        }
    }

    public TileType getTile(int x, int y) {
        return tiles[x][y];
    }

    public boolean isInside(Position p) {
        return p.getX() >= 0 && p.getX() < width &&
                p.getY() >= 0 && p.getY() < height;
    }

    public boolean isFree(Position p) {
        return isInside(p)
                && tiles[p.getX()][p.getY()].isWalkable()
                && units[p.getX()][p.getY()] == null
                && buildings[p.getX()][p.getY()] == null;
    }

    public void placeUnit(Unit u) {
        units[u.getX()][u.getY()] = u;
    }

    public void moveUnit(Unit u, Position from, Position to) {
        units[from.getX()][from.getY()] = null;
        units[to.getX()][to.getY()] = u;
    }

    public void removeUnit(Unit u) {
        units[u.getX()][u.getY()] = null;
    }

    public void placeBuilding(Building b) {
        buildings[b.getX()][b.getY()] = b;
    }

    public boolean hasUnitAt(int x, int y) {
        return units[x][y] != null;
    }

    public boolean hasBuildingAt(int x, int y) {
        return buildings[x][y] != null;
    }

    public Unit getUnitAt(int x, int y) {
        return units[x][y];
    }

    public Building getBuildingAt(int x, int y) {
        return buildings[x][y];
    }

    public int getWidth() {
        // TODO Auto-generated method stub
        return width;
    }

    public int getHeight() {
        // TODO Auto-generated method stub
        return height;
    }
}