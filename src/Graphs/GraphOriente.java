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

    public static void main(String[] args) {
        GraphOriente g = new GraphOriente();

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

        // Création des arêtes orientées
        //     1 ---> 2
        //     |      |
        //     v      v
        //     3 ---> 4
        //     |      |
        //     v      v
        //     5 ---> 6
        //
        g.ajouterArete(n1, n2);  // 1→2
        g.ajouterArete(n1, n3);  // 1→3
        g.ajouterArete(n2, n4);  // 2→4
        g.ajouterArete(n3, n4);  // 3→4
        g.ajouterArete(n3, n5);  // 3→5
        g.ajouterArete(n4, n6);  // 4→6
        g.ajouterArete(n5, n6);  // 5→6

        System.out.println("=== AFFICHAGE DES ARÊTES ===");
        g.afficheAretes();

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

        System.out.println("\n=== TEST VOISINS SORTANTS ===");
        System.out.println("neighborsSortant(1) : " + g.neighborsSortant(n1));
        System.out.println("neighborsSortant(2) : " + g.neighborsSortant(n2));
        System.out.println("neighborsSortant(3) : " + g.neighborsSortant(n3));
        System.out.println("neighborsSortant(4) : " + g.neighborsSortant(n4));
        System.out.println("neighborsSortant(5) : " + g.neighborsSortant(n5));
        System.out.println("neighborsSortant(6) : " + g.neighborsSortant(n6));

        System.out.println("\n=== TEST VOISINS ENTRANTS ===");
        System.out.println("neighborsEntrant(1) : " + g.neighborsEntrant(n1));
        System.out.println("neighborsEntrant(2) : " + g.neighborsEntrant(n2));
        System.out.println("neighborsEntrant(3) : " + g.neighborsEntrant(n3));
        System.out.println("neighborsEntrant(4) : " + g.neighborsEntrant(n4));
        System.out.println("neighborsEntrant(5) : " + g.neighborsEntrant(n5));
        System.out.println("neighborsEntrant(6) : " + g.neighborsEntrant(n6));

        System.out.println("\n=== TEST DFS ===");
        List<Noeud> dfsResult = g.DFS(n1);
        System.out.println("DFS depuis 1 (attendu = [1,2,4,6,3,5] ou similaire) | obtenu = " + dfsResult);

        System.out.println("\n=== TEST BFS ===");
        List<Noeud> bfsResult = g.BFS(n1);
        System.out.println("BFS depuis 1 (attendu = [1,2,3,4,5,6]) | obtenu = " + bfsResult);

        System.out.println("\n=== TEST DIJKSTRA ===");

        // Test 1 : Chemin court
        System.out.println("\n--- Dijkstra de 1 à 4 ---");
        System.out.println("Attendu : Distance = 2, Chemin = [1, 2, 4] ou [1, 3, 4]");
        List<Noeud> r1 = g.dijkstra(n1, n4);
        System.out.println("Obtenu : Chemin = " + r1);

        // Test 2 : Chemin plus long
        System.out.println("\n--- Dijkstra de 1 à 6 ---");
        System.out.println("Attendu : Distance = 3, Chemin = [1, 2, 4, 6] ou [1, 3, 4, 6]");
        List<Noeud> r2 = g.dijkstra(n1, n6);
        System.out.println("Obtenu : Chemin = " + r2);

        // Test 3 : Chemin via un autre nœud
        System.out.println("\n--- Dijkstra de 1 à 5 ---");
        System.out.println("Attendu : Distance = 2, Chemin = [1, 3, 5]");
        List<Noeud> r3 = g.dijkstra(n1, n5);
        System.out.println("Obtenu : Chemin = " + r3);
    }
}
