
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
