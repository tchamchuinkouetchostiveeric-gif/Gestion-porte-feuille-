import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Portefeuille {

    private String proprietaire;
    private Map<String, Long> soldes;
    private List<Operation> historique;

    public Portefeuille(String proprietaire) {
        this.proprietaire = proprietaire;
        this.soldes = new HashMap<>();
        this.historique = new ArrayList<>();

        soldes.put("FCFA", 0L);
        soldes.put("EUR", 0L);
        soldes.put("USD", 0L);
    }

    public boolean deposer(String devise, long montant) {

        if (montant <= 0 || !soldes.containsKey(devise)) {
            return false;
        }

        soldes.put(devise, soldes.get(devise) + montant);

        historique.add(
            new Operation("DEPOT", devise, montant)
        );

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

        historique.add(
            new Operation("RETRAIT", devise, montant)
        );

        return true;
    }

    public void afficherSoldes() {

        System.out.println("Propriétaire : " + proprietaire);

        for (String devise : soldes.keySet()) {
            System.out.println(
                devise + " : " + soldes.get(devise)
            );
        }
    }

    public void afficherHistorique() {

        System.out.println("=== HISTORIQUE DES OPERATIONS ===");

        for (Operation operation : historique) {
            operation.afficher();
        }
    }
}
