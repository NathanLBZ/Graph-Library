package Entities;

import Nodes.Noeud;
import java.io.Serializable;

public class Couple implements Comparable<Couple>, Serializable {
    private static final long serialVersionUID = 1L;
    
    int dist;
    Noeud u;

    public Couple(int d, Noeud n) {
        this.dist = d;
        this.u = n;
    }

    public int getDist() {
        return this.dist;
    }

    public void setDist(int d) {
        this.dist = d;
    }

    public Noeud getNoeud() {
        return this.u;
    }

    public void setNoeud(Noeud n) {
        this.u = n;
    }

    @Override
    public int compareTo(Couple autre) {
        return Integer.compare(this.dist, autre.dist);
    }
}
