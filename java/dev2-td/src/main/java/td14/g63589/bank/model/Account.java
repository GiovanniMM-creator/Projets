package td14.g63589.bank.model;

public class Account {
    private Customer owner; //le titulaire du compte
    private double amount; //le montant du compte
    private boolean negative; //si le compte peut être en négatif ou non
    private String iban; //le numéro identifiant le compte au format IBAN

    public Account(Customer owner, String iban, double amount, boolean negative) {
        if (owner == null) {
            throw new IllegalArgumentException("Le propriétaire du compte ne peut pas être null.");
        }
        if (!negative && amount < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas être négatif si le découvert n'est pas autorisé.");
        }
        // On ignore la validation stricte de l'IBAN comme demandé

        this.owner = owner;
        this.amount = amount;
        this.negative = negative;
        this.iban = iban;
    }

    public Customer getOwner() {
        return owner;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isNegative() {
        return negative;
    }

    public String getIban() {
        return iban;
    }

    // Setter uniquement pour l'attribut negative
    public void setNegative(boolean negative) {
        this.negative = negative;
    }

    public void add(double amount) {
        double nouveauSolde = this.amount + amount;

        if (!negative && nouveauSolde < 0) {
            throw new IllegalArgumentException("Découvert non autorisé : le solde serait négatif.");
        }

        this.amount = nouveauSolde;
    }

}
