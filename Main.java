package org.example;

import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Bibliotheque biblio = new Bibliotheque();
        Scanner scanner = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n===== GESTION BIBLIOTHEQUE =====");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Ajouter un membre");
            System.out.println("3. Emprunter un livre");
            System.out.println("4. Retourner un livre");
            System.out.println("5. Afficher tous les livres");
            System.out.println("6. Afficher tous les emprunts");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine(); // vider le buffer

            switch (choix) {
                case 1 -> {
                    System.out.print("Titre : ");
                    String titre = scanner.nextLine();
                    System.out.print("Auteur : ");
                    String auteur = scanner.nextLine();
                    System.out.print("ISBN : ");
                    String isbn = scanner.nextLine();
                    biblio.ajouterLivre(new Livre(titre, auteur, isbn));
                    System.out.println("✅ Livre ajouté !");
                }
                case 2 -> {
                    System.out.print("Nom : ");
                    String nom = scanner.nextLine();
                    System.out.print("Prénom : ");
                    String prenom = scanner.nextLine();
                    biblio.ajouterMembre(new Membre(nom, prenom));
                    System.out.println("✅ Membre ajouté !");
                }
                case 3 -> {
                    System.out.print("ID du membre : ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("ISBN du livre : ");
                    String isbn = scanner.nextLine();
                    Membre membre = biblio.trouverMembre(id);
                    if (membre == null) {
                        System.out.println("❌ Membre introuvable.");
                    } else if (biblio.emprunterLivre(membre, isbn)) {
                        System.out.println("✅ Emprunt effectué !");
                    } else {
                        System.out.println("❌ Livre indisponible ou introuvable.");
                    }
                }
                case 4 -> {
                    System.out.print("ISBN du livre à retourner : ");
                    String isbn = scanner.nextLine();
                    if (biblio.retournerLivre(isbn)) {
                        System.out.println("✅ Livre retourné !");
                    } else {
                        System.out.println("❌ Emprunt introuvable.");
                    }
                }
                case 5 -> biblio.afficherLivres();
                case 6 -> biblio.afficherEmprunts();
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("❌ Choix invalide.");
            }

        } while (choix != 0);

        scanner.close();
    }
}