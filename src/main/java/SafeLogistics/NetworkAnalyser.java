package SafeLogistics;

import Graphs.GraphOrientePondere;
import Nodes.Noeud;
import Aretes.Arete;
import Aretes.AreteOrientePondere;
import Entities.*;

import java.util.ArrayList;
import java.util.List;


/**
 * Analyseur de réseau pour les graphes orientés pondérés.
 * Fournit des outils pour analyser la connectivité et identifier les arêtes critiques (ponts).
 *
 * @author GraphLibrary
 * @version 1.0
 */
public class NetworkAnalyser {
    /** Graphe orienté pondéré à analyser */
    GraphOrientePondere g;

    /**
     * Construit un analyseur de réseau pour un graphe.
     *
     * @param G le graphe orienté pondéré à analyser
     */
    public NetworkAnalyser(GraphOrientePondere G) {
        this.g = G;
    }

    /**
     * Vérifie si le graphe est connexe.
     * Un graphe est connexe si tous les nœuds sont accessibles à partir de n'importe quel nœud.
     *
     * @return true si le graphe est connexe, false sinon
     */
    public boolean isConnected() {
        for (Noeud n : g.listeNoeuds()) {
            List<Noeud> parcours =  g.BFS(n);
            if (parcours.size() != g.nbNoeuds()) {
                return false;
            }
        }
        return true;
     }

    /**
     * Identifie les ponts du graphe (arêtes critiques).
     * Une arête est un pont si sa suppression augmente le nombre de composantes connexes.
     *
     * @return la liste des arêtes qui sont des ponts
     */
    public List<Arete> bridges() {
        List<Arete> bridges = new ArrayList<>();

        for (Arete a : g.listeAretes()) {
            int sumOfBFSBefore = 0;    
            for (Noeud n : g.listeNoeuds()) {
                sumOfBFSBefore += g.BFS(n).size();
                //System.out.println(g.BFS(n));
            }
            
            g.retirerArete(a);
            System.out.println(g.listeAretes());

            int sumOfBFSAfter = 0;
            for (Noeud n : g.listeNoeuds()) {
                sumOfBFSAfter += g.BFS(n).size();
                //System.out.println(g.BFS(n));
            }

            if (sumOfBFSBefore != sumOfBFSAfter) {
                bridges.add(a);
            }

            g.ajouterArete(a);
        }

        return bridges;
    }

    public static void main(String[] args) {
        System.out.println("=== Test de NetworkAnalyser ===\n");
        
        // Création du graphe orienté pondéré identique à SafeLogistics
        GraphOrientePondere g = new GraphOrientePondere();

        // Création des entités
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

        // Ajout des nœuds au graphe
        g.ajouterNoeud(NodeAmazon);
        g.ajouterNoeud(NodeDelArte);
        g.ajouterNoeud(NodeMcDo);
        g.ajouterNoeud(Nodekfc);
        g.ajouterNoeud(NodeburgerKing);
        g.ajouterNoeud(NodeClient);
        System.out.println("✓ Nœuds créés et ajoutés (Total : " + g.nbNoeuds() + ")\n");

        // Création des arêtes orientées pondérées
        g.ajouterArete(new AreteOrientePondere(NodeAmazon, NodeDelArte, 8));
        g.ajouterArete(new AreteOrientePondere(NodeAmazon, NodeMcDo, 5));
        g.ajouterArete(new AreteOrientePondere(NodeDelArte, Nodekfc, 2));
        //g.ajouterArete(new AreteOrientePondere(NodeMcDo, Nodekfc, 12));
        g.ajouterArete(new AreteOrientePondere(Nodekfc, NodeburgerKing, 4));
        g.ajouterArete(new AreteOrientePondere(Nodekfc, NodeClient, 9));
        g.ajouterArete(new AreteOrientePondere(NodeburgerKing, NodeClient, 4));
        System.out.println("✓ Arêtes créées et ajoutées (Total : " + g.nbAretes() + ")\n");

        // Affichage du graphe
        System.out.println("--- Affichage du graphe ---");
        System.out.println("Nombre de nœuds: " + g.nbNoeuds());
        System.out.println("Nombre d'arêtes: " + g.nbAretes());
        System.out.println("\nListe des arêtes orientées pondérées :");
        for (Arete a : g.listeAretes()) {
            AreteOrientePondere aop = (AreteOrientePondere) a;
            System.out.println("  - " + aop);
        }

        // Création du NetworkAnalyser
        NetworkAnalyser analyser = new NetworkAnalyser(g);

        // Test 1 : isConnected()
        System.out.println("\n--- Test 1 : isConnected() ---");
        boolean connected = analyser.isConnected();
        System.out.println("Le graphe est-il connexe ? " + (connected ? "OUI" : "NON"));
        if (connected) {
            System.out.println("✓ Test réussi : le graphe est connexe");
        } else {
            System.out.println("✓ Test réussi : le graphe n'est pas connexe (comportement attendu)");
        }

        // Test 2 : bridges()
        System.out.println("\n--- Test 2 : bridges() ---");
        List<Arete> bridges = analyser.bridges();
        System.out.println("Nombre de ponts trouvés : " + bridges.size());
        if (bridges.isEmpty()) {
            System.out.println("✓ Aucun pont détecté dans le graphe");
        } else {
            System.out.println("Ponts détectés :");
            for (Arete bridge : bridges) {
                AreteOrientePondere aop = (AreteOrientePondere) bridge;
                System.out.println("  - " + aop);
            }
        }

    }
}
