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
public class TPPressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // on va créer deux client pour tester chaque constructeur dans la classe Client
        Client c1,c2;
        
        c1 = new Client(" toto ","07 45 20 45 62");
        System.out.println(" 1er client = "+ c1);
        
        c2 = new Client(" titi ","06 77 59 77 45", " titi@gmail.com");
        System.out.println(" 2e client = "+ c2);
        
        PrestationExpress p1;
        PrestationExpress p2;
        
        p1 = new PrestationExpress('A',true);
        System.out.println(" 1er prestation = "+ p1);
        
        p2 = new PrestationExpress('B', false);
        System.out.println(" 2e prestation = "+ p2);
        
        PrestationStandard p3;
        
        p3 = new PrestationStandard('B');
        System.out.println(p3);
        
        PrestationIntensive p5;
        
        p5= new PrestationIntensive('C', 2);
        System.out.println(" Prestation intensive = " + p5);

    // tarif de l'etablissement    
    double[][] tabTarifs = {
        {8, 12, 14},
        {4, 4.2, 4.4},
        {3, 4.5, 5.25},
        {5, 5, 8}
    };
        Prestation p0 = new Prestation('C');
        System.out.println("Prestation C : lavage = " + String.format("%.2f", p0.lavage(tabTarifs)));
        System.out.println("Prestation C : sechage = " + String.format("%.2f", p0.sechage(tabTarifs)));
        System.out.println("Prestation C : nettoyage = " + String.format("%.2f", p0.nettoyage(tabTarifs)));
        
        
        System.out.println("Express A avec repassage : " + String.format("%.2f", p1.nettoyage(tabTarifs)));
        System.out.println("Express B sans repassage : " + String.format("%.2f", p2.nettoyage(tabTarifs)));
        System.out.println("Standard B : " + String.format("%.2f", p3.nettoyage(tabTarifs)));
        System.out.println("Intensive C vin : " + String.format("%.2f", p5.nettoyage(tabTarifs)));
        
        PrestationIntensive p6 = new PrestationIntensive('A', 1);
        System.out.println("Intensive A sueur : " + String.format("%.2f", p6.nettoyage(tabTarifs)));
        
        System.out.println("Prix p1 (Express A + repassage) : " + p1.nettoyage(tabTarifs));
        System.out.println("Prix p2 (Express B sans repassage) : " + p2.nettoyage(tabTarifs));
        
        System.out.println("Standard B (detachage seul) : " + String.format("%.2f", p3.detachage(tabTarifs)));
    
    }
   
}
