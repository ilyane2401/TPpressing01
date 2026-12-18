/*- categorie : char //catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd)
+ Prestation (categorie : char)
+ toString () : String 
*/
package tppressing;

/**
 *
 * @author haida
 */
// Classe mère de PrestationStandard et PrestationExpress
// elle ne peut pas etre instanciée directement.
public abstract class Prestation { 
    
    //catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd) 
    private char categorie;
    
    public Prestation(char categorie){
        
        this.categorie = categorie; // initialisation de l'attribut avec la valuer reçue en paramètre 
        
    }
    // Accesseur getter permet d'obtenir la catégorie du vêtement.
    public char getCategorie(){
        return categorie;
    }
    
    //Calcule le prix de la phase de lavage selon la catégorie du vêtement.
    //La ligne 0 de tabTarifs correspond aux tarifs du lavage.
    //L'expression (categorie - 'A') convertit le caractère en indice de colonne
    public double lavage(double[][] tabTarifs){
        return tabTarifs[0][categorie - 'A'];
    
    }
    
    // Calcule le prix de la phase de séchage selon la catégorie du vêtement.
    //La ligne 1 de tabTarifs correspond aux tarifs du séchage.
    public double sechage(double[][] tabTarifs){
        return tabTarifs[1][categorie - 'A'];
        
    }
    
    // Calcule le prix de la phase de détachage.
    //tarif nul car, une prestation de base ne comprend pas de détachage
    //Cette méthode est destinée à être redéfinie dans les sous-classes qui incluent un détachage.
    
    public double detachage(double[][] tabTarifs) {
        return 0;
    }
    
    //Calcule le prix total de base d'une prestation lavage et séchage.
    //Cette méthode est redéfinie dans les sous-classes pour ajouter le détachage et le repassage.
    public abstract double nettoyage(double[][] tabTarifs);
    
    
    public abstract String versFichier();    
    //La méthode retourne le texte qui décrit la prestation  
    @Override
    public String toString(){
        
        return "categorie "+ categorie;
    
    
    }
        
       
}
