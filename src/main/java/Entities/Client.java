package Entities;

import java.io.Serializable;

public class Client implements Serializable {
    private static final long serialVersionUID = 1L;
    
    String nom;

    public Client(String nomD) {
        this.nom = nomD;
    }

    @Override
    public String toString() {
        return "(Client : " + nom + ")";
    }

    public String getNom() {
        return this.nom;
    }
}
