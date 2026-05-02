package sn.esp.dsa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChainedHashMapTest {

    @Test
    void testPutGet() {
        Map<String, String> carnet = new ChainedHashMap<>();
        carnet.put("Awa Diop", "+221 77 555 01 23");
        assertEquals("+221 77 555 01 23", carnet.get("Awa Diop"));
    }

    @Test
    void testUpdate() {
        Map<String, String> carnet = new ChainedHashMap<>();
        carnet.put("Awa Diop", "+221 77 555 01 23");
        String ancien = carnet.put("Awa Diop", "+221 77 999 00 00");
        assertEquals("+221 77 555 01 23", ancien);
        assertEquals("+221 77 999 00 00", carnet.get("Awa Diop"));
        assertEquals(1, carnet.size()); // pas d'augmentation de taille
    }

    @Test
    void testMissingKey() {
        Map<String, String> carnet = new ChainedHashMap<>();
        assertNull(carnet.get("Fatou Sall"));
        assertFalse(carnet.containsKey("Fatou Sall"));
    }

    @Test
    void testRemove() {
        Map<String, String> carnet = new ChainedHashMap<>();
        carnet.put("Awa Diop", "+221 77 555 01 23");
        String supprimee = carnet.remove("Awa Diop");
        assertEquals("+221 77 555 01 23", supprimee);
        assertFalse(carnet.containsKey("Awa Diop"));
        assertEquals(0, carnet.size());
    }

    /** Test qui FORCE une collision avec un hashCode custom. */
    @Test
    void testForcerUneCollision() {
        Map<ClePerso, String> map = new ChainedHashMap<>();
        // Deux cles distinctes mais avec le MEME hashCode
        ClePerso k1 = new ClePerso("Awa", 42);
        ClePerso k2 = new ClePerso("Moussa", 42);
        map.put(k1, "contact A");
        map.put(k2, "contact B");
        // Les deux doivent etre retrouvables malgre la collision
        assertEquals("contact A", map.get(k1));
        assertEquals("contact B", map.get(k2));
        assertEquals(2, map.size());
    }

    static class ClePerso {
        final String nom;
        final int h;

        ClePerso(String nom, int h) {
            this.nom = nom;
            this.h = h;
        }

        @Override
        public int hashCode() {
            return h;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof ClePerso))
                return false;
            ClePerso other = (ClePerso) o;
            return this.nom.equals(other.nom) && this.h == other.h;
        }
    }

    @Test
    void testRehashAutomatique() {
        ChainedHashMap<Integer, String> map = new ChainedHashMap<>();
        // Capacite initiale = 8
        assertEquals(8, map.capacity());

        // Inserer 7 paires (α = 7/8 = 0.875 > 0.75 -> declenchement)
        for (int i = 0; i < 7; i++) {
            map.put(i, "v" + i);
        }

        // Apres le 7eme put, un rehash doit avoir eu lieu
        assertEquals(16, map.capacity(), "m doit avoir double");
        assertEquals(7, map.size(), "n doit rester a 7");

        // Toutes les cles doivent encore etre accessibles apres rehash
        for (int i = 0; i < 7; i++) {
            assertEquals("v" + i, map.get(i));
        }
    }
}
