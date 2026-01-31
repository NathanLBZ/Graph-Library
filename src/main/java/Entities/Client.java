package Entities;

import java.io.Serializable;

/**
 * Représente un client dans le système de logistique.
 * Un client a un nom et peut être sérialisé.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class Client implements Serializable {
    private static final long serialVersionUID = 1L;
    
    /** Nom du client */
    String nom;

    /**
     * Construit un client avec un nom spécifié.
     *
     * @param nomD le nom du client
     */
    public Client(String nomD) {
        this.nom = nomD;
    }

    /**
     * Retourne une représentation textuelle du client.
     *
     * @return une chaîne de caractères au format "(Client : nom)"
     */
    @Override
    public String toString() {
        return "(Client : " + nom + ")";
    }

    /**
     * Retourne le nom du client.
     *
     * @return le nom du client
     */
    public String getNom() {
        return this.nom;
    }
}
