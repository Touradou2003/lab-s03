package sn.esp.dsa;

public class Paire<K, V> {
    public final K cle; // la cle ne doit JAMAIS changer
    public V valeur; // la valeur, elle, peut etre mise a jour

    public Paire(K cle, V valeur) {
        this.cle = cle;
        this.valeur = valeur;
    }

    @Override
    public String toString() {
        return cle + "=" + valeur;
    }
}

