package units;

import java.io.Serializable;
import map.Position;
import map.GameMap;
import map.TileType;

public abstract class Unit implements Serializable {

    protected String name;
    protected int x, y;
    protected int hp, attack, defense, range;
    protected int movePoints, maxMovePoints;

    public Unit(String name, int x, int y, int hp, int atk, int def, int range, int mp) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.hp = hp;
        this.attack = atk;
        this.defense = def;
        this.range = range;
        this.maxMovePoints = mp;
        this.movePoints = mp;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getHp() { return hp; }
    public String getName() { return name; }

    public void resetMovePoints() {
        movePoints = maxMovePoints;
    }

    public boolean canMoveTo(Position p, GameMap map) {
        TileType tile = map.getTile(p.getX(), p.getY());
        return tile.isWalkable() && tile.getMoveCost() <= movePoints;
    }

    public void moveTo(Position p, GameMap map) {
        int cost = map.getTile(p.getX(), p.getY()).getMoveCost();
        movePoints -= cost;
        x = p.getX();
        y = p.getY();
    }

    public void takeDamage(int dmg) {
        hp -= Math.max(0, dmg - defense);
    }

    public boolean isDead() {
        return hp <= 0;
    }
    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

}