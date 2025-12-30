package Graphs;

import Nodes.*;
import Aretes.*;
import Entities.Couple;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.Set;

public class GraphPondere extends Graph{

    public GraphPondere() {
        super(); 
    }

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

    @Override
    public void afficheAretes() {
        System.out.println("\nListe des arêtes :");
        for (Arete a : this.listeAretes()) {
            AretePondere ap = (AretePondere) a;
            System.out.println(ap);
        }
    }

    public boolean ajouterArete(Noeud n1, Noeud n2, int poids) {
        AretePondere a = new AretePondere(n1, n2, poids);
        return this.ajouterArete(a);
    }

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


    /*
    @Override
    void loadListeAretes(String fich) {
        try (Scanner scanner = new Scanner(new File(fich))) {
            while (scanner.hasNextInt()) {
                int id1 = scanner.nextInt();
                Noeud n1 = new Noeud(id1);
                if (!this.noeudEstPresent(n1)) {
                    this.ajouterNoeud(n1);
                }
                
                int id2 = scanner.nextInt();
                Noeud n2 = new Noeud(id2);
                if (!this.noeudEstPresent(n2)) {
                    this.ajouterNoeud(n2);
                }
                
                int poids = scanner.nextInt();
                AretePondere a = new AretePondere(n1, n2, poids);
                if (!this.areteEstPresente(a)) {
                    this.ajouterArete(a);
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    */



    public static void main(String[] args) {
        GraphPondere g = new GraphPondere();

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

        // Création des arêtes pondérées
        g.ajouterArete(n1, n2, 4);  // 1--(4)--2
        g.ajouterArete(n1, n3, 2);  // 1--(2)--3
        g.ajouterArete(n2, n3, 1);  // 2--(1)--3
        g.ajouterArete(n2, n4, 5);  // 2--(5)--4
        g.ajouterArete(n3, n4, 8);  // 3--(8)--4
        g.ajouterArete(n4, n5, 2);  // 4--(2)--5
        g.ajouterArete(n4, n6, 6);  // 4--(6)--6
        g.ajouterArete(n5, n6, 3);  // 5--(3)--6

        System.out.println("=== AFFICHAGE DES ARÊTES ===");
        g.afficheAretes();

        System.out.println("\n=== TEST DEGRÉS (somme des poids) ===");
        System.out.println("degre(1) : " + g.degre(n1));
        System.out.println("degre(2) : " + g.degre(n2));
        System.out.println("degre(3) : " + g.degre(n3));
        System.out.println("degre(4) : " + g.degre(n4));
        System.out.println("degre(5) : " + g.degre(n5));
        System.out.println("degre(6) : " + g.degre(n6));

        System.out.println("\n=== TEST VOISINS ===");
        System.out.println("neighbors(1) : " + g.neighbors(n1));
        System.out.println("neighbors(2) : " + g.neighbors(n2));
        System.out.println("neighbors(3) : " + g.neighbors(n3));
        System.out.println("neighbors(4) : " + g.neighbors(n4));
        System.out.println("neighbors(5) : " + g.neighbors(n5));
        System.out.println("neighbors(6) : " + g.neighbors(n6));

        System.out.println("\n=== TEST DFS ===");
        List<Noeud> dfsResult = g.DFS(n1);
        System.out.println("DFS depuis 1 : " + dfsResult);

        System.out.println("\n=== TEST BFS ===");
        List<Noeud> bfsResult = g.BFS(n1);
        System.out.println("BFS depuis 1 : " + bfsResult);

        System.out.println("\n=== TEST DIJKSTRA ===");

        // Test 1 : Chemin court
        System.out.println("\n--- Dijkstra de 1 à 4 ---");
        List<Noeud> r1 = g.dijkstra(n1, n4);
        System.out.println("Obtenu : Chemin = " + r1);

        // Test 2 : Chemin plus long
        System.out.println("\n--- Dijkstra de 1 à 6 ---");
        List<Noeud> r2 = g.dijkstra(n1, n6);
        System.out.println("Obtenu : Chemin = " + r2);

        // Test 3 : Chemin de 2 à 6
        System.out.println("\n--- Dijkstra de 2 à 6 ---");
        List<Noeud> r3 = g.dijkstra(n2, n6);
        System.out.println("Obtenu : Chemin = " + r3);
    }
}