package Aretes;

import Nodes.Noeud;

public class AreteOrientePondere extends AreteOriente{
    AretePondere arrPonderee;

    public AreteOrientePondere(Noeud a, Noeud b, int poids) {
        super(a, b);
        arrPonderee = new AretePondere(a, b, poids);
    }

    public int getPoids() {
        return arrPonderee.getPoids();
    }
    
    @Override
    public String toString() {
        return super.getNoeudA() + "--(" + arrPonderee.getPoids() + ")-->" + super.getNoeudB();
    } 
}
