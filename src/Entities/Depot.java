package Entities;

public class Depot {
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
