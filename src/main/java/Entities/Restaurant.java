package Entities;

import java.io.Serializable;

/**
 * Représente un restaurant dans le système de logistique.
 * Un restaurant est un point d'enlèvement ou de livraison et peut être sérialisé.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class Restaurant implements Serializable {
    private static final long serialVersionUID = 1L;
    
    /** Nom du restaurant */
    String nom;

    /**
     * Construit un restaurant avec un nom spécifié.
     *
     * @param nomD le nom du restaurant
     */
    public Restaurant(String nomD) {
        this.nom = nomD;
    }

    /**
     * Retourne une représentation textuelle du restaurant.
     *
     * @return une chaîne de caractères au format "(Restaurant : nom)"
     */
    @Override
    public String toString() {
        return "(Restaurant : " + nom + ")";
    }

    /**
     * Retourne le nom du restaurant.
     *
     * @return le nom du restaurant
     */
    public String getNom() {
        return this.nom;
    }
}
