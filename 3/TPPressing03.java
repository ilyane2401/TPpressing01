/*
HAIDA Ilyane
LY VU Sarah 
Groupe C
TP Pressing
17/11/26
 */
package tppressing;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author haida
 */
public class TPPressing {

    public static void main(String[] args) {
        
        // =====================================================================
        // 1. TESTS DE LA CLASSE CLIENT
        // =====================================================================
        System.out.println("=== 1. TESTS DES CLIENTS ===");
        Client c1 = new Client("Dupont", "0745204562");
        Client c2 = new Client("Martin", "0677597745", "martin@gmail.com");
        Client c3 = new Client("Bernard", "0611223344");
        
            System.out.println("Client 1 (sans email) : " + c1);
        System.out.println("Client 2 (avec email) : " + c2);
        System.out.println("Test placerApres (Martin apres Dupont ?) : " + c2.placerApres(c1));


        // =====================================================================
        // 2. TESTS DES PRESTATIONS ET DE LA GRILLE TARIFAIRE
        // =====================================================================
        System.out.println("\n=== 2. TESTS DES PRESTATIONS ===");
        
        // Grille de tarifs fournie dans le sujet (Lignes : Lavage, Séchage, Détachage, Repassage | Colonnes : A, B, C)
        double[][] tabTarifs = {
            {8.0, 12.0, 14.0},   // Lavage
            {4.0, 4.2, 4.4},     // Séchage
            {3.0, 4.5, 5.25},    // Détachage
            {5.0, 5.0, 8.0}      // Repassage
        };

        // Test Prestation de base
        Prestation pBase = new Prestation('C');
        System.out.println(pBase + " -> Lavage : " + pBase.lavage(tabTarifs) + "euros | Sechage : " + pBase.sechage(tabTarifs) + "euros | Total : " + pBase.nettoyage(tabTarifs) + "euro");

        // Test Prestation Express (avec et sans repassage)
        PrestationExpress pExpOui = new PrestationExpress('A', true);
        PrestationExpress pExpNon = new PrestationExpress('B', false);
        System.out.println(pExpOui + " -> Prix : " + pExpOui.nettoyage(tabTarifs) + "euros");
        System.out.println(pExpNon + " -> Prix : " + pExpNon.nettoyage(tabTarifs) + "euros");

        // Test Prestation Standard
        PrestationStandard pStd = new PrestationStandard('B');
        System.out.println(pStd + " -> Detachage : " + pStd.detachage(tabTarifs) + "euros | Total Nettoyage : " + pStd.nettoyage(tabTarifs) + "euros");

        // Test Prestation Intensive (ex: Tâche type 2 = vin, majoration 20%)
        PrestationIntensive pInt = new PrestationIntensive('C', 2);
        System.out.println(pInt + "\n-> Prix total avec majoration : " + pInt.nettoyage(tabTarifs) + "euros");


        // =====================================================================
        // 3. TESTS DE LA CLASSE DEPOT
        // =====================================================================
        System.out.println("\n=== 3. TESTS DES DEPOTS ===");
        LocalDateTime maintenant = LocalDateTime.now();
        Depot depot1 = new Depot(1, c1, pStd, pStd.nettoyage(tabTarifs), maintenant);
        
        System.out.println("--- Affichage toString() ---");
        System.out.println(depot1);
        
        System.out.println("--- Affichage versFichier() ---");
        System.out.println(depot1.versFichier());


        // =====================================================================
        // 4. TESTS DE LA CLASSE ETABLISSEMENT
        // =====================================================================
        System.out.println("\n=== 4. TESTS DE L'ETABLISSEMENT ===");
        Etablissement pressing = new Etablissement("Pressing Central", tabTarifs);

        // Test d'ajout de clients (le tri lexicographique doit s'appliquer automatiquement)
        pressing.ajouter("Zola", "0600000001");
        pressing.ajouter("Dupont", "0745204562"); // Test de doublon (doit être ignoré/retourner l'existant)
        pressing.ajouter("Martin", "0677597745", "martin@gmail.com");
        pressing.ajouter("Abitbol", "0612345678");

        // Test de recherche de client
        Client rechercheOk = pressing.rechercher("Martin", "0677597745");
        System.out.println("Recherche (trouve) : " + (rechercheOk != null ? rechercheOk : "Non trouve"));

        Client rechercheKo = pressing.rechercher("Inconnu", "0000000000");
        System.out.println("Recherche (non trouve) : " + (rechercheKo != null ? rechercheKo : "null (Correct)"));

        // Test d'ajout de dépôts dans l'établissement
        pressing.ajouter(c1, 'A');
        pressing.ajouter(c2, 'B', true);
        pressing.ajouter(c3, 'C', 1); // Tâche sueur (10%)

        // Affichage global de l'établissement (tarifs, clients triés et liste des dépôts)
        pressing.afficher();
    }
}