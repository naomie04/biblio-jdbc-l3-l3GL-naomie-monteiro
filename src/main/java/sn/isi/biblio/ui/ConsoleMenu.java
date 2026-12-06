package sn.isi.biblio.ui;

import java.util.Scanner;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);

    public void afficherMenu() {

        int choix;

        do {
            System.out.println("\n===== GESTION DE LA BIBLIOTHÈQUE =====");
            System.out.println("1. Gestion des catégories");
            System.out.println("2. Gestion des auteurs");
            System.out.println("3. Gestion des livres");
            System.out.println("4. Gestion des étudiants");
            System.out.println("5. Gestion des emprunts");
            System.out.println("6. Gestion des retours");
            System.out.println("0. Quitter");

            System.out.print("Votre choix : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Veuillez saisir un nombre.");
                scanner.next();
                System.out.print("Votre choix : ");
            }

            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    System.out.println("Gestion des catégories");
                    break;
                case 2:
                    System.out.println("Gestion des auteurs");
                    break;
                case 3:
                    System.out.println("Gestion des livres");
                    break;
                case 4:
                    System.out.println("Gestion des étudiants");
                    break;
                case 5:
                    System.out.println("Gestion des emprunts");
                    break;
                case 6:
                    System.out.println("Gestion des retours");
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }
}