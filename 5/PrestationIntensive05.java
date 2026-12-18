/*- typeTache : int //type de la tache à nettoyer (1 : sueur, 2 : vin, 3 : graisse, 4 : encre)
- MAJORATIONS : static final double[] //majorations appliquées pour chaque type de tache
+ PrestationIntensive (categorie : char, typeTache : int)
+ toString () : String 
*/
package tppressing;

/**
 *
 * @author haida
 */
public class PrestationIntensive extends PrestationStandard {

    private int typeTache; //type de la tache à nettoyer (1 : sueur, 2 : vin, 3 : graisse, 4 : encre) 
    private static final double[] MAJORATIONS = {0.1,0.2,0.3,0.4}; //majorations appliquées pour chaque type de tache 

    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }    
 
    @Override
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
}

    @Override
    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
}
        
    @Override
    public String toString() {
        
        return super.toString() + "\n" + " traitement intensif, type de tache : " + typeTache + "\n" + " majorations : " + MAJORATIONS[typeTache - 1]*100 + "%";
    }
    
    @Override
    public String versFichier() {
        return getCategorie() + " : " + typeTache;
    }   
}
