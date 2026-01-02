package combat;

import units.Unit;
import ui.NotificationUI;

public class CombatSystem {

    public static void attack(Unit attacker, Unit defender, NotificationUI ui) {

        int damage = attacker.getAttack() - defender.getDefense();
        if (damage < 0) damage = 0;

        defender.takeDamage(damage);

        ui.show(attacker.getName() + " attaque " +
                defender.getName() + " (" + damage + " dégâts)");

        if (defender.isDead()) {
            ui.show(defender.getName() + " est éliminé !");
        }
    }
}