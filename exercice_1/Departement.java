package exercice_1;

import java.util.ArrayList;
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
        s.setDepartement(this); // Maintain bidirectional relationship if needed, or just add to list
    }

    public void afficherDetails() {
        System.out.println("Departement: " + nom + " (ID: " + id + ")");
        System.out.println("Salaries:");
        for (Salarie s : salaries) {
            System.out.println(" - " + s.getNom() + " " + s.getPrenom() + " (" + s.getSalaire() + ")");
        }
        System.out.println("-------------------------");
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

    public List<Salarie> getSalaries() {
        return salaries;
    }

    public void setSalaries(List<Salarie> salaries) {
        this.salaries = salaries;
    }
}
