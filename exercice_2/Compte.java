
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

public class Compte {
    private String numero;
    private Date dateCreation;
    private Client client;
    private List<Operation> operations;

    public Compte(String numero, Date dateCreation, Client client) {
        this.numero = numero;
        this.dateCreation = dateCreation;
        this.client = client;
        this.operations = new ArrayList<>();
    }

    public void addOperation(Operation op) {
        operations.add(op);
    }

    public double getSolde() {
        double solde = 0;
        for (Operation op : operations) {
            if ("VERS".equals(op.getType())) {
                solde += op.getMontant();
            } else if ("RETR".equals(op.getType())) {
                solde -= op.getMontant();
            }
        }
        return solde;
    }

    public void afficherDetails() {
        // Sort operations by date ascending
        Collections.sort(operations, new Comparator<Operation>() {
            @Override
            public int compare(Operation o1, Operation o2) {
                return o1.getDate().compareTo(o2.getDate());
            }
        });

        System.out.println("Compte N° : " + numero);
        System.out.println("Date Création : " + dateCreation);
        System.out.println("Client : " + client);
        System.out.println("Opérations (triées par date) :");
        for (Operation op : operations) {
            System.out.println(op);
        }
        System.out.println("Solde Final : " + getSolde());
        System.out.println("--------------------------------------------------");
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Operation> getOperations() {
        return operations;
    }

    public void setOperations(List<Operation> operations) {
        this.operations = operations;
    }
}
