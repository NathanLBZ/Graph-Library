package Graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import Aretes.Arete;
import Aretes.AreteOriente;
import Aretes.AreteOrientePondere;
import Aretes.AretePondere;
import Entities.Couple;
import Nodes.Noeud;

/**
 * Représente un graphe orienté et pondéré (directed weighted graph).
 * Combine les propriétés d'orientation et de poids.
 * Utilise deux graphes internes : un graphe orienté et un graphe pondéré.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class GraphOrientePondere extends Graph {
    /** Graphe orienté interne */
    GraphOriente graphOrr;
    /** Graphe pondéré interne */
    GraphPondere graphPond;

    /**
     * Construit un graphe orienté pondéré vide.
     */
    public GraphOrientePondere() {
        this.graphOrr = new GraphOriente();
        this.graphPond = new GraphPondere();
    }

    /**
     * Retourne la liste des nœuds du graphe.
     *
     * @return la liste des nœuds
     */
    public List<Noeud> listeNoeuds() {
        return graphOrr.listeNoeuds();
    }

    /**
     * Retourne la liste des arêtes orientées pondérées du graphe.
     *
     * @return la liste des arêtes
     */
    public List<Arete> listeAretes() {
        List<Arete> liste = new ArrayList<>();

        for (int i = 0; i < graphOrr.nbAretes(); i++) {

            AretePondere ap = (AretePondere) graphPond.listeAretes().get(i);
            AreteOriente ao = (AreteOriente) graphOrr.listeAretes().get(i);

            AreteOrientePondere aop = new AreteOrientePondere(ap.getNoeudA(), ap.getNoeudB(), ap.getPoids());

            liste.add(aop);
        }

        return liste;
    }

    /**
     * Retourne le nombre de nœuds.
     *
     * @return le nombre de nœuds
     */
    @Override
    public int nbNoeuds() {
        return graphOrr.nbNoeuds();
    }

    /**
     * Retourne le nombre d'arêtes.
     *
     * @return le nombre d'arêtes
     */
    @Override
    public int nbAretes() {
        return graphOrr.nbAretes();
    }

    /**
     * Vérifie si un nœud est présent dans le graphe.
     *
     * @param n le nœud à chercher
     * @return true si le nœud est présent, false sinon
     */
    @Override 
    public boolean noeudEstPresent(Noeud n) {
        return graphOrr.noeudEstPresent(n);
    }

    /**
     * Ajoute un nœud au graphe.
     *
     * @param n le nœud à ajouter
     * @return true si le nœud a été ajouté
     */
    @Override 
    public boolean ajouterNoeud(Noeud n) {
        graphPond.ajouterNoeud(n);
        graphOrr.ajouterNoeud(n);
        return true;
    }

    /**
     * Vérifie si une arête orientée pondérée est présente.
     *
     * @param a l'arête à chercher
     * @return true si l'arête est présente, false sinon
     */
    public boolean areteEstPresente(AreteOrientePondere a) {
        AreteOriente A = new AreteOriente(a.getNoeudA(), a.getNoeudB());
        for (Arete arete : graphOrr.listeAretes()) {
            AreteOriente ao = (AreteOriente) arete;
            if (A.equals(ao)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Ajoute une arête orientée pondérée au graphe.
     *
     * @param a l'arête à ajouter
     * @return true si l'arête a été ajoutée, false sinon
     */
    public boolean ajouterArete(AreteOrientePondere a) {
        if (areteEstPresente(a)) {
            return false;
        }

        AreteOriente ao = new AreteOriente(a.getNoeudA(), a.getNoeudB());
        AretePondere ap = new AretePondere(a.getNoeudA(), a.getNoeudB(), a.getPoids());

        graphOrr.ajouterArete(ao);
        graphPond.ajouterArete(ap);
        return true;
    }

    /**
     * Retire une arête orientée pondérée du graphe.
     *
     * @param a l'arête à retirer
     */
    public void retirerArete(AreteOrientePondere a) {
        AreteOriente ao = new AreteOriente(a.getNoeudA(), a.getNoeudB());
        AretePondere ap = new AretePondere(a.getNoeudA(), a.getNoeudB(), a.getPoids());
        graphOrr.retirerArete(ao);
        graphPond.retirerArete(ap);
    }
    
    /**
     * Retourne les nœuds prédécesseurs d'un nœud.
     *
     * @param n le nœud
     * @return la liste des nœuds entrants
     */
    public List<Noeud> neighborsEntrant(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>(); 
        for (int i = 0; i < graphOrr.nbAretes(); i++) {
            if (graphOrr.listeAretes().get(i).getNoeudB().equals(n)) {
                neighbors.add(graphOrr.listeAretes().get(i).getNoeudA());
            }
        }
        return neighbors;
    }
    
    /**
     * Retourne les nœuds successeurs d'un nœud.
     *
     * @param n le nœud
     * @return la liste des nœuds sortants
     */
    public List<Noeud> neighborsSortant(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>();
        for (int i = 0; i < graphOrr.nbAretes(); i++) {
            if (graphOrr.listeAretes().get(i).getNoeudA().equals(n)) {
                neighbors.add(graphOrr.listeAretes().get(i).getNoeudB());
            }
        }
        return neighbors;
    }
    
    /**
     * Calcule le degré entrant d'un nœud.
     *
     * @param n le nœud
     * @return le degré entrant
     */
    public int degreEntrant(Noeud n) {
        return neighborsEntrant(n).size();
    }

    /**
     * Calcule le degré sortant d'un nœud.
     *
     * @param n le nœud
     * @return le degré sortant
     */
    public int degreSortant(Noeud n) {
        return neighborsSortant(n).size();
    }

    /**
     * Effectue une traversée en profondeur récursive à partir d'un nœud.
     *
     * @param n le nœud de départ
     * @param E la liste des nœuds visités
     * @return la liste des nœuds visités en profondeur
     */
    @Override
    public List<Noeud> DFSrec(Noeud n, List<Noeud> E) {
        E.add(n);
        for (Noeud u : graphOrr.neighborsSortant(n)) {
            if (!E.contains(u)) {
                DFSrec(u, E);
            }
        }
        return E;
    }

    /**
     * Effectue une traversée en largeur récursive.
     *
     * @param file la file des nœuds à traiter
     * @param E la liste des nœuds visités
     * @return la liste des nœuds visités en largeur
     */
    @Override
    public List<Noeud> BFSrec(Queue<Noeud> file, List<Noeud> E) {
        if (!file.isEmpty()) {
            Noeud n = file.remove();
            for (Noeud u : graphOrr.neighborsSortant(n)) {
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
     * Trouve le chemin le plus court entre deux nœuds en utilisant l'algorithme de Dijkstra.
     * Note : cet algorithme considère tous les poids comme 1.
     *
     * @param nDep le nœud de départ
     * @param nArr le nœud d'arrivée
     * @return la liste des nœuds formant le chemin le plus court
     */
    public List<Noeud> dijkstra(Noeud nDep, Noeud nArr, AtomicInteger pointeurDist) {
        Map<Noeud, Integer> distance = new HashMap<>();
        Map<Noeud, Noeud> parent = new HashMap<>();

        for (Noeud n : graphOrr.listeNoeuds()) {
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
                    int newDist = dist + graphPond.getPoids(u, v);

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

        pointeurDist.set(distance.get(nArr));
        return chemin;
    }
}
