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
        
        p1 = new PrestationExpress('A',true);
        System.out.println(" 1er prestation = "+ p1);
        
        
        
        
        
        
    
    }
    
}
