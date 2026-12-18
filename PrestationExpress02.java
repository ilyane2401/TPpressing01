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
//Le client choisit de faire repasser son vêtement ou non.
//c'est une sous-classe de Prestation.
public class PrestationExpress extends Prestation {
    
    // true si le vêtement doit être repassé, false sinon
    private boolean repassage; 
    
    public PrestationExpress(char categorie, boolean repassage){
        
        super(categorie); // appel du constructeur de la classe mère Prestation
        this.repassage = repassage;
      
    }
    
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
    
}