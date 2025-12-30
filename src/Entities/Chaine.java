package Entities;

public class Chaine {
    char mot[];
    char c;

    public Chaine(String s, char c) {
        this.mot = s.toCharArray();
        this.c = c;
    }

    public char[] getMot() {
        return mot;
    }

    public static Chaine fromString(String valeur) {
        int pipeIndex = valeur.lastIndexOf('|');
        if (pipeIndex == -1) {
            return new Chaine(valeur, ' ');
        }
        String contenu = valeur.substring(0, pipeIndex);
        char separateur = valeur.charAt(pipeIndex + 1);
        return new Chaine(contenu, separateur);
    }

    @Override
    public String toString() {
        return String.valueOf(this.mot) + ' ' + String.valueOf(this.c);
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Chaine)) {
            return false;
        }
        Chaine c = (Chaine) o;
        if (this.mot.length != c.mot.length) {
            return false;
        }
        for (int i = 0; i < this.mot.length; i++) {
            if (this.mot[i] != c.mot[i]) {
                return false;
            }
        }
        return this.c == c.c;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        for (char c : this.mot) {
            hash = 31 * hash + c;  
        }
        hash = 31 * hash + this.c;
        return hash;
    }
}

