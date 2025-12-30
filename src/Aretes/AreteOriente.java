package Aretes;

import Nodes.Noeud;

public class AreteOriente extends Arete {
    public AreteOriente(Noeud a, Noeud b) {
        super(a, b);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Arete a = (Arete) o;  
        if ((this.getNoeudA().equals(a.getNoeudA()) && this.getNoeudB().equals(a.getNoeudB()))) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return noeudA.hashCode() + noeudB.hashCode();
    }

    @Override
    public String toString() {
        return noeudA + "-->" + noeudB;
    }
}
