package Aretes;

import Nodes.Noeud;

/**
 * Représente une arête pondérée (weighted edge) d'un graphe non orienté.
 * Une arête pondérée associe un poids (valeur numérique) entre deux nœuds.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class AretePondere extends Arete{
    /** Poids de l'arête */
    int poids;

    /**
     * Construit une arête pondérée entre deux nœuds.
     *
     * @param a le premier nœud
     * @param b le deuxième nœud
     * @param p le poids de l'arête
     */
    public AretePondere(Noeud a, Noeud b, int p) {
        super(a, b);
        this.poids = p;
    }

    /**
     * Retourne le poids de cette arête.
     *
     * @return le poids
     */
    public int getPoids() {
        return this.poids;
    }

    /**
     * Retourne une représentation textuelle de l'arête pondérée.
     *
     * @return une chaîne de caractères au format "noeudA--(poids)--noeudB"
     */
    @Override
    public String toString() {
        return noeudA + "--(" + poids + ")--" + noeudB;
    }

    /**
     * Compare cette arête pondérée avec un autre objet.
     * Deux arêtes pondérées sont égales si elles relient les mêmes nœuds et ont le même poids.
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
        AretePondere a = (AretePondere) o;  
        if ((   this.getNoeudA().equals(a.getNoeudA()) && 
                this.getNoeudB().equals(a.getNoeudB()) &&
                this.poids == a.getPoids())) {
            return true;
        }
        return false;
    }

    /**
     * Retourne le code hash de cette arête pondérée.
     *
     * @return la somme des codes hash des deux nœuds et du poids
     */
    @Override
    public int hashCode() {
        return noeudA.hashCode() + noeudB.hashCode() + poids;
    }
}
