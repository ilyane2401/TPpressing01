/*+ PrestationStandard (categorie : char)
+ toString () : String 
*/
package tppressing;

/**
 *
 * @author haida
 */
//La méthode comprend le détachage, le lavage, le séchage et le repassage
//c'est une sous classe de Prestation
public class PrestationStandard extends Prestation { 
    
    public PrestationStandard(char categorie){
        
        super(categorie); // appel du constructeur de la classe mère Prestation
        
    }
    
    public double detachage(double[][] tabTarifs) {
    return tabTarifs[2][getCategorie() - 'A'];
}

    
    public double nettoyage(double[][] tabTarifs) {
        return detachage(tabTarifs) + lavage(tabTarifs) + sechage(tabTarifs) + tabTarifs[3][getCategorie() - 'A'];
}
    
    @Override
    public String toString(){
        
        return " Prestation standard : "+ super.toString();
        
    }

    @Override
    public String versFichier() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
