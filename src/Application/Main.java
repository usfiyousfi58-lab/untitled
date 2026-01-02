package Application;

import ui.MainMenuUI;
import engine.GameEngine;
import save.SaveManager;
import player.Player;
import resources.Resources;
import units.*;
import buildings.*;
import map.GameMap;

public class Main {

    public static void main(String[] args) {

        MainMenuUI menu = new MainMenuUI();
        int choice = menu.show();

        GameEngine engine = null;

        // 🆕 NEW GAME
        if (choice == 1) {

            // Players
            Player player = new Player(new Resources());
            player.getResources().add("Or", 100);
            player.getResources().add("Bois", 50);

            Player enemy = new Player(new Resources());

            // Units
            player.addUnit(new Soldier(1, 1));
            player.addUnit(new Archer(2, 1));
            player.addUnit(new Cavalier(1, 2));

            enemy.addUnit(new Soldier(6, 6));
            enemy.addUnit(new Archer(7, 6));


            // Buildings
            player.addBuilding(new CommandCenter(0, 0));
            player.addBuilding(new Farm(2, 2));

            // Map
            GameMap map = new GameMap(10, 10);

            // place player units
            for (Unit u : player.getUnits()) {
                map.placeUnit(u);
            }

            // place enemy units
            for (Unit u : enemy.getUnits()) {
                map.placeUnit(u);
            }
            // Engine
            engine = new GameEngine(player, enemy, map);
        }

        // 💾 LOAD GAME
        else if (choice == 2) {
            engine = SaveManager.load();
            if (engine == null) {
                System.out.println("Aucune sauvegarde trouvée.");
                return;
            }
        }

        // ❌ QUIT
        else {
            return;
        }

        // ▶ START GAME
        engine.startGame();
    }
}