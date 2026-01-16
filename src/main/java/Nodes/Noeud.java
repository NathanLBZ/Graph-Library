package Nodes;

import java.io.Serializable;

public class Noeud implements Serializable {
    private static final long serialVersionUID = 1L;
    
    Object etiquette;

    public static void main(String[] args) {
        Noeud n1 = new Noeud(1);
        System.out.println(n1.getNoeud());
    }

    public Noeud(Object etiq) {
        this.etiquette = etiq;
    }

    public Object getNoeud() {
        return this.etiquette;
    }

    @Override
    public String toString() {
        return String.valueOf(this.etiquette);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Noeud)) {
            return false;
        }
        Noeud n = (Noeud) o;
        return this.etiquette.equals(n.etiquette);
    }
    
    @Override
    public int hashCode() {
        return etiquette.hashCode();
    }
}
