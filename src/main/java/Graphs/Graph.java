package Graphs;

import Nodes.*;
import Aretes.*;
import Entities.Couple;

import java.util.ArrayList;
import java.util.List;
import java.io.*;
// import java.util.Scanner;
import java.util.Set;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;

public class Graph implements Serializable{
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

    public void save(String filePath) {
        Graph g = this;
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath));
            oos.writeObject(g);
            oos.close();
            System.out.println("Graphe sauvegardé avec succès dans " + filePath);
        } 
        catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde du graphe : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void load(String filePath) {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath));
            Graph g = (Graph) ois.readObject();
            this.listeAretes = g.listeAretes();
            this.listeNoeuds = g.listeNoeuds();
            ois.close();
            System.out.println("Graphe chargé avec succès dans " + filePath);
        } 
        catch (IOException e) {
            System.err.println("Erreur lors de la récupération du graphe : " + e.getMessage());
            e.printStackTrace();
        }
        catch (ClassNotFoundException e) {
            System.err.println("Classe non trouvée lors du chargement : " + e.getMessage());
            e.printStackTrace();
        }
    }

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
}