package Entities;

import java.io.Serializable;

/**
 * Représente un dépôt dans le système de logistique.
 * Un dépôt est un point de départ pour les livraisons et peut être sérialisé.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class Depot implements Serializable {
    private static final long serialVersionUID = 1L;
    
    /** Nom du dépôt */
    String nom;

    /**
     * Construit un dépôt avec un nom spécifié.
     *
     * @param nomD le nom du dépôt
     */
    public Depot(String nomD) {
        this.nom = nomD;
    }

    /**
     * Retourne une représentation textuelle du dépôt.
     *
     * @return une chaîne de caractères au format "(Dépot : nom)"
     */
    @Override
    public String toString() {
        return "(Dépot : " + nom + ")";
    }

    /**
     * Retourne le nom du dépôt.
     *
     * @return le nom du dépôt
     */
    public String getNom() {
        return this.nom;
    }
}
