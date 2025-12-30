package Entities;

public class Client {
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
