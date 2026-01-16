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

public class GraphOriente extends Graph {

    public GraphOriente() {
        super();
    }

    // renvoie true si l'arete à bien été ajoutée au
    @Override
    public boolean ajouterArete(Noeud n1, Noeud n2) {
        AreteOriente a = new AreteOriente(n1, n2);
        if (this.areteEstPresente(a)) {
            return false;
        }
        this.listeAretes.add(a);
        return true;
    }

    public boolean ajouterArete(AreteOriente a) {
        if (this.areteEstPresente(a)) {
            return false;
        }
        this.listeAretes.add(a);
        return true;
    }

    @Override
    public void afficheAretes() {
        System.out.println("\nListe des arêtes :");
        for (Arete a : this.listeAretes()) {
            System.out.println(a.getNoeudA() + "-->" + a.getNoeudB());
        }
    }

    public int degreEntrant(Noeud n) {
        int deg = 0;
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudB().equals(n)) {
                deg++;
            }
        }
        return deg;
    }

    public int degreSortant(Noeud n) {
        int deg = 0;
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudA().equals(n)) {
                deg++;
            }
        }
        return deg;
    }

    public List<Noeud> neighborsEntrant(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>();
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudB().equals(n)) {
                neighbors.add(this.listeAretes.get(i).getNoeudA());
            }
        }
        return neighbors;
    }

    public List<Noeud> neighborsSortant(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>();
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudA().equals(n)) {
                neighbors.add(this.listeAretes.get(i).getNoeudB());
            }
        }
        return neighbors;
    }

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
