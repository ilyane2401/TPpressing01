/*- num : int //numéro du dépôt
- client : Client //client qui a déposé le vêtement
- prest : Prestation //prestation choisie
- prix : double //prix de la prestation
- dateD : LocalDateTime //jour et heure auxquels le dépôt a été effectué
- dateR : LocalDateTime //jour et heure auxquels le client a récupéré le vêtement
+ Depot (num : int, client : Client, prest : Prestation, prix : double, dateD : LocalDateTime)
+ toString () : String 
*/
package tppressing;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author gaoho
 */
public class Depot {
    private int num; // numéro du dépot
    private Client client; //client qui à déposé le vetement
    private Prestation prest; //prestation choisie
    private double prix; // prix de la prestation
    private LocalDateTime dateD; // jour et heure auxquels le dépot a été fait 
    private LocalDateTime dateR; // jour et heure auxquels le client récupère son vetement
  
    // constructeur pour créer un dépot au moment où le client dépose son vétement (
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num; 
        this.client = client; 
        this.prest = prest;
        this.prix = prix; 
        this.dateD = dateD;   
        this.dateR = null; // car au moment où le client dépose ses affaire et qu'il s'enregistre il n'y a pas de date ou le client peut récuperer ses affaires
    }

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD, LocalDateTime dateR) {
        this.num = num; 
        this.client = client; 
        this.prest = prest;
        this.prix = prix; 
        this.dateD = dateD;   
        this.dateR = dateR; // Utilisé à la lecture d'un fichier de sauvegarde des dépôts
    }

    public void retirer(){
        this.dateR = LocalDateTime.now();
    }
 
    public LocalDateTime getDateD() {
            return dateD;
        }

    public int getNum() {
        return num;
    }

    public Client getClient() {
        return client;
    }

    public Prestation getPrest() {
        return prest;
    }

    public double getPrix() {
        return prix;
    }

    public LocalDateTime getDateR() {
        return dateR;
    }
    
    @Override
    public String toString(){
        String s = num + " : " + dateD;
        if (dateR != null) { // si le vetement à été récupéré on ajoute la date de récupération au dossier du client
            s += " : " + dateR;
        }
        s += "\n" + client.toString() + "\n" + prest.toString() + " : " + prix + "euros";
        return s;
   
    }
 
    public String versFichier(){
        DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter formatHeure = DateTimeFormatter.ofPattern("HH:mm");
        String s = num + " : " + dateD.format(formatDate) +"T" + dateD.format(formatHeure);
        
        if (dateR != null){
            s += " : " + dateR.format(formatDate) +"T" + dateR.format(formatHeure);
        }
        s += "\n" + client.getNom() + " : " + client.getTel() +"\n";
        s += prest.versFichier() + " : " + prix;
        return s;
    }
}