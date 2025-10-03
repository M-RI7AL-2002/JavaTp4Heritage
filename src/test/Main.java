package test;

import java.util.Scanner;
import entities.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Lecture de la capacité
        System.out.print("Entrez la capacité de la bibliothèque : ");
        int n = sc.nextInt();
        Bibliotheque biblio = new Bibliotheque(n);

        // Initialisation avec 2 documents
        biblio.ajouter(new Livre("Les Misérables", "Victor Hugo"));
        biblio.ajouter(new Revue("Science et Vie", 123));

        int choix;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Ajouter un document");
            System.out.println("2. Afficher tous les documents");
            System.out.println("3. Supprimer un document par numéro");
            System.out.println("4. Rechercher un document par numéro");
            System.out.println("5. Afficher les auteurs");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    sc.nextLine(); // vider buffer
                    System.out.print("Titre : ");
                    String titre = sc.nextLine();
                    System.out.print("Auteur (laisser vide si Revue) : ");
                    String auteur = sc.nextLine();
                    if (auteur.isEmpty()) {
                        System.out.print("Numéro de la revue : ");
                        int num = sc.nextInt();
                        biblio.ajouter(new Revue(titre, num));
                    } else {
                        biblio.ajouter(new Livre(titre, auteur));
                    }
                    break;

                case 2:
                    biblio.afficherDocuments();
                    break;

                case 3:
                    System.out.print("Numéro d’enregistrement à supprimer : ");
                    int numS = sc.nextInt();
                    Document dS = biblio.document(numS);
                    if (dS != null && biblio.supprimer(dS)) {
                        System.out.println("Document supprimé.");
                    } else {
                        System.out.println("Document introuvable.");
                    }
                    break;

                case 4:
                    System.out.print("Numéro d’enregistrement : ");
                    int numR = sc.nextInt();
                    Document dR = biblio.document(numR);
                    if (dR != null) {
                        System.out.println("Trouvé : " + dR);
                    } else {
                        System.out.println("Aucun document trouvé.");
                    }
                    break;

                case 5:
                    biblio.afficherAuteurs();
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 0);

        sc.close();
    }
}
