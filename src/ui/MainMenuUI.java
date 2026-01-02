package ui;

import java.util.Scanner;

public class MainMenuUI {
    private Scanner sc = new Scanner(System.in);

    public int show() {
        System.out.println("=== MENU PRINCIPAL ===");
        System.out.println("1. Nouvelle partie");
        System.out.println("2. Charger partie");
        System.out.println("3. Quitter");
        System.out.print("Choix: ");
        return sc.nextInt();
    }
}