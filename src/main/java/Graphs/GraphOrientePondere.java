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

public class GraphOrientePondere extends Graph {
    GraphOriente graphOrr;
    GraphPondere graphPond;

    public GraphOrientePondere() {
        this.graphOrr = new GraphOriente();
        this.graphPond = new GraphPondere();
    }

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

    @Override
    public int nbNoeuds() {
        return graphOrr.nbNoeuds();
    }

    @Override
    public int nbAretes() {
        return graphOrr.nbAretes();
    }

    @Override 
    public boolean noeudEstPresent(Noeud n) {
        return graphOrr.noeudEstPresent(n);
    }

    @Override 
    public boolean ajouterNoeud(Noeud n) {
        graphPond.ajouterNoeud(n);
        graphOrr.ajouterNoeud(n);
        return true;
    }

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
    
    public List<Noeud> neighborsEntrant(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>(); 
        for (int i = 0; i < graphOrr.nbAretes(); i++) {
            if (graphOrr.listeAretes().get(i).getNoeudB().equals(n)) {
                neighbors.add(graphOrr.listeAretes().get(i).getNoeudA());
            }
        }
        return neighbors;
    }
    
    public List<Noeud> neighborsSortant(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>();
        for (int i = 0; i < graphOrr.nbAretes(); i++) {
            if (graphOrr.listeAretes().get(i).getNoeudA().equals(n)) {
                neighbors.add(graphOrr.listeAretes().get(i).getNoeudB());
            }
        }
        return neighbors;
    }
    
    public int degreEntrant(Noeud n) {
        return neighborsEntrant(n).size();
    }

    public int degreSortant(Noeud n) {
        return neighborsSortant(n).size();
    }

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
