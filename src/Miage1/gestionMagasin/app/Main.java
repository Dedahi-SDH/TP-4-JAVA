package Miage1.gestionMagasin.app;

import java.util.Scanner;
import Miage1.gestionMagasin.magasins.GestionMagasin;

/** Point d'entrée : choix entre démonstration professeur et gestion interactive. */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== TP4 — Gestion des magasins ===");
            System.out.println("1. Gestion interactive (données vides)");
            System.out.println("2. Démonstration pédagogique");
            System.out.println("3. Démonstration puis gestion interactive");
            System.out.print("Votre choix : ");
            String choix = scanner.nextLine().trim();
            if ("2".equals(choix)) {
                Demonstration.executer();
            } else if ("3".equals(choix)) {
                GestionMagasin gestion = Demonstration.executer();
                new ConsoleApplication(scanner, gestion).lancer();
            } else if ("1".equals(choix)) {
                new ConsoleApplication(scanner, new GestionMagasin()).lancer();
            } else {
                System.out.println("Choix invalide. Relancez le programme et choisissez 1, 2 ou 3.");
            }
        } catch (Exception e) {
            System.err.println("Erreur pendant la démonstration : " + e.getMessage());
        }
    }
}
