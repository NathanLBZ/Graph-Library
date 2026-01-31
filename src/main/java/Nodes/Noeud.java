package Nodes;

import java.io.Serializable;

/**
 * Représente un nœud (vertex) dans un graphe.
 * Un nœud possède une étiquette qui peut être de n'importe quel type d'objet.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class Noeud implements Serializable {
    private static final long serialVersionUID = 1L;
    
    /** Étiquette du nœud */
    Object etiquette;

    /**
     * Méthode main pour tester la classe Noeud.
     *
     * @param args arguments de la ligne de commande (inutilisés)
     */
    public static void main(String[] args) {
        Noeud n1 = new Noeud(1);
        System.out.println(n1.getNoeud());
    }

    /**
     * Construit un nœud avec une étiquette spécifiée.
     *
     * @param etiq l'étiquette du nœud
     */
    public Noeud(Object etiq) {
        this.etiquette = etiq;
    }

    /**
     * Retourne l'étiquette de ce nœud.
     *
     * @return l'étiquette du nœud
     */
    public Object getNoeud() {
        return this.etiquette;
    }

    /**
     * Retourne une représentation textuelle du nœud.
     *
     * @return la valeur de l'étiquette convertie en chaîne de caractères
     */
    @Override
    public String toString() {
        return String.valueOf(this.etiquette);
    }

    /**
     * Compare ce nœud avec un autre objet.
     * Deux nœuds sont égaux s'ils ont la même étiquette.
     *
     * @param o l'objet à comparer
     * @return true si les nœuds sont égaux, false sinon
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Noeud)) {
            return false;
        }
        Noeud n = (Noeud) o;
        return this.etiquette.equals(n.etiquette);
    }
    
    /**
     * Retourne le code hash de ce nœud.
     *
     * @return le code hash de l'étiquette
     */
    @Override
    public int hashCode() {
        return etiquette.hashCode();
    }
}
