package exercice_1;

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
