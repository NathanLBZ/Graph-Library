package Graphs;

import Nodes.*;
import Aretes.*;
import Entities.Couple;

// import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
// import java.util.Scanner;
import java.util.Set;

/**
 * Représente un graphe pondéré (weighted graph).
 * Un graphe pondéré associe un poids à chaque arête.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class GraphPondere extends Graph{

    /**
     * Construit un graphe pondéré vide.
     */
    public GraphPondere() {
        super(); 
    }

    /**
     * Retourne le poids d'une arête entre deux nœuds.
     *
     * @param n1 le premier nœud
     * @param n2 le deuxième nœud
     * @return le poids de l'arête, 0 si l'arête n'existe pas
     */
    public int getPoids(Noeud n1, Noeud n2) {
        for (Arete a : this.listeAretes()) {
            AretePondere ap = (AretePondere) a;
            if (ap.getNoeudA().equals(n1) && ap.getNoeudB().equals(n2) ||
                ap.getNoeudA().equals(n2) && ap.getNoeudB().equals(n1)) {
                    return ap.getPoids();
                }
        }

        return 0;
    }

    /**
     * Affiche la liste des arêtes pondérées du graphe.
     */
    @Override
    public void afficheAretes() {
        System.out.println("\nListe des arêtes :");
        for (Arete a : this.listeAretes()) {
            AretePondere ap = (AretePondere) a;
            System.out.println(ap);
        }
    }

    /**
     * Ajoute une arête pondérée entre deux nœuds.
     *
     * @param n1 le premier nœud
     * @param n2 le deuxième nœud
     * @param poids le poids de l'arête
     * @return true si l'arête a été ajoutée, false sinon
     */
    public boolean ajouterArete(Noeud n1, Noeud n2, int poids) {
        AretePondere a = new AretePondere(n1, n2, poids);
        return this.ajouterArete(a);
    }

    /**
     * Retire une arête pondérée du graphe.
     *
     * @param a l'arête pondérée à retirer
     */
    public void retirerArete(AretePondere a) {
        listeAretes.remove(a);
    }

    /**
     * Calcule le degré pondéré d'un nœud (somme des poids des arêtes incidentes).
     *
     * @param n le nœud
     * @return le degré pondéré
     */
    @Override
    public int degre(Noeud n) {
        int deg = 0;
        for (Arete a: this.listeAretes()) {
            AretePondere ap = (AretePondere) a;
            if (ap.getNoeudA().equals(n) || ap.getNoeudB().equals(n)) {
                deg += ap.getPoids();
            }
        }
        return deg;
    }

    /**
     * Trouve le chemin le plus court entre deux nœuds en utilisant l'algorithme de Dijkstra avec poids.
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

            for (Noeud v : neighbors(u)) {
                if (!visite.contains(v)) {
                    int newDist = dist + getPoids(u, v);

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