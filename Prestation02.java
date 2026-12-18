/*
 * TDTP3 groupe Cb
 * LY VU, HAIDA
 * Novembre 2026
 */
package tppressing;

/**
 *
 * @author gaoho
 */
// Classe mère de PrestationStandzrd et PrestationExpress
public class Prestation { 
    
    //catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd) 
    private char categorie;
    
    public Prestation(char categorie){
        
        this.categorie = categorie; // initialisation de l'attribut avec la valuer reçue en paramètre 
        
    }
    
    public char getCategorie(){
        return categorie;
    }
    
    
    public double lavage(double[][] tabTarifs){
        return tabTarifs[0][categorie - 'A'];
    
    }
    
    public double sechage(double[][] tabTarifs){
        return tabTarifs[1][categorie - 'A'];
        
    }
    
    public double nettoyage(double[][] tabTarifs){
        return lavage (tabTarifs) + sechage(tabTarifs);
        
    }
    
    
        
    //La méthode retourne le texte qui décrit la prestation  
    @Override
    public String toString(){
        
        return "categorie "+ categorie;
    
    
    }
        
       
}
