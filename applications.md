# Applications Java

## Application 1 : Gestion des salariés

### Description
Modélisation d'une relation ManyToOne entre les classes `Salarie` et `Departement`.
La classe `Departement` gère une liste de salariés et permet d'afficher les détails triés par salaire.

### Code Source

#### Departement.java
```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Departement {
    private int id;
    private String nom;
    private List<Salarie> salaries;

    public Departement(int id, String nom) {
        this.id = id;
        this.nom = nom;
        this.salaries = new ArrayList<>();
    }

    public void addSalarie(Salarie s) {
        salaries.add(s);
        s.setDepartement(this); // Maintain bidirectional consistency
    }

    public double getMasseSalariale() {
        double total = 0;
        for (Salarie s : salaries) {
            total += s.getSalaire();
        }
        return total;
    }

    public void afficherDetails() {
        // Sort by salary ascending
        Collections.sort(salaries, new Comparator<Salarie>() {
            @Override
            public int compare(Salarie s1, Salarie s2) {
                return Double.compare(s1.getSalaire(), s2.getSalaire());
            }
        });

        System.out.println("Détails du département : " + nom);
        System.out.println("Masse salariale : " + getMasseSalariale());
        System.out.println("Liste des salariés (triée par salaire) :");
        for (Salarie s : salaries) {
            System.out.println(s);
        }
        System.out.println("--------------------------------------------------");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Departement [id=" + id + ", nom=" + nom + "]";
    }
}
```

#### Salarie.java
```java
public class Salarie {
    private int matricule;
    private String nom;
    private String prenom;
    private double salaire;
    private Departement departement;

    public Salarie(int matricule, String nom, String prenom, double salaire, Departement departement) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.salaire = salaire;
        this.departement = departement;
    }

    public int getMatricule() {
        return matricule;
    }

    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public double getSalaire() {
        return salaire;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    @Override
    public String toString() {
        return "Salarie [matricule=" + matricule + ", nom=" + nom + ", prenom=" + prenom + ", salaire=" + salaire
                + ", departement=" + departement + "]";
    }
}
```

### Scénario d'exécution

#### Program.java
```java
public class Program {
    public static void main(String[] args) {
        // Créer deux départements
        Departement deptIT = new Departement(1, "IT");
        Departement deptFinance = new Departement(2, "Finance");

        // Créer plusieurs salariés
        Salarie s1 = new Salarie(1, "Alice", "Dev", 4000, null);
        Salarie s2 = new Salarie(2, "Bob", "Manager", 6000, null);
        Salarie s3 = new Salarie(3, "Charlie", "Intern", 2000, null);
        
        Salarie s4 = new Salarie(4, "David", "Accountant", 4500, null);
        Salarie s5 = new Salarie(5, "Eve", "CFO", 8000, null);

        // Affecter les salariés aux départements
        deptIT.addSalarie(s1);
        deptIT.addSalarie(s2);
        deptIT.addSalarie(s3);

        deptFinance.addSalarie(s4);
        deptFinance.addSalarie(s5);

        // Afficher les détails des départements
        deptIT.afficherDetails();
        deptFinance.afficherDetails();
    }
}
```

---

## Application 2 : Gestion des comptes bancaires

### Description
Système de gestion de comptes bancaires avec calcul de solde et historique des opérations.
Les opérations sont triées par date lors de l'affichage.

### Code Source

#### Client.java
```java
public class Client {
    private String cin;
    private String nom;
    private String prenom;
    private String telephone;

    public Client(String cin, String nom, String prenom, String telephone) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public String toString() {
        return "Client [cin=" + cin + ", nom=" + nom + ", prenom=" + prenom + ", telephone=" + telephone + "]";
    }
}
```

#### Operation.java
```java
import java.util.Date;

public class Operation {
    private Date date;
    private double montant;
    private String type; // "VERS" or "RETR"

    public Operation(Date date, double montant, String type) {
        this.date = date;
        this.montant = montant;
        this.type = type;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Operation [date=" + date + ", montant=" + montant + ", type=" + type + "]";
    }
}
```

#### Compte.java
```java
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
```

### Scénario d'exécution

#### Program2.java
```java
import java.text.SimpleDateFormat;
import java.util.Date;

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
```
