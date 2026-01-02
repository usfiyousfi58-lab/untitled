package engine;

import java.io.Serializable;

import ai.EnemyAI;
import buildings.Building;
import buildings.Farm;
import buildings.Mine;
import buildings.Sawmill;
import buildings.TrainingCamp;
import player.Player;
import save.SaveManager;
import map.GameMap;
import map.Position;
import ui.GameUI;
import ui.NotificationUI;
import units.Unit;

public class GameEngine implements Serializable {

    private Player player;
    private Player enemy;
    private GameMap map;

    private GameUI ui = new GameUI();
    private NotificationUI notifications = new NotificationUI();

    public GameEngine(Player player, Player enemy, GameMap map) {
        this.player = player;
        this.enemy = enemy;
        this.map = map;
    }

    public void startGame() {
        boolean running = true;

        while (running) {

            // Reset movement
            player.getUnits().forEach(u -> u.resetMovePoints());
            enemy.getUnits().forEach(u -> u.resetMovePoints());

            displayEnemyUnits();

            // PLAYER TURN
            boolean endTurn = false;
            while (!endTurn) {

                ui.displayMap(map);
                ui.displayPlayerState(player);

                int choice = ui.askAction();

                switch (choice) {
                    case 1 -> handleMove();
                    case 2 -> handleAttack();
                    case 3 -> endTurn = true;
                    case 4 -> handleBuild();

                }
            }

            // BUILDING PRODUCTION
            player.getBuildings().forEach(b -> b.progressTurn(player));
            enemy.getBuildings().forEach(b -> b.progressTurn(enemy));

            for (Building b : player.getBuildings()) {
                b.progressTurn(player);
            }
            // ENEMY TURN
            EnemyAI.play(enemy, player, map, notifications);

            // WIN / LOSE
            if (enemy.getUnits().isEmpty()) {
                notifications.show("VICTOIRE !");
                running = false;
            } else if (player.getUnits().isEmpty()) {
                notifications.show("DEFAITE !");
                running = false;
            }
        }
    }

    // handleMove() and handleAttack() stay unchanged
    private void handleMove() {

        int index = ui.askUnitIndex();
        int x = ui.askX();
        int y = ui.askY();

        if (index < 0 || index >= player.getUnits().size()) {
            notifications.show("Indice invalide.");
            return;
        }

        Unit u = player.getUnits().get(index);

        Position from = new Position(u.getX(), u.getY());
        Position to = new Position(x, y);

        // Validate move
        if (!map.isInside(to)) {
            notifications.show("Hors de la carte.");
            return;
        }

        if (!map.isFree(to)) {
            notifications.show("Case occupée ou bloquée.");
            return;
        }

        if (!u.canMoveTo(to, map)) {
            notifications.show("Pas assez de points de mouvement.");
            return;
        }

        // Apply move
        map.moveUnit(u, from, to);
        u.moveTo(to, map);

        notifications.show("Unité déplacée.");
    }

    private void displayEnemyUnits() {
        System.out.println("\n=== UNITES ENNEMIES ===");

        for (int i = 0; i < enemy.getUnits().size(); i++) {
            Unit u = enemy.getUnits().get(i);
            System.out.println("[" + i + "] " + u.getName()
                    + " HP:" + u.getHp()
                    + " Pos(" + u.getX() + "," + u.getY() + ")");
        }
    }

    private void handleAttack() {

        int attackerIndex = ui.askUnitIndex();
        int enemyIndex = ui.askEnemyUnitIndex();  // ✅ DECLARED HERE

        // Validate attacker
        if (attackerIndex < 0 || attackerIndex >= player.getUnits().size()) {
            notifications.show("Indice unité invalide.");
            return;
        }

        // Validate enemy
        if (enemyIndex < 0 || enemyIndex >= enemy.getUnits().size()) {
            notifications.show("Indice ennemi invalide.");
            return;
        }

        Unit attacker = player.getUnits().get(attackerIndex);
        Unit defender = enemy.getUnits().get(enemyIndex);

        int damage = attacker.getAttack() - defender.getDefense();
        damage = Math.max(1, damage);

        defender.takeDamage(damage);
        notifications.show(attacker.getName() + " attaque "
                + defender.getName() + " (" + damage + " dégâts)");

        if (defender.isDead()) {
            notifications.show(defender.getName() + " est mort.");
            map.removeUnit(defender);
            enemy.getUnits().remove(defender);
        }
    }

    private void handleBuild() {

        System.out.println("1. Farm");
        System.out.println("2. Mine");
        System.out.println("3. Sawmill");
        System.out.println("4. TrainingCamp");

        int choice = ui.askInt("Choix bâtiment: ");
        int x = ui.askX();
        int y = ui.askY();

        Position p = new Position(x, y);

        if (!map.isFree(p)) {
            notifications.show("Case non disponible.");
            return;
        }

        Building b = null;

        switch (choice) {
            case 1 -> b = new Farm(x, y);
            case 2 -> b = new Mine(x, y);
            case 3 -> b = new Sawmill(x, y);
            case 4 -> b = new TrainingCamp(x, y);
            case 5 -> {
                SaveManager.save(this);
                notifications.show("Partie sauvegardée.");
            }

            default -> {
                notifications.show("Choix invalide.");
                return;
            }
        }

        player.addBuilding(b);
        map.placeBuilding(b);
        notifications.show("Construction lancée.");
    }




}
