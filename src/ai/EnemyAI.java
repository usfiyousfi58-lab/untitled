package ai;

import player.Player;
import map.GameMap;
import units.Unit;
import ui.NotificationUI;
import combat.CombatSystem;
import map.Position;
public class EnemyAI {

    public static void play(Player enemy, Player player,
                            GameMap map, NotificationUI ui) {

        for (Unit enemyUnit : enemy.getUnits()) {

            // ATTACK FIRST
            for (Unit p : player.getUnits()) {
                if (isAdjacent(enemyUnit, p)) {
                    CombatSystem.attack(enemyUnit, p, ui);
                    return;
                }
            }

            // MOVE TOWARD NEAREST PLAYER UNIT
            Unit target = player.getUnits().get(0);

            Position best = null;
            int bestDist = Integer.MAX_VALUE;

            int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

            for (int[] d : dirs) {
                Position next = new Position(
                        enemyUnit.getX() + d[0],
                        enemyUnit.getY() + d[1]
                );

                if (!map.isFree(next)) continue;

                int dist = Math.abs(target.getX() - next.getX())
                        + Math.abs(target.getY() - next.getY());

                if (dist < bestDist) {
                    bestDist = dist;
                    best = next;
                }
            }

            if (best != null) {
                map.moveUnit(enemyUnit,
                        new Position(enemyUnit.getX(), enemyUnit.getY()),
                        best);
                enemyUnit.moveTo(best, map);
                ui.show("L'ennemi se déplace.");
            }
            return;
        }
    }

    private static boolean isAdjacent(Unit a, Unit b) {
        return Math.abs(a.getX() - b.getX())
                + Math.abs(a.getY() - b.getY()) == 1;
    }
}