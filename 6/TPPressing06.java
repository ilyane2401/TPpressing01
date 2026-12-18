/*
HAIDA Ilyane
LY VU Sarah 
Groupe C
TP Pressing
17/11/26
 */
package tppressing;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TPPressing {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Définition des tarifs de l'établissement
        double[][] tabTarifs = {
            {8, 12, 14},
            {4, 4.2, 4.4},
            {3, 4.5, 5.25},
            {5, 5, 8}
        };

        // 2. Créer une instance de la classe Etablissement
        Etablissement pressing = new Etablissement("Pressing EPF", tabTarifs);

        // 3. Appeler les méthodes de chargement des fichiers texte
        pressing.depuisFichierClients();
        pressing.depuisFichierDepots();

        int choix = 0;

        // 4. Ajouter un menu comportant les différentes fonctionnalités
        do {
            System.out.println("\n================ MENU PRESSING ================");
            System.out.println("1. Afficher l'etablissement (tarifs, clients, depots)");
            System.out.println("2. Enregistrer un depot de vetement");
            System.out.println("3. Enregistrer un retrait de vetement");
            System.out.println("4. Lister les depots d'une date precise");
            System.out.println("5. Lister les depots d'un client entre deux dates");
            System.out.println("6. Quitter et sauvegarder");
            System.out.print("Votre choix : ");

            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
                scanner.nextLine(); // Vider le buffer
            } else {
                scanner.nextLine(); // Vider l'entrée incorrecte
                choix = 0;
            }

            switch (choix) {
                case 1:
                    pressing.afficher();
                    break;

                case 2:
                    pressing.deposer();
                    break;

                case 3:
                    pressing.retirer();
                    break;

                case 4:
                    System.out.print("Entrez la date (format AAAA-MM-JJ) : ");
                    String dateStr = scanner.nextLine();
                    try {
                        LocalDate date = LocalDate.parse(dateStr);
                        pressing.lister(date);
                    } catch (Exception e) {
                        System.out.println("Format de date invalide.");
                    }
                    break;

                case 5:
                    System.out.print("Nom du client : ");
                    String nomClient = scanner.nextLine();
                    System.out.print("Telephone du client : ");
                    String telClient = scanner.nextLine();
                    System.out.print("Date de debut (AAAA-MM-JJ) : ");
                    LocalDate dateDeb = LocalDate.parse(scanner.nextLine());
                    System.out.print("Date de fin (AAAA-MM-JJ) : ");
                    LocalDate dateFin = LocalDate.parse(scanner.nextLine());
                    
                    pressing.lister(nomClient, telClient, dateDeb, dateFin);
                    break;

                case 6:
                    System.out.println("Sauvegarde en cours...");
                    break;

                default:
                    System.out.println("Choix invalide, veuillez reessayer.");
            }

        } while (choix != 6);

        // 5. Appeler les méthodes de sauvegarde dans des fichiers texte avant de quitter
        pressing.versFichierClients();
        pressing.versFichierDepots();
        System.out.println("Donnees sauvegardees. Au revoir !");
        
        scanner.close();
    }
}