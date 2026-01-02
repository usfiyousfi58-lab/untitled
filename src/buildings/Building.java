package buildings;

import java.io.Serializable;
import java.util.Map;
import resources.Resources;
import player.Player;

public abstract class Building implements Serializable {

    protected int x, y;
    protected int buildTime, remainingTime;
    protected boolean active = false;

    public Building(int x, int y, int time) {
        this.x = x;
        this.y = y;
        this.buildTime = time;
        this.remainingTime = time;
    }

    public void progressTurn(Player p) {
        if (!active) {
            remainingTime--;
            if (remainingTime <= 0) active = true;
        } else {
            produce(p);
        }
    }

    public boolean isActive() { return active; }
    public int getX() { return x; }
    public int getY() { return y; }

    public abstract String getName();
    public abstract void produce(Player p);

    public boolean isFinished() {
        return active;
    }

}