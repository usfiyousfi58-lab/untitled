package buildings;

import resources.Resources;
import java.util.Map;
import player.Player;

public class CommandCenter extends Building {
    public CommandCenter(int x, int y) {
        super(x, y, 0);
        active = true;
    }
    public String getName() { return "CommandCenter"; }
    public void produce(Player p) {}
}