
import java.text.SimpleDateFormat;

public class Program2 {
    public static void main(String[] args) throws Exception {
        // SimpleDateFormat for creating dates
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Créer un client
        Client client1 = new Client("AB123456", "Alami", "Ahmed", "0612345678");

        // Créer un compte bancaire
        Compte compte1 = new Compte("CPT-001", sdf.parse("01/01/2023"), client1);

        // Ajouter plusieurs opérations (dates désordonnées pour tester le tri)
        compte1.addOperation(new Operation(sdf.parse("15/01/2023"), 5000, "VERS"));
        compte1.addOperation(new Operation(sdf.parse("20/02/2023"), 2000, "RETR"));
        compte1.addOperation(new Operation(sdf.parse("10/01/2023"), 10000, "VERS")); // Date antérieure
        compte1.addOperation(new Operation(sdf.parse("05/03/2023"), 1000, "RETR"));

        // Afficher le détail complet du compte
        compte1.afficherDetails();
    }
}
