
import java.util.HashMap;
import java.util.Map;

public class Portefeuille {

    private String proprietaire;
    private Map<String, Long> soldes;

    public Portefeuille(String proprietaire) {
        this.proprietaire = proprietaire;
        this.soldes = new HashMap<>();

        soldes.put("FCFA", 0L);
        soldes.put("EUR", 0L);
        soldes.put("USD", 0L);
    }

    public String getProprietaire() {
        return proprietaire;
    }

    public long consulterSolde(String devise) {
        return soldes.getOrDefault(devise, -1L);
    }

    public boolean deposer(String devise, long montant) {
        if (montant <= 0 || !soldes.containsKey(devise)) {
            return false;
        }

        soldes.put(devise, soldes.get(devise) + montant);
        return true;
    }

    public boolean retirer(String devise, long montant) {
        if (montant <= 0 || !soldes.containsKey(devise)) {
            return false;
        }

        if (soldes.get(devise) < montant) {
            return false;
        }

        soldes.put(devise, soldes.get(devise) - montant);
        return true;
    }

    public void afficherSoldes() {
        System.out.println("Propriétaire : " + proprietaire);

        for (String devise : soldes.keySet()) {
            System.out.println(devise + " : " + soldes.get(devise));
        }
    }
}
