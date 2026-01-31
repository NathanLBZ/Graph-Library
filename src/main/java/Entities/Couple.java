package Entities;

import Nodes.Noeud;
import java.io.Serializable;

/**
 * Représente un couple (distance, nœud) utilisé pour l'algorithme de Dijkstra.
 * Permet de stocker la distance d'un nœud et le nœud lui-même.
 * Implémente Comparable pour permettre le tri par distance.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class Couple implements Comparable<Couple>, Serializable {
    private static final long serialVersionUID = 1L;
    
    /** Distance associée au nœud */
    int dist;
    /** Nœud associé à la distance */
    Noeud u;

    /**
     * Construit un couple (distance, nœud).
     *
     * @param d la distance
     * @param n le nœud
     */
    public Couple(int d, Noeud n) {
        this.dist = d;
        this.u = n;
    }

    /**
     * Retourne la distance de ce couple.
     *
     * @return la distance
     */
    public int getDist() {
        return this.dist;
    }

    /**
     * Modifie la distance de ce couple.
     *
     * @param d la nouvelle distance
     */
    public void setDist(int d) {
        this.dist = d;
    }

    /**
     * Retourne le nœud de ce couple.
     *
     * @return le nœud
     */
    public Noeud getNoeud() {
        return this.u;
    }

    /**
     * Modifie le nœud de ce couple.
     *
     * @param n le nouveau nœud
     */
    public void setNoeud(Noeud n) {
        this.u = n;
    }

    /**
     * Compare ce couple avec un autre couple par distance.
     *
     * @param autre le couple à comparer
     * @return une valeur négative si cette distance est inférieure, zéro si égale,
     *         une valeur positive si supérieure
     */
    @Override
    public int compareTo(Couple autre) {
        return Integer.compare(this.dist, autre.dist);
    }
}
