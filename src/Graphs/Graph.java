package Graphs;

import Nodes.*;
import Aretes.*;
import Entities.Couple;

import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.util.Scanner;
import java.util.Set;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;

public class Graph {
    List<Noeud> listeNoeuds = new ArrayList<>();
    List<Arete> listeAretes = new ArrayList<>();

    public Graph() {
        this.listeNoeuds = new ArrayList<>();
        this.listeAretes = new ArrayList<>();
    }

    public int nbNoeuds() {
        return this.listeNoeuds.size();
    }

    public int nbAretes() {
        return this.listeAretes.size();
    }

    // renvoie true si le noeud est présent dans le graphe
    public boolean noeudEstPresent(Noeud n) {
        for (int i = 0; i < this.nbNoeuds(); i++) {
            if (this.listeNoeuds.get(i).equals(n)) {
                return true;
            }
        }
        return false;
    }

    public boolean ajouterNoeud(Noeud n) {
        if (this.noeudEstPresent(n)) {
            return false;
        }
        this.listeNoeuds.add(n);
        return true;
    }

    // renvoie true si l'arete est présente dans le graphe
    public boolean areteEstPresente(Arete a) {
        for (Arete arete : listeAretes) {
            if (arete.equals(a)) {
                return true;
            }
        }
        return false;
    }
    
    // renvoie true si l'arete à bien été ajoutée au 
    public boolean ajouterArete(Noeud n1, Noeud n2) {
        Arete a = new Arete(n1, n2);
        if (this.areteEstPresente(a)) {
            return false;
        }
        this.listeAretes.add(a);
        return true;
    }

    public boolean ajouterArete(Arete a) {
        if (this.areteEstPresente(a)) {
            return false;
        }
        this.listeAretes.add(a);
        return true;
    }

    public List<Noeud> listeNoeuds() {
        return this.listeNoeuds;
    }

    public List<Arete> listeAretes() {
        return this.listeAretes;
    }

    public void afficheNoeuds() {
        System.out.println("\nListe des nœuds :");
        for (Noeud n : this.listeNoeuds()) {
            System.out.println(n.getNoeud());
        }
    }

    public void afficheAretes() {
        System.out.println("\nListe des arêtes :");
        for (Arete a : this.listeAretes()) {
            System.out.println(a.getNoeudA() + "--" + a.getNoeudB());
        }
    }

    public int degre(Noeud n) {
        return neighbors(n).size();
    }

    public List<Noeud> neighbors(Noeud n) {
        List<Noeud> neighbors = new ArrayList<>();
        for (int i = 0; i < this.nbAretes(); i++) {
            if (this.listeAretes.get(i).getNoeudA().equals(n)) {
                neighbors.add(this.listeAretes.get(i).getNoeudB());
            }
            else if (this.listeAretes.get(i).getNoeudB().equals(n)) {
                neighbors.add(this.listeAretes.get(i).getNoeudA());
            }
        }
        return neighbors;
    }

    /*
    void loadListeAretes(String fich, Class<?> typeEtiquette) {
        try (Scanner scanner = new Scanner(new File(fich))) {
            while (scanner.hasNextLine()) {
                String ligne = scanner.nextLine().trim();
                if (ligne.isEmpty()) continue;
                
                // Séparer les deux nœuds par l'espace
                String[] parts = ligne.split(" ");
                if (parts.length < 2) 
                continue;
                
                String valeur1 = parts[0];
                String valeur2 = parts[1];
                
                // Créer les étiquettes à partir des chaînes lues
                Object etiquette1 = creerEtiquette(valeur1, typeEtiquette);
                Object etiquette2 = creerEtiquette(valeur2, typeEtiquette);
                
                Noeud n1 = new Noeud((Chaine) etiquette1);
                Noeud n2 = new Noeud((Chaine) etiquette2);
                
                if (!this.noeudEstPresent(n1)) {
                    this.ajouterNoeud(n1);
                }
                
                if (!this.noeudEstPresent(n2)) {
                    this.ajouterNoeud(n2);
                }
                
                this.ajouterArete(n1, n2);
            }
        } 
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    private Object creerEtiquette(String valeur, Class<?> typeEtiquette) {
        try {
            // Appeler la méthode statique fromString() de la classe d'étiquette
            java.lang.reflect.Method method = typeEtiquette.getMethod("fromString", String.class);
            return method.invoke(null, valeur);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    */

    public List<Noeud> DFSrec(Noeud n, List<Noeud> E) {
        E.add(n);
        for (Noeud u : this.neighbors(n)) {
            if (!E.contains(u)) {
                DFSrec(u, E);
            }
        }
        return E;
    }
    public List<Noeud> DFS(Noeud n) {
        List<Noeud> E = new ArrayList<>();
        List<Noeud> res = this.DFSrec(n, E);
        return res;
    }
    
    
    public List<Noeud> BFSrec(Queue<Noeud> file, List<Noeud> E) {
        if (!file.isEmpty()) {
            Noeud n = file.remove();
            for (Noeud u : this.neighbors(n)) {
                if (!E.contains(u) && !file.contains(u)) {
                    file.add(u);
                    E.add(u);
                }
            }
            this.BFSrec(file, E);
        }
        return E;
    }
    
    public List<Noeud> BFS(Noeud n) {
        List<Noeud> E = new ArrayList<>();
        Queue<Noeud> file = new LinkedList<>();
        file.add(n);
        E.add(n);
        List<Noeud> res = this.BFSrec(file, E);
        return res;
    }
    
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
        Graph g = new Graph();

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


        g.ajouterArete(n1, n2);  // 1-2
        g.ajouterArete(n1, n3);  // 1-3
        g.ajouterArete(n2, n3);  // 2-3
        g.ajouterArete(n2, n4);  // 2-4
        g.ajouterArete(n3, n4);  // 3-4
        g.ajouterArete(n4, n5);  // 4-5
        g.ajouterArete(n4, n6);  // 4-6
        g.ajouterArete(n5, n6);  // 5-6

        System.out.println("=== AFFICHAGE DES ARÊTES ===");
        g.afficheAretes();

        System.out.println("\n=== TEST DEGRÉS ===");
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
        System.out.println("Attendu : Distance = 2, Chemin = [1, 3, 4]");
        List<Noeud> r1 = g.dijkstra(n1, n4);
        System.out.println("Obtenu : Chemin = " + r1);

        // Test 2 : Chemin plus long
        System.out.println("\n--- Dijkstra de 1 à 6 ---");
        System.out.println("Attendu : Distance = 4, Chemin = [1, 3, 4, 6]");
        List<Noeud> r2 = g.dijkstra(n1, n6);
        System.out.println("Obtenu : Chemin = " + r2);

        // Test 3 : Chemin de 2 à 6
        System.out.println("\n--- Dijkstra de 2 à 6 ---");
        System.out.println("Attendu : Distance = 2, Chemin = [2, 4, 6]");
        List<Noeud> r3 = g.dijkstra(n2, n6);
        System.out.println("Obtenu : Chemin = " + r3);
    }
}