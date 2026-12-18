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

/**
 *
 * @author haida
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


public Etablissement(String nom, double[][] tabTarifs) {
    this.nom = nom;
    this.tabTarifs = tabTarifs;
    this.nbreClients = 0;
    this.nbreDepots = 0;
    this.tabClients = new Client[MAX_CLIENTS];
    this.tabDepots = new Depot[MAX_DEPOTS];
}
/**
     * Méthode permettant d'afficher toutes les informations de l'établissement :
     * son nom, sa grille tarifaire, la liste des clients et la liste des dépôts.
     */
public void afficher() {
    System.out.println("=== Établissement : " + this.nom + " ===");

    // 1. Affichage des tarifs (lignes = phases, colonnes = catégories A, B, C)
    System.out.println("\n--- Grille des tarifs (€) ---");
    String[] phases = {"Lavage   ", "Séchage  ", "Détachage", "Repassage"};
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
    System.out.println("\n--- Liste des dépôts (" + this.nbreDepots + ") ---");
    for (int i = 0; i < this.nbreDepots; i++) {
        System.out.println(this.tabDepots[i].toString());
        System.out.println("-------------------------");
    }
}
// Recherche un client par son nom et son téléphone
public Client rechercher(String nom, String tel) {
    for (int i = 0; i < this.nbreClients; i++) {
        if (this.tabClients[i].getNom().equals(nom) && this.tabClients[i].getTel().equals(tel)) {
            return this.tabClients[i];
        }
    }
    return null;
}

// Ajout avec nom et téléphone
public Client ajouter(String nom, String tel) {
    // Si le client existe déjà, on le retourne
    Client existant = rechercher(nom, tel);
    if (existant != null) {
        return existant;
    }
    if (nbreClients >= MAX_CLIENTS) {
        return null; // Tableau plein
    }
    
    Client nouveau = new Client(nom, tel);
    int pos = 0;
    while (pos < nbreClients && tabClients[pos].placerApres(nouveau)) {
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
    Client c = ajouter(nom, tel);
    // Si le client vient d'être créé ou mis à jour, on peut lui affecter l'email si nécessaire
    // (ou gérer la création directe avec email selon votre constructeur Client)
    return c;
}

// Exemple pour la prestation standard (à adapter pour express et intensive)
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

}

