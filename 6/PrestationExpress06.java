/*- repassage : boolean //true si le vêtement doit être repassé, false sinon
+ PrestationExpress (categorie : char, repassage : boolean)
+ toString () : String 
*/
package tppressing;

/**
 *
 * @author haida
 */
//Le client choisit de faire repasser son vêtement ou non.
//c'est une sous-classe de Prestation.
public class PrestationExpress extends Prestation {
    
    // true si le vêtement doit être repassé, false sinon
    private boolean repassage; 
    
    public PrestationExpress(char categorie, boolean repassage){
        
        super(categorie); // appel du constructeur de la classe mère Prestation
        this.repassage = repassage;
      
    }
    
    // Redéfinit le calcul du prix total pour une prestation express.
    // Additionne le prix de base lavage et séchage et ajoute le tarif du repassage
    // Si le client demande repassage ( pas obligatoire dans prestationExpress) alors les 4 lignes qui suivent,
    //calcul le prix de la prestation express en prenant en compte le repassage. Seulement si repassage express est true.
    public double nettoyage(double[][]tabTarifs){
        double prix = lavage(tabTarifs)+ sechage(tabTarifs);
        if (repassage){
            prix += tabTarifs[3][getCategorie() - 'A'];
            
        }
        return prix;
    }
    
    @Override
    public String toString(){
        
        if(repassage){
            return "Prestation express "+ super.toString()+ " repassage : oui ";
        } else{
            return "Prestation express "+ super.toString()+ " repassage : non";
        }
    
    
    }
    
    @Override
    public String versFichier() {
        return getCategorie() + " : " + repassage;
    }
}