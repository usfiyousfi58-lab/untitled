package buildings;

import player.Player;
import units.Soldier;

public class TrainingCamp extends Building {

    public TrainingCamp(int x, int y) {
        super(x, y, 2);
    }

    @Override
    public String getName() {
        return "TrainingCamp";
    }

    @Override
    public void produce(Player player) {
        // Example: auto-train one Soldier when active
        if (active) {
            player.addUnit(new Soldier(x + 1, y));
        }
    }
}