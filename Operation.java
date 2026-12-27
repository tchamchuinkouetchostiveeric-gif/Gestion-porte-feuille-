
import java.time.LocalDateTime;

public class Operation {

    private String type;
    private String devise;
    private long montant;
    private LocalDateTime date;

    public Operation(String type, String devise, long montant) {
        this.type = type;
        this.devise = devise;
        this.montant = montant;
        this.date = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public String getDevise() {
        return devise;
    }

    public long getMontant() {
        return montant;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void afficher() {
        System.out.println(
            type + " | " + montant + " " +
            devise + " | " + date
        );
    }
}

