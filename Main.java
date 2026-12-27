
public class Main {

    public static void main(String[] args) {

        // Création du portefeuille
        Portefeuille portefeuille =
                new Portefeuille("Stive");

        System.out.println("=== MON PORTEFEUILLE ===");

        // Effectuer des dépôts
        portefeuille.deposer("FCFA", 50000);
        portefeuille.deposer("EUR", 100);
        portefeuille.deposer("USD", 200);

        // Consulter les soldes
        System.out.println("\n=== SOLDES INITIAUX ===");
        portefeuille.afficherSoldes();

        // Effectuer un retrait
        System.out.println("\n=== RETRAIT ===");

        if (portefeuille.retirer("FCFA", 10000)) {
            System.out.println("Retrait effectué !");
        } else {
            System.out.println("Retrait impossible !");
        }

        // Consulter les soldes finaux
        System.out.println("\n=== SOLDES FINAUX ===");
        portefeuille.afficherSoldes();

    }
}

