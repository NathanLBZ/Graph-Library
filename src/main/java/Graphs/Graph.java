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

/**
 * Représente un graphe non orienté.
 * Gère les nœuds, les arêtes et fournit des algorithmes de traversée et de recherche.
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class Graph implements Serializable{
    /** Liste des nœuds du graphe */
    List<Noeud> listeNoeuds = new ArrayList<>();
    /** Liste des arêtes du graphe */
    List<Arete> listeAretes = new ArrayList<>();

    /**
     * Construit un graphe vide.
     */
    public Graph() {
        this.listeNoeuds = new ArrayList<>();
        this.listeAretes = new ArrayList<>();
    }

    /**
     * Retourne le nombre de nœuds dans le graphe.
     *
     * @return le nombre de nœuds
     */
    public int nbNoeuds() {
        return this.listeNoeuds.size();
    }

    /**
     * Retourne le nombre d'arêtes dans le graphe.
     *
     * @return le nombre d'arêtes
     */
    public int nbAretes() {
        return this.listeAretes.size();
    }

    /**
     * Vérifie si un nœud est présent dans le graphe.
     *
     * @param n le nœud à chercher
     * @return true si le nœud est présent, false sinon
     */
    public boolean noeudEstPresent(Noeud n) {
        for (int i = 0; i < this.nbNoeuds(); i++) {
            if (this.listeNoeuds.get(i).equals(n)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Ajoute un nœud au graphe.
     *
     * @param n le nœud à ajouter
     * @return true si le nœud a été ajouté, false s'il est déjà présent
     */
    public boolean ajouterNoeud(Noeud n) {
        if (this.noeudEstPresent(n)) {
            return false;
        }
        this.listeNoeuds.add(n);
        return true;
    }

    /**
     * Vérifie si une arête est présente dans le graphe.
     *
     * @param a l'arête à chercher
     * @return true si l'arête est présente, false sinon
     */
    public boolean areteEstPresente(Arete a) {
        for (Arete arete : listeAretes) {
            if (arete.equals(a)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Ajoute une arête entre deux nœuds.
     *
     * @param n1 le premier nœud
     * @param n2 le deuxième nœud
     * @return true si l'arête a été ajoutée, false sinon
     */
    public boolean ajouterArete(Noeud n1, Noeud n2) {
        Arete a = new Arete(n1, n2);
        if (this.areteEstPresente(a)) {
            return false;
        }
        this.listeAretes.add(a);
        return true;
    }

    /**
     * Ajoute une arête au graphe.
     *
     * @param a l'arête à ajouter
     * @return true si l'arête a été ajoutée, false si elle est déjà présente
     */
    public boolean ajouterArete(Arete a) {
        if (this.areteEstPresente(a)) {
            return false;
        }
        this.listeAretes.add(a);
        return true;
    }

    /**
     * Retourne la liste des nœuds du graphe.
     *
     * @return la liste des nœuds
     */
    public List<Noeud> listeNoeuds() {
        return this.listeNoeuds;
    }

    /**
     * Retourne la liste des arêtes du graphe.
     *
     * @return la liste des arêtes
     */
    public List<Arete> listeAretes() {
        return this.listeAretes;
    }

    /**
     * Retire une arête du graphe.
     *
     * @param a l'arête à retirer
     */
    public void retirerArete(Arete a) {
        listeAretes.remove(a);
    }

    /**
     * Affiche la liste des nœuds du graphe.
     */
    public void afficheNoeuds() {
        System.out.println("\nListe des nœuds :");
        for (Noeud n : this.listeNoeuds()) {
            System.out.println(n.getNoeud());
        }
    }

    /**
     * Affiche la liste des arêtes du graphe.
     */
    public void afficheAretes() {
        System.out.println("\nListe des arêtes :");
        for (Arete a : this.listeAretes()) {
            System.out.println(a.getNoeudA() + "--" + a.getNoeudB());
        }
    }

    /**
     * Calcule le degré d'un nœud (nombre d'arêtes incidentes).
     *
     * @param n le nœud
     * @return le degré du nœud
     */
    public int degre(Noeud n) {
        return neighbors(n).size();
    }

    /**
     * Retourne la liste des nœuds voisins d'un nœud.
     *
     * @param n le nœud
     * @return la liste des nœuds adjacents
     */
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

    /**
     * Sauvegarde le graphe dans un fichier.
     *
     * @param filePath le chemin du fichier de sauvegarde
     */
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

    /**
     * Charge un graphe depuis un fichier.
     *
     * @param filePath le chemin du fichier à charger
     */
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

    /**
     * Effectue une traversée en profondeur récursive à partir d'un nœud.
     *
     * @param n le nœud de départ
     * @param E la liste des nœuds visités
     * @return la liste des nœuds visités en profondeur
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

    /**
     * Effectue une traversée en profondeur (Depth-First Search) à partir d'un nœud.
     *
     * @param n le nœud de départ
     * @return la liste des nœuds visités en profondeur
     */
    public List<Noeud> DFS(Noeud n) {
        List<Noeud> E = new ArrayList<>();
        List<Noeud> res = this.DFSrec(n, E);
        return res;
    }
    
    /**
     * Effectue une traversée en largeur récursive.
     *
     * @param file la file des nœuds à traiter
     * @param E la liste des nœuds visités
     * @return la liste des nœuds visités en largeur
     */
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
    
    /**
     * Effectue une traversée en largeur (Breadth-First Search) à partir d'un nœud.
     *
     * @param n le nœud de départ
     * @return la liste des nœuds visités en largeur
     */
    public List<Noeud> BFS(Noeud n) {
        List<Noeud> E = new ArrayList<>();
        Queue<Noeud> file = new LinkedList<>();
        file.add(n);
        E.add(n);
        List<Noeud> res = this.BFSrec(file, E);
        return res;
    }
    
    /**
     * Trouve le chemin le plus court entre deux nœuds en utilisant l'algorithme de Dijkstra.
     * Note : cet algorithme considère tous les poids comme 1.
     *
     * @param nDep le nœud de départ
     * @param nArr le nœud d'arrivée
     * @return la liste des nœuds formant le chemin le plus court
     */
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