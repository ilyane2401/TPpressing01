/*
- nom : String //nom de l’établissement
- nbreClients : int //nombre de clients de l’établissement
- nbreDepots : int //nombre de dépôts effectués dans l’établissement
- tabClients : Client[] //tableau contenant tous les clients de l’établissement
- tabDepots : Depot[] //tableau contenant tous les dépôts effectués dans l’établissement
- tabTarifs : double[][] //tableau contenant les tarifs pratiqués par l’établissement
- MAX_CLIENTS : static final int //taille du tableau de clients
- MAX_DEPOTS : static final int //taille du tableau de dépôts
+ Etablissement (nom : String, tabTarifs : double[][])
+ afficher () : void 
*/
package tppressing;

import java.io.BufferedReader;
import java.io.FileWriter;
import static java.time.Clock.system;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.io.FileReader;
import java.io.File;



/**
 *
 * @author gaoho
 */

public class Etablissement { // declaration des attributs de la class Etablissement 
    private String nom;
    private int nbreClients; 
    private int nbreDepots;  
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 20; // nombre max de client déterminer arbitrairement car netBeans me disait qu'il fallait initialiser la variable
    private static final int MAX_DEPOTS = 20;  // meme remarque que pour MAX_CLIENTS
    private static final String FICH_DEPOTS = "depots.txt";
    private static final String FICH_CLIENTS = "clients.txt";

    // la methode qui suit permet d'initialiser le nom du client 
    // la grille des tarifs, remettre les compteur des clients et des dépots à
    // zéro et alloue la mémoire nécéssaire pour les tableaux de clients et de 
    // dépots selon les limites maximales definies  au dessus.
    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
}

    // Méthode permettant d'afficher toutes les informations que possède l'établissement :
    // le nom du client, la grille tarifaire du pressing, la liste des clients et la liste des dépôts.
    public void afficher() {
        // 1. Affichage des tarifs (lignes = phases, colonnes = catégories A, B, C)
        System.out.println("\n--- Grille des tarifs (euros) ---");
        String[] phases = {"Lavage   ", "Sechage  ", "Detachage", "Repassage"};
        System.out.println("Phase\t\tCat. A\tCat. B\tCat. C");
        for (int i = 0; i < tabTarifs.length; i++) {
            System.out.print(phases[i] + "\t");
            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.print(tabTarifs[i][j] + "\t");
            }
        System.out.println();
        }

    // 2. Affichage des clients enregistrés (on s'arrête à nbreClients)
        System.out.println("\n--- Liste des clients (" + this.nbreClients + ") ---");
        for (int i = 0; i < this.nbreClients; i++) {
            System.out.println(this.tabClients[i].toString());
        }

    // 3. Affichage des dépôts effectués (on s'arrête à nbreDepots)
        System.out.println("\n--- Liste des depots (" + this.nbreDepots + ") ---");
        for (int i = 0; i < this.nbreDepots; i++) {
            System.out.println(this.tabDepots[i].toString());
            System.out.println("-------------------------");
        }
    }

    // cette méthode permet de parcourir la liste des clients enregistrés afin de 
    // trouver un client spécifique en se basant sur 2 critères : le nom du client et
    // son numéro de téléphone.
    // si la boucle "for" s'execute entièrement sans trouver de correspondance, alors 
    // la méthode retourne null et il n'existe pas de client correspondant aux critères
    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < this.nbreClients; i++) {
            if (this.tabClients[i].getNom().equals(nom) && this.tabClients[i].getTel().equals(tel)) {
                return this.tabClients[i];
            }
        }
        return null;
    }

    // cette méthode permet d'ajouter un nouveau client de manière à garder l'ordre 
    //lexicographique dans le tableau "tabClients" déclaré plus haut.
    // cette méthode gère aussi les doublons ( si le client existe deja) grace à la 
    //condition ligne 98 et la limite de capacité du tableau grace à la condition 
    // ligne 101.
    public Client ajouter(String nom, String tel) {
        // Si le client existe déjà, on le retourne
        Client existant = rechercher(nom, tel);
        if (existant != null) {
            return existant;
        }
        if (nbreClients >= MAX_CLIENTS) {
            return null; // Tableau plein
        }
    
        Client nouveau = new Client(nom, tel);//
        int pos = 0;
        while (pos < nbreClients && !tabClients[pos].placerApres(nouveau)) {
            pos++;
        }
    
        // Décalage des éléments vers la droite
        for (int i = nbreClients; i > pos; i--) {
            tabClients[i] = tabClients[i - 1];
        }
    
        tabClients[pos] = nouveau;
        nbreClients++;
        return nouveau;
    }

    // Ajout avec email en plus
    public Client ajouter(String nom, String tel, String email) {
        // Si le client existe déjà, on le retourne
        Client existant = rechercher(nom, tel);
        if (existant != null) {
            return existant;
        }
        if (nbreClients >= MAX_CLIENTS) {
            return null; // Tableau plein
        }
    
        // Création du client avec le constructeur incluant l'email
        Client nouveau = new Client(nom, tel, email);
        int pos = 0;
        while (pos < nbreClients && !tabClients[pos].placerApres(nouveau)) {
            pos++;
        }
    
        // Décalage des éléments vers la droite pour garder le tri
        for (int i = nbreClients; i > pos; i--) {
            tabClients[i] = tabClients[i - 1];
        }
    
        tabClients[pos] = nouveau;
        nbreClients++;
        return nouveau;

    }

    public double ajouter(Client client, char categorie) {
        if (nbreDepots >= MAX_DEPOTS) {
            return 0.0;
        }
    
        Prestation prest = new PrestationStandard(categorie);
        double prix = prest.nettoyage(tabTarifs);
        LocalDateTime dateD = LocalDateTime.now();
    
        Depot nouveauDepot = new Depot(nbreDepots + 1, client, prest, prix, dateD);
    
        // Insertion triée par date (dateD)
        int pos = 0;
        while (pos < nbreDepots && tabDepots[pos].getDateD().isBefore(dateD)) {
            pos++;
        }
    
        for (int i = nbreDepots; i > pos; i--) {
            tabDepots[i] = tabDepots[i - 1];
        }
    
        tabDepots[pos] = nouveauDepot;
        nbreDepots++;
    
        return prix;
    }

    public double ajouter(Client client, char categorie, boolean repassage) {
        if (nbreDepots >= MAX_DEPOTS) return 0.0;
    
        Prestation prest = new PrestationExpress(categorie, repassage);
        double prix = prest.nettoyage(tabTarifs);
        LocalDateTime dateD = LocalDateTime.now();
    
        Depot nouveauDepot = new Depot(nbreDepots + 1, client, prest, prix, dateD);
    
        int pos = 0;
        while (pos < nbreDepots && tabDepots[pos].getDateD().isBefore(dateD)) {
            pos++;
        }
        for (int i = nbreDepots; i > pos; i--) {
            tabDepots[i] = tabDepots[i - 1];
        }
        tabDepots[pos] = nouveauDepot;
        nbreDepots++;
        return prix;
    }

    // Surcharge pour PrestationIntensive
    public double ajouter(Client client, char categorie, int typeTache) {
        if (nbreDepots >= MAX_DEPOTS) return 0.0;
    
        Prestation prest = new PrestationIntensive(categorie, typeTache);
        double prix = prest.nettoyage(tabTarifs);
        LocalDateTime dateD = LocalDateTime.now();
    
        Depot nouveauDepot = new Depot(nbreDepots + 1, client, prest, prix, dateD);
    
        int pos = 0;
        while (pos < nbreDepots && tabDepots[pos].getDateD().isBefore(dateD)) {
            pos++;
        }
        for (int i = nbreDepots; i > pos; i--) {
            tabDepots[i] = tabDepots[i - 1];
        }
        tabDepots[pos] = nouveauDepot;
        nbreDepots++;
        return prix;
    }

    public void deposer() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nom = scanner.nextLine();
        System.out.print("Numero de telephone : ");
        String tel = scanner.nextLine();
    
        // recherche du client ou ajout d'un nouveau client
        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.print("Nouveau client. Email (laisser vide si aucun) : ");
            String email = scanner.nextLine();
            if (email.isEmpty()) {
                client = ajouter(nom, tel);
            } else {
                client = ajouter(nom, tel, email);
            }
        }
        System.out.print("Categorie du vetement (A, B ou C) : ");
        char categorie = scanner.nextLine().toUpperCase().charAt(0);
    
        System.out.println("Type de prestation : 1. Express | 2. Standard | 3. Intensive");
        int choix = scanner.nextInt();
        scanner.nextLine(); // vider le buffer
    
        double prix = 0.0;
        if (choix == 1) {
            System.out.print("Vetement à repasser ? (true/false) : ");
            boolean repassage = scanner.nextBoolean();
            scanner.nextLine();
            prix = ajouter(client, categorie, repassage);
        } else if (choix == 2) {
            prix = ajouter(client, categorie);
        } else if (choix == 3) {
            System.out.print("Type de tache (1: sueur, 2: vin, 3: graisse, 4: encre) : ");
            int typeTache = scanner.nextInt();
            scanner.nextLine();
            prix = ajouter(client, categorie, typeTache);
        }
    
        System.out.println("Depot enregistré avec succes ! Prix de la prestation : " + prix + " euros");
    }

    // Permet d'enregistrer la récupération d'un vêtement
    public void retirer() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nom = scanner.nextLine();
        System.out.print("Numero de telephone : ");
        String tel = scanner.nextLine();
    
        System.out.println("=== Vetements en cours pour ce client ===");
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d.getClient().getNom().equals(nom) && d.getClient().getTel().equals(tel) && d.getDateR() == null) {
                System.out.println("Depot numero " + d.getNum() + " du " + d.getDateD());
            }
        }
    
        System.out.print("Entrez le numéro du depot a retirer : ");
        int numDepot = scanner.nextInt();
        scanner.nextLine();
    
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getNum() == numDepot) {
                tabDepots[i].retirer();
                System.out.println("Retrait enregistre pour le depot numero " + numDepot);
                return;
            }
        }
        System.out.println("Depot introuvable.");
    }

    // Liste les dépôts effectués à une date donnée
    public void lister(LocalDate dateD) {
        System.out.println("=== Depots du " + dateD + " ===");
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getDateD().toLocalDate().equals(dateD)) {
                System.out.println(tabDepots[i].toString());
                System.out.println("-------------------");
            }
        }
    }

    // Liste les dépôts d'un client entre deux dates
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        System.out.println("=== Depots de " + nom + " entre " + dateDeb + " et " + dateFin + " ===");
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            LocalDate dateDepot = d.getDateD().toLocalDate();
            if (d.getClient().getNom().equals(nom) && d.getClient().getTel().equals(tel)) {
                if (!dateDepot.isBefore(dateDeb) && !dateDepot.isAfter(dateFin)) {
                    System.out.println(d.toString());
                    System.out.println("-------------------");
                }
            }
        }
    }

    public void depuisFichierClients() {
        File file = new File(FICH_CLIENTS);
        if (!file.exists()) {
            System.out.println("Chargement du fichier des clients : aucun fichier");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            nbreClients = 0;
            
            // On lit la ligne directement dans la condition du while
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] infos = line.split(" : ");
                    
                    // On utilise directement les méthodes ajouter() existantes de l'Etablissement
                    if (infos.length == 2) {
                        ajouter(infos[0], infos[1]);
                    } else if (infos.length >= 3) {
                        ajouter(infos[0], infos[1], infos[2]);
                    }
                }
            }
            br.close();
            System.out.println("Chargement du fichier des clients : OK");
        } catch (java.io.IOException e) {
            System.out.println("Erreur de chargement : " + e.getMessage());
        }
    }

   // Méthode pour charger les dépôts
    public void depuisFichierDepots() {
        try {
            File file = new File(FICH_DEPOTS);
            
            if (!file.exists()) {
                System.out.println("Chargement du fichier des depots : aucun fichier");
                return;
            }
            
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            
            nbreDepots = 0;
            String line = br.readLine();

            while (line != null) {
                // 1. Lire la première ligne (numéro et dates)
                String[] p1 = line.split(" : ");
                int num = Integer.parseInt(p1[0]);
                LocalDateTime dateD = LocalDateTime.parse(p1[1]);
                
                LocalDateTime dateR = null;
                if (p1.length > 2) {
                    dateR = LocalDateTime.parse(p1[2]);
                }
                                
                // 2. Lire la deuxième ligne (le client)
                String lineClient = br.readLine();
                String[] pClient = lineClient.split(" : ");
                String nomClient = pClient[0];
                String telClient = pClient[1];
                
                Client client = rechercher(nomClient, telClient);
                if (client == null) {
                    client = ajouter(nomClient, telClient);
                }
                
                // 3. Lire la troisième ligne (la prestation et le prix)
                String linePrest = br.readLine();
                String[] pPrest = linePrest.split(" : ");
                char categorie = pPrest[0].charAt(0);
                            
                Prestation prest = null;
                double prix = 0.0;
                
                // On vérifie le type de prestation selon ce qu'il y a dans le tableau pPrest
                if (pPrest.length == 3 && (pPrest[1].equals("true") || pPrest[1].equals("false"))) {
                    boolean repassage = Boolean.parseBoolean(pPrest[1]);
                    prest = new PrestationExpress(categorie, repassage);
                    prix = Double.parseDouble(pPrest[2]);
                } 
                else if (pPrest.length == 3) {
                    int typeTache = Integer.parseInt(pPrest[1]);
                    prest = new PrestationIntensive(categorie, typeTache);
                    prix = Double.parseDouble(pPrest[2]);
                } 
                else {
                    prest = new PrestationStandard(categorie);
                    prix = Double.parseDouble(pPrest[1]);
                }
                
                // 4. Créer le dépôt et l'ajouter dans le tableau de l'établissement
                Depot depot;
                
                if (dateR == null)
                    depot= new Depot(num, client, prest, prix, dateD);
                else
                    depot= new Depot(num, client, prest, prix, dateD, dateR);
                
                tabDepots[nbreDepots] = depot;
                nbreDepots++;
                
                // Lire la ligne suivante pour continuer la boucle
                line = br.readLine();
            }
            
            br.close();
            fr.close();
            System.out.println("Chargement du fichier des depots : OK");
        } catch (Exception e) {
            System.out.println("Erreur chargement depots");
            e.printStackTrace();
        }
    }
    
    // Méthode pour sauvegarder tous les clients dans le fichier texte
    public void versFichierClients() {
        try (FileWriter fw = new FileWriter(FICH_CLIENTS)) {
            for (int i = 0; i < nbreClients; i++) {
                fw.write(tabClients[i].versFichier() + "\n");
            }
            fw.close();
        } catch (java.io.IOException e) {
            System.out.println("Erreur lors de la sauvegarde des clients : " + e.getMessage());
        }
    }
    
    // Méthode pour sauvegarder les dépôts
    public void versFichierDepots() {
        try {
            FileWriter fw = new FileWriter(FICH_DEPOTS);
            for (int i = 0; i < nbreDepots; i++) {
                fw.write(tabDepots[i].versFichier() + "\n");
            }
            fw.close();
        } catch (Exception e) {
            System.out.println("Erreur lors de la sauvegarde des depots.");
        }
    }
}
