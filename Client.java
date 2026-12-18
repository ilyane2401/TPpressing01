/*
 * TDTP3 groupe Cb
 * LY VU, HAIDA
 * Novembre 2026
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
    
    public Client(String nom, String tel){
        
        this.nom = nom;
        this.tel = tel;
        this.email = null;
        
    }
    
    public Client(String nom, String tel, String email){
        
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    
    }
    
    public String toString(){
        
        if (email == null){
            return nom + ": " +tel;
        } else{
            return nom + ": " +tel + ", "+email;
            
        }
    
    }
        
}
