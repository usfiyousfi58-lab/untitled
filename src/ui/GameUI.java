package ui;

import player.Player;
import map.GameMap;
import units.Unit;
import buildings.Building;
import engine.GameEngine;

import java.util.Scanner;

public class GameUI {
    private Scanner sc = new Scanner(System.in);

    public void displayMap(GameMap map) {
        System.out.println("\n=== CARTE ===");

        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {

                if (map.getUnitAt(x, y) != null)
                    System.out.print("U ");
                else
                    System.out.print(map.getTile(x, y).getSymbol() + " ");
            }
            System.out.println();
        }
    }
    public void displayPlayerState(Player player) {

        System.out.println("\n=== ETAT DU JOUEUR ===");

        for (String k : player.getResources().getAll().keySet()) {
            System.out.println(k + ": " + player.getResources().getAll().get(k));
        }

        System.out.println("\nUnités:");
        for (int i = 0; i < player.getUnits().size(); i++) {
            Unit u = player.getUnits().get(i);
            System.out.println("[" + i + "] " + u.getName()
                    + " HP:" + u.getHp()
                    + " Pos(" + u.getX() + "," + u.getY() + ")");
        }

        System.out.println("\nBâtiments:");
        for (Building b : player.getBuildings()) {
            System.out.println("- " + b.getClass().getSimpleName()
                    + (b.isFinished() ? " (actif)" : " (construction)"));
        }

    }

    public int askAction() {
        System.out.println("\n1. Déplacer une unité");
        System.out.println("2. Attaquer");
        System.out.println("3. Fin du tour");
        System.out.println("4. Construire un bâtiment");
        System.out.println("5. Sauvegarder la partie");

        System.out.print("Choix: ");
        return sc.nextInt();
    }

    public int askUnitIndex() {
        System.out.print("Indice unité: ");
        return sc.nextInt();
    }

    public int askX() {
        System.out.print("X: ");
        return sc.nextInt();
    }

    public int askY() {
        System.out.print("Y: ");
        return sc.nextInt();
    }

    public int askEnemyUnitIndex() {
        System.out.print("Indice unité ennemie: ");
        return sc.nextInt();
    }
    public int askInt(String message) {
        System.out.print(message);
        return sc.nextInt();
    }
}