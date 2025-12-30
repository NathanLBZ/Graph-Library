package Tests;

import java.util.List;

import Aretes.Arete;
import Aretes.AreteOrientePondere;
import Graphs.GraphOrientePondere;
import Nodes.Noeud;

public class TestGraphOrrPond {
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
        g.ajouterArete(new AreteOrientePondere(n1, n2, 8));   
        g.ajouterArete(new AreteOrientePondere(n1, n3, 5));     
        g.ajouterArete(new AreteOrientePondere(n2, n4, 2));  
        g.ajouterArete(new AreteOrientePondere(n3, n4, 12)); 
        g.ajouterArete(new AreteOrientePondere(n4, n5, 4));
        g.ajouterArete(new AreteOrientePondere(n4, n6, 9));
        g.ajouterArete(new AreteOrientePondere(n5, n6, 4));

        System.out.println("=== AFFICHAGE DES ARÊTES ===");
        System.out.println("Nombre de nœuds: " + g.nbNoeuds());
        System.out.println("Nombre d'arêtes: " + g.nbAretes());
        System.out.println("\nListe des arêtes orientées pondérées :");
        for (Arete a : g.listeAretes()) {
            AreteOrientePondere aop = (AreteOrientePondere) a;
            System.out.println(aop);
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
