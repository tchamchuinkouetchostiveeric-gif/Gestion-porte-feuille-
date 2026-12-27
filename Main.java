
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Portefeuille portefeuille =
                new Portefeuille("Stive");

        int choix;

        do {
            System.out.println("\n===== GESTION DU PORTEFEUILLE =====");
            System.out.println("1. Consulter les soldes");
            System.out.println("2. Effectuer un dépôt");
            System.out.println("3. Effectuer un retrait");
            System.out.println("4. Voir l'historique");
            System.out.println("5. Quitter");

            System.out.print("Votre choix : ");
            choix = scanner.nextInt();

            switch (choix) {

                case 1:
                    portefeuille.afficherSoldes();
                    break;

                case 2:
                    System.out.print("Devise (FCFA, EUR, USD) : ");
                    String deviseDepot = scanner.next();

                    System.out.print("Montant du dépôt : ");
                    long depot = scanner.nextLong();

                    if (portefeuille.deposer(deviseDepot, depot)) {
                        System.out.println("Dépôt réussi !");
                    } else {
                        System.out.println("Dépôt impossible !");
                    }
                    break;

                case 3:
                    System.out.print("Devise (FCFA, EUR, USD) : ");
                    String deviseRetrait = scanner.next();

                    System.out.print("Montant du retrait : ");
                    long retrait = scanner.nextLong();

                    if (portefeuille.retirer(deviseRetrait, retrait)) {
                        System.out.println("Retrait réussi !");
                    } else {
                        System.out.println("Retrait impossible !");
                    }
                    break;

                case 4:
                    portefeuille.afficherHistorique();
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 5);

        scanner.close();
    }
}
