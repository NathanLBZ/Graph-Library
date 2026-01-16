package Entities;

import java.io.Serializable;

public class Restaurant implements Serializable {
    private static final long serialVersionUID = 1L;
    
    String nom;

    public Restaurant(String nomD) {
        this.nom = nomD;
    }

    @Override
    public String toString() {
        return "(Restaurant : " + nom + ")";
    }

    public String getNom() {
        return this.nom;
    }
}
