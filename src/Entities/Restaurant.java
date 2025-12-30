package Entities;

public class Restaurant {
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
