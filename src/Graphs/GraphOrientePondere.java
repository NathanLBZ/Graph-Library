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



    public static void main(String[] args) {
        GraphOrientePondere g = new GraphOrientePondere();

        // Création des nœuds
        Noeud n1 = new Noeud(1);
        Noeud n2 = new Noeud(2);
        Noeud n3 = new Noeud(3);
        Noeud n4 = new Noeud(4);
        Noeud n5 = new Noeud(5);
        Noeud n6 = new Noeud(6);

        g.ajouterNoeud(n1);
        g.ajouterNoeud(n2);
        g.ajouterNoeud(n3);
        g.ajouterNoeud(n4);
        g.ajouterNoeud(n5);
        g.ajouterNoeud(n6);

        // Création des arêtes orientées pondérées
        g.ajouterArete(new AreteOrientePondere(n1, n2, 4));   // 1-->(4)-->2
        g.ajouterArete(new AreteOrientePondere(n1, n3, 2));   // 1-->(2)-->3
        g.ajouterArete(new AreteOrientePondere(n2, n3, 1));   // 2-->(1)-->3
        g.ajouterArete(new AreteOrientePondere(n2, n4, 5));   // 2-->(5)-->4
        g.ajouterArete(new AreteOrientePondere(n3, n4, 8));   // 3-->(8)-->4
        g.ajouterArete(new AreteOrientePondere(n4, n5, 2));   // 4-->(2)-->5
        g.ajouterArete(new AreteOrientePondere(n4, n6, 6));   // 4-->(6)-->6
        g.ajouterArete(new AreteOrientePondere(n5, n6, 3));   // 5-->(3)-->6

        System.out.println("=== AFFICHAGE DES ARÊTES ===");
        System.out.println("Nombre de nœuds: " + g.nbNoeuds());
        System.out.println("Nombre d'arêtes: " + g.nbAretes());
        System.out.println("\nListe des arêtes orientées pondérées :");
        for (Arete a : g.listeAretes()) {
            AreteOrientePondere aop = (AreteOrientePondere) a;
            System.out.println(aop.getNoeudA() + "--(" + aop.getPoids() + ")-->" + aop.getNoeudB());
        }

        System.out.println("\n=== TEST VOISINS (successeurs sortants) ===");
        System.out.println("neighborsSortant(1) : " + g.neighborsSortant(n1));
        System.out.println("neighborsSortant(2) : " + g.neighborsSortant(n2));
        System.out.println("neighborsSortant(3) : " + g.neighborsSortant(n3));
        System.out.println("neighborsSortant(4) : " + g.neighborsSortant(n4));
        System.out.println("neighborsSortant(5) : " + g.neighborsSortant(n5));
        System.out.println("neighborsSortant(6) : " + g.neighborsSortant(n6));

        System.out.println("\n=== TEST VOISINS (successeurs entrants) ===");
        System.out.println("neighborsEntrant(1) : " + g.neighborsEntrant(n1));
        System.out.println("neighborsEntrant(2) : " + g.neighborsEntrant(n2));
        System.out.println("neighborsEntrant(3) : " + g.neighborsEntrant(n3));
        System.out.println("neighborsEntrant(4) : " + g.neighborsEntrant(n4));
        System.out.println("neighborsEntrant(5) : " + g.neighborsEntrant(n5));
        System.out.println("neighborsEntrant(6) : " + g.neighborsEntrant(n6));

        System.out.println("\n=== TEST DEGRÉS SORTANTS ===");
        System.out.println("degreSortant(1) : " + g.degreSortant(n1));
        System.out.println("degreSortant(2) : " + g.degreSortant(n2));
        System.out.println("degreSortant(3) : " + g.degreSortant(n3));
        System.out.println("degreSortant(4) : " + g.degreSortant(n4));
        System.out.println("degreSortant(5) : " + g.degreSortant(n5));
        System.out.println("degreSortant(6) : " + g.degreSortant(n6));

        System.out.println("\n=== TEST DEGRÉS ENTRANTS ===");
        System.out.println("degreEntrant(1) : " + g.degreEntrant(n1));
        System.out.println("degreEntrant(2) : " + g.degreEntrant(n2));
        System.out.println("degreEntrant(3) : " + g.degreEntrant(n3));
        System.out.println("degreEntrant(4) : " + g.degreEntrant(n4));
        System.out.println("degreEntrant(5) : " + g.degreEntrant(n5));
        System.out.println("degreEntrant(6) : " + g.degreEntrant(n6));

        System.out.println("\n=== TEST DFS ===");
        List<Noeud> dfsResult = g.DFS(n1);
        System.out.println("DFS depuis 1 : " + dfsResult);

        System.out.println("\n=== TEST BFS ===");
        List<Noeud> bfsResult = g.BFS(n1);
        System.out.println("BFS depuis 1 : " + bfsResult);

        System.out.println("\n=== TEST DIJKSTRA ===");

        // Test 1 : Chemin court
        System.out.println("\n--- Dijkstra de 1 à 4 ---");
        System.out.println("Attendu : Distance = 7, Chemin = [1, 3, 4]");
        List<Noeud> r1 = g.dijkstra(n1, n4);
        System.out.println("Obtenu : Chemin = " + r1);

        // Test 2 : Chemin plus long
        System.out.println("\n--- Dijkstra de 1 à 6 ---");
        System.out.println("Attendu : Distance = 13, Chemin = [1, 3, 4, 6]");
        List<Noeud> r2 = g.dijkstra(n1, n6);
        System.out.println("Obtenu : Chemin = " + r2);

        // Test 3 : Chemin de 2 à 6
        System.out.println("\n--- Dijkstra de 2 à 6 ---");
        System.out.println("Attendu : Distance = 13, Chemin = [2, 4, 6]");
        List<Noeud> r3 = g.dijkstra(n2, n6);
        System.out.println("Obtenu : Chemin = " + r3);
    }
}
