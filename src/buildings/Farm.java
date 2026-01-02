package buildings;

import player.Player;

public class Farm extends Building {
    public Farm(int x, int y) { super(x, y, 2); }
    public String getName() { return "Farm"; }
    public void produce(Player p) { p.getResources().add("Nourriture", 10); }
}