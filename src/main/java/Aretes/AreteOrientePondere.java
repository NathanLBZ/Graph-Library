package Aretes;

import Nodes.Noeud;

/**
 * Représente une arête orientée et pondérée (directed weighted edge) d'un graphe.
 * Combine les propriétés d'orientation et de poids.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class AreteOrientePondere extends AreteOriente{
    /** Arête pondérée interne représentant le poids */
    AretePondere arrPonderee;

    /**
     * Construit une arête orientée pondérée entre deux nœuds.
     *
     * @param a le nœud source
     * @param b le nœud destination
     * @param poids le poids de l'arête
     */
    public AreteOrientePondere(Noeud a, Noeud b, int poids) {
        super(a, b);
        arrPonderee = new AretePondere(a, b, poids);
    }

    /**
     * Retourne le poids de cette arête orientée pondérée.
     *
     * @return le poids
     */
    public int getPoids() {
        return arrPonderee.getPoids();
    }
    
    /**
     * Retourne une représentation textuelle de l'arête orientée pondérée.
     *
     * @return une chaîne de caractères au format "noeudA--(poids)-->noeudB"
     */
    @Override
    public String toString() {
        return super.getNoeudA() + "--(" + arrPonderee.getPoids() + ")-->" + super.getNoeudB();
    } 
}
