package Aretes;

import Nodes.Noeud;
import java.io.Serializable;

public class Arete implements Serializable {
    private static final long serialVersionUID = 1L;
    
    Noeud noeudA;
    Noeud noeudB;

    public Arete(Noeud a, Noeud b) {
        this.noeudA = a;
        this.noeudB = b;
    }

    public Noeud getNoeudA() {
        return this.noeudA;
    }

    public Noeud getNoeudB() {
        return this.noeudB;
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
        if ((this.getNoeudA().equals(a.getNoeudA()) && this.getNoeudB().equals(a.getNoeudB())) ||
            (this.getNoeudB().equals(a.getNoeudA()) && this.getNoeudA().equals(a.getNoeudB()))) {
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
        return noeudA + "--" + noeudB;
    }
}
