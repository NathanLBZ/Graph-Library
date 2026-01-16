package SafeLogistics;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import Aretes.Arete;
import Aretes.AreteOrientePondere;
import Graphs.GraphOrientePondere;
import Nodes.Noeud;
import Entities.*;

public class SafeLogistics {
    GraphOrientePondere g;

    public SafeLogistics() {
        this.g = new GraphOrientePondere(); 
    }

    public void planDelivery(Depot start, Restaurant pickup, Client dropoff) {
        AtomicInteger distance = new AtomicInteger();
        AtomicInteger distTot = new AtomicInteger();

        System.out.println("Chemin le plus court pour aller de " + start + " à " + pickup + " :");
        Noeud nDep = new Noeud(start);
        Noeud nArr = new Noeud(pickup);
        List<Noeud> chemin = g.dijkstra(nDep, nArr, distance);
        System.out.println("\t" + chemin);
        System.out.println("La distance est de " + distance + "km");
        distTot.addAndGet(distance.get());

        System.out.println("\nChemin le plus court pour aller de " + pickup + " à " + dropoff + " :");
        nDep = nArr;
        nArr = new Noeud(dropoff);
        chemin = g.dijkstra(nDep, nArr, distance);
        System.out.println("\t" + chemin);
        System.out.println("La distance est de " + distance + "km");
        distTot.addAndGet(distance.get());

        System.out.println("\nLa distance totale parcourue est de " + distTot + "km");
    } 


    public static void main(String[] args) {
        SafeLogistics Entreprise = new SafeLogistics();

        Depot Amazon = new Depot("Amazon");
        Restaurant DelArte = new Restaurant("Pizza del Arte");
        Restaurant McDo = new Restaurant("McDonald's");
        Restaurant kfc = new Restaurant("KFC");
        Restaurant burgerKing = new Restaurant("Burger King");
        Client Client = new Client("Janelle");

        // Création des nœuds
        Noeud NodeAmazon = new Noeud(Amazon);
        Noeud NodeDelArte = new Noeud(DelArte);
        Noeud NodeMcDo = new Noeud(McDo);
        Noeud Nodekfc = new Noeud(kfc);
        Noeud NodeburgerKing = new Noeud(burgerKing);
        Noeud NodeClient = new Noeud(Client);

        Entreprise.g.ajouterNoeud(NodeAmazon);
        Entreprise.g.ajouterNoeud(NodeDelArte);
        Entreprise.g.ajouterNoeud(NodeMcDo);
        Entreprise.g.ajouterNoeud(Nodekfc);
        Entreprise.g.ajouterNoeud(NodeburgerKing);
        Entreprise.g.ajouterNoeud(NodeClient);

        // Création des arêtes orientées pondérées
        Entreprise.g.ajouterArete(new AreteOrientePondere(NodeAmazon, NodeDelArte, 8));   
        Entreprise.g.ajouterArete(new AreteOrientePondere(NodeAmazon, NodeMcDo, 5));     
        Entreprise.g.ajouterArete(new AreteOrientePondere(NodeDelArte, Nodekfc, 2));  
        Entreprise.g.ajouterArete(new AreteOrientePondere(NodeMcDo, Nodekfc, 12)); 
        Entreprise.g.ajouterArete(new AreteOrientePondere(Nodekfc, NodeburgerKing, 4));
        Entreprise.g.ajouterArete(new AreteOrientePondere(Nodekfc, NodeClient, 9));
        Entreprise.g.ajouterArete(new AreteOrientePondere(NodeburgerKing, NodeClient, 4));

        System.out.println("=== AFFICHAGE DES ARÊTES ===");
        System.out.println("Nombre de nœuds: " + Entreprise.g.nbNoeuds());
        System.out.println("Nombre d'arêtes: " + Entreprise.g.nbAretes());
        System.out.println("\nListe des arêtes orientées pondérées :");
        for (Arete a : Entreprise.g.listeAretes()) {
            AreteOrientePondere aop = (AreteOrientePondere) a;
            System.out.println(aop);
        }

        System.out.println(" ");
        
        Entreprise.planDelivery(Amazon, kfc, Client);
    }
}
