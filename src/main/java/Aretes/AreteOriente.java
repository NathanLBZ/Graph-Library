package Aretes;

import Nodes.Noeud;

/**
 * Représente une arête orientée (directed edge) d'un graphe.
 * Une arête orientée a une direction du nœud A vers le nœud B.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class AreteOriente extends Arete {
    /**
     * Construit une arête orientée entre deux nœuds.
     *
     * @param a le nœud source
     * @param b le nœud destination
     */
    public AreteOriente(Noeud a, Noeud b) {
        super(a, b);
    }

    /**
     * Compare cette arête orientée avec un autre objet.
     * Deux arêtes orientées sont égales si elles ont les mêmes nœud source et destination.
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
        if ((this.getNoeudA().equals(a.getNoeudA()) && this.getNoeudB().equals(a.getNoeudB()))) {
            return true;
        }
        return false;
    }

    /**
     * Retourne le code hash de cette arête orientée.
     *
     * @return la somme des codes hash des deux nœuds
     */
    @Override
    public int hashCode() {
        return noeudA.hashCode() + noeudB.hashCode();
    }

    /**
     * Retourne une représentation textuelle de l'arête orientée.
     *
     * @return une chaîne de caractères au format "noeudA-->noeudB"
     */
    @Override
    public String toString() {
        return noeudA + "-->" + noeudB;
    }
}
