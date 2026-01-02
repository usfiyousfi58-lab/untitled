package buildings;

import player.Player;

public class Mine extends Building {

    public Mine(int x, int y) {
        super(x, y, 3); // 3 turns to build
    }

    @Override
    public String getName() {
        return "Mine";
    }

    @Override
    public void produce(Player player) {
        if (active) {
            player.getResources().add("Pierre", 10);
        }
    }
}