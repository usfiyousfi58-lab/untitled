package buildings;

import player.Player;

public class Sawmill extends Building {

    public Sawmill(int x, int y) {
        super(x, y, 2);
    }

    @Override
    public String getName() {
        return "Sawmill";
    }

    @Override
    public void produce(Player player) {
        if (active) {
            player.getResources().add("Bois", 10);
        }
    }
}