package Aretes;

import Nodes.Noeud;

public class AretePondere extends Arete{
    int poids;

    public AretePondere(Noeud a, Noeud b, int p) {
        super(a, b);
        this.poids = p;
    }

    public int getPoids() {
        return this.poids;
    }

    @Override
    public String toString() {
        return noeudA + "--(" + poids + ")--" + noeudB;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AretePondere a = (AretePondere) o;  
        if ((   this.getNoeudA().equals(a.getNoeudA()) && 
                this.getNoeudB().equals(a.getNoeudB()) &&
                this.poids == a.getPoids())) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return noeudA.hashCode() + noeudB.hashCode() + poids;
    }
}
