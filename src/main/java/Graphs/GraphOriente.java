package Graphs;

import Nodes.*;
import Aretes.*;
import Entities.Couple;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/**
 * Représente un graphe orienté (directed graph).
 * Un graphe orienté utilise des arêtes orientées où chaque arête a une direction.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class GraphOriente extends Graph {

    /**
     * Construit un graphe orienté vide.
     */
    public GraphOriente() {
        super();
    }

    /**
     * Ajoute une arête orientée entre deux nœuds.
     *
     * @param n1 le nœud source
     * @param n2 le nœud destination
     * @return true si l'arête a été ajoutée, false sinon
     */
    @Override
    public boolean ajouterArete(Noeud n1, Noeud n2) {
        AreteOriente a = new AreteOriente(n1, n2);
        if (this.areteEstPresente(a)) {
            return false;
        }
        this.listeAretes.add(a);
        return true;
    }

    /**
     * Ajoute une arête orientée au graphe.
     *
     * @param a l'arête orientée à ajouter
     * @return true si l'arête a été ajoutée, false si elle est déjà présente
     */
    public boolean ajouterArete(AreteOriente a) {
        if (this.areteEstPresente(a)) {
            return false;
        }
        this.listeAretes.add(a);
        return true;
    }

    /**
     * Retire une arête orientée du graphe.
     *
     * @param a l'arête orientée à retirer
     */
    public void retirerArete(AreteOriente a) {
        listeAretes.remove(a);
    }

    /**
     * Affiche la liste des arêtes orientées du graphe.
     */
    @Override
    public void afficheAretes() {
        System.out.println("\nListe des arêtes :");
        for (Arete a : this.listeAretes()) {
            System.out.println(a.getNoeudA() + "-->" + a.getNoeudB());
        }
    }

    /**
     * Calcule le degré entrant d'un nœud (nombre d'arêtes entrantes).
     *
     * @param n le nœud
     * @return le degré entrant
     */
    public int degreEntrant(Noeud n) {
        int deg = 0;
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudB().equals(n)) {
                deg++;
            }
        }
        return deg;
    }

    /**
     * Calcule le degré sortant d'un nœud (nombre d'arêtes sortantes).
     *
     * @param n le nœud
     * @return le degré sortant
     */
    public int degreSortant(Noeud n) {
        int deg = 0;
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudA().equals(n)) {
                deg++;
            }
        }
        return deg;
    }

    /**
     * Retourne la liste des nœuds prédécesseurs d'un nœud.
     *
     * @param n le nœud
     * @return la liste des nœuds entrants
     */
    public List<Noeud> neighborsEntrant(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>();
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudB().equals(n)) {
                neighbors.add(this.listeAretes.get(i).getNoeudA());
            }
        }
        return neighbors;
    }

    /**
     * Retourne la liste des nœuds successeurs d'un nœud.
     *
     * @param n le nœud
     * @return la liste des nœuds sortants
     */
    public List<Noeud> neighborsSortant(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>();
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudA().equals(n)) {
                neighbors.add(this.listeAretes.get(i).getNoeudB());
            }
        }
        return neighbors;
    }

    /**
     * Effectue une traversée en profondeur récursive orientée.
     *
     * @param n le nœud de départ
     * @param E la liste des nœuds visités
     * @return la liste des nœuds visités en profondeur
     */
    @Override
    public List<Noeud> DFSrec(Noeud n, List<Noeud> E) {
        E.add(n);
        for (Noeud u : this.neighborsSortant(n)) {
            if (!E.contains(u)) {
                DFSrec(u, E);
            }
        }
        return E;
    }

    /**
     * Effectue une traversée en largeur récursive orientée.
     *
     * @param file la file des nœuds à traiter
     * @param E la liste des nœuds visités
     * @return la liste des nœuds visités en largeur
     */
    @Override
    public List<Noeud> BFSrec(Queue<Noeud> file, List<Noeud> E) {
        if (!file.isEmpty()) {
            Noeud n = file.remove();
            for (Noeud u : this.neighborsSortant(n)) {
                if (!E.contains(u) && !file.contains(u)) {
                    file.add(u);
                    E.add(u);
                }
            }
            BFSrec(file, E);
        }
        return E;
    }

    /**
     * Trouve le chemin le plus court entre deux nœuds en utilisant l'algorithme de Dijkstra (orienté).
     *
     * @param nDep le nœud de départ
     * @param nArr le nœud d'arrivée
     * @return la liste des nœuds formant le chemin le plus court
     */
    @Override
    public List<Noeud> dijkstra(Noeud nDep, Noeud nArr) {
        Map<Noeud, Integer> distance = new HashMap<>();
        Map<Noeud, Noeud> parent = new HashMap<>();

        for (Noeud n : this.listeNoeuds) {
            distance.put(n, Integer.MAX_VALUE);
            parent.put(n, null);
        }
        distance.put(nDep, 0);

        Set<Noeud> visite = new HashSet<>();
        PriorityQueue<Couple> tas = new PriorityQueue<>();

        tas.add(new Couple(0, nDep));

        while (!tas.isEmpty()) {
            Couple c = tas.poll();
            Noeud u = c.getNoeud();
            int dist = c.getDist();

            if (visite.contains(u)) {
                continue;
            }
            visite.add(u);

            for (Noeud v : neighborsSortant(u)) {
                if (!visite.contains(v)) {
                    int newDist = dist + 1;

                    if (newDist < distance.get(v)) {
                        distance.put(v, newDist);
                        parent.put(v, u);
                        tas.add(new Couple(newDist, v));
                    }
                }
            }
        }

        List<Noeud> chemin = new ArrayList<>();
        Noeud current = nArr;

        // Remonter du noeud d'arrivée au noeud de départ
        while (current != null) {
            chemin.add(0, current);
            current = parent.get(current);
        }

        int distFinale = distance.get(nArr);
        return chemin;
    }
}
