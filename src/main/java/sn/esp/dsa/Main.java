package sn.esp.dsa;

public class Main {
    public static void main(String[] args) {
        ChainedHashMap<Integer, String> map = new ChainedHashMap<>();

        System.out.println("n\tm\talpha\tevenement");
        int m_precedent = map.capacity();

        for (int i = 1; i <= 30; i++) {
            map.put(i, "valeur" + i);
            int m_actuel = map.capacity();
            String evenement = (m_actuel != m_precedent) ? "REHASH" : "";
            System.out.printf("%d\t%d\t%.3f\t%s%n",
                map.size(),
                m_actuel,
                map.loadFactor(),
                evenement);
            m_precedent = m_actuel;
        }

        System.out.println("\n--- Distribution des seaux ---");
        ChainedHashMap<String, Integer> contacts = new ChainedHashMap<>();
        String[] noms = {
            "Awa Diop", "Moussa Ndiaye", "Fatou Sall", "Cheikh Ba",
            "Aminata Fall", "Ibrahima Kane", "Mariama Sow", "Ousmane Ba",
            "Khadija Diallo", "Mamadou Cisse", "Aicha Gueye", "Babacar Seck"
        };
        for (int i = 0; i < noms.length; i++) {
            contacts.put(noms[i], i);
        }

        int[] tailles = contacts.bucketSizes();
        System.out.println("Capacite : " + contacts.capacity()
            + ", nb contacts : " + contacts.size()
            + ", alpha : " + contacts.loadFactor());
        for (int i = 0; i < tailles.length; i++) {
            System.out.printf("Seau [%d] : %d paire(s)%n", i, tailles[i]);
        }
    }
}

