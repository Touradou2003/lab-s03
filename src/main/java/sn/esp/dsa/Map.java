package sn.esp.dsa;

public interface Map<K, V> {
    /** Associe la valeur a la cle. Remplace si la cle existe deja.
     * Retourne l'ancienne valeur , ou null si la cle etait absente. */
    V put(K cle, V valeur);

    /** Retourne la valeur associee , ou null si absente. */
    V get(K cle);

    /** Supprime la paire. Retourne la valeur , ou null si absente. */
    V remove(K cle);

    /** Teste l'appartenance de la cle. */
    boolean containsKey(K cle);

    /** Nombre de paires stockees. */
    int size();

    /** True si la map est vide. */
    default boolean isEmpty() {
        return size() == 0;
    }
}

