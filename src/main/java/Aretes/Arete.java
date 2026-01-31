package Aretes;

import Nodes.Noeud;
import java.io.Serializable;

/**
 * Représente une arête (edge) non orientée d'un graphe.
 * Une arête relie deux nœuds et peut être sérialisée.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class Arete implements Serializable {
    private static final long serialVersionUID = 1L;
    
    /** Premier nœud de l'arête */
    Noeud noeudA;
    /** Deuxième nœud de l'arête */
    Noeud noeudB;

    /**
     * Construit une arête entre deux nœuds.
     *
     * @param a le premier nœud
     * @param b le deuxième nœud
     */
    public Arete(Noeud a, Noeud b) {
        this.noeudA = a;
        this.noeudB = b;
    }

    /**
     * Retourne le premier nœud de l'arête.
     *
     * @return le nœud A
     */
    public Noeud getNoeudA() {
        return this.noeudA;
    }

    /**
     * Retourne le deuxième nœud de l'arête.
     *
     * @return le nœud B
     */
    public Noeud getNoeudB() {
        return this.noeudB;
    }

    /**
     * Compare cette arête avec un autre objet.
     * Deux arêtes sont égales si elles relient les mêmes nœuds (ordre indifférent).
     *
     * @param o l'objet à comparer
     * @return true si les arêtes sont égales, false sinon
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Arete a = (Arete) o;
        if ((this.getNoeudA().equals(a.getNoeudA()) && this.getNoeudB().equals(a.getNoeudB())) ||
            (this.getNoeudB().equals(a.getNoeudA()) && this.getNoeudA().equals(a.getNoeudB()))) {
            return true;
        }
        return false;
    }

    /**
     * Retourne le code hash de cette arête.
     *
     * @return la somme des codes hash des deux nœuds
     */
    @Override
    public int hashCode() {
        return noeudA.hashCode() + noeudB.hashCode();
    }

    /**
     * Retourne une représentation textuelle de l'arête.
     *
     * @return une chaîne de caractères au format "noeudA--noeudB"
     */
    @Override
    public String toString() {
        return noeudA + "--" + noeudB;
    }
}
