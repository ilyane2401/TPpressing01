/*- nom : String //nom du client
- tel : String //numéro de téléphone
- email : String //adresse électronique
+ Client (nom : String, tel: String) //constructeur qui permet de créer un client en donnant un nom et
un numéro de téléphone
+ Client (nom : String, tel : String, email : String) //constructeur qui permet de créer un client en
donnant en plus une adresse électronique, lorsqu’elle est renseignée
+ toString () : String 
*/
package tppressing;

import java.util.Scanner;

/**
 *
 * @author gaoho
 */
public class Client {
    
    private String nom;
    private String tel;
    private String email;
    
    //constructeur qui permet de créer un client en donnant un nom et un numéro de téléphone    
    public Client(String nom, String tel){
        
        this.nom = nom;
        this.tel = tel;
          
    }
    
    //constructeur qui permet de créer un client en donnant en plus une adresse électronique,
    //lorsqu’elle est renseignée 
    public Client(String nom, String tel, String email){
        
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    
    }
    
    @Override
    public String toString(){
        
        if (email == null){
            return nom + ": " +tel;
        } else{
            return nom + ": " +tel + ", "+email;
        }
    }
    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }

    public String getEmail() {
        return email;
    }
    
    public boolean placerApres(Client autre){ // methode pour avoir les clients trié par ordre lexicolographique
        int comp = this.nom.compareTo(autre.nom);
        if (comp == 0){
            return this.tel.compareTo(autre.tel) >0;
        }
        return comp >0;
    }
    
    public String versFichier() {
        if (email == null || email.isEmpty()) {
            return nom + " : " + tel;
        } else {
            return nom + " : " + tel + " : " + email;
        }
    }     
}
