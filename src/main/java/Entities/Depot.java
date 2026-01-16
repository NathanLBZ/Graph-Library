package Entities;

import java.io.Serializable;

public class Depot implements Serializable {
    private static final long serialVersionUID = 1L;
    
    String nom;

    public Depot(String nomD) {
        this.nom = nomD;
    }

    @Override
    public String toString() {
        return "(Dépot : " + nom + ")";
    }

    public String getNom() {
        return this.nom;
    }
}
