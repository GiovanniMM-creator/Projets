package td14.g63589.bank.model;

public class Transaction {
    private Account debt; // les comptes débiteurs
    private Account cred; // les comptes créditeurs
    private double amount; // montant de la transaction
    private Status status; //le statut de la transaction

    public Transaction(Account debt, Account cred, double amount) {
        if (debt == null || cred == null) {
            throw new IllegalArgumentException("Les comptes ne peuvent pas être null.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant de la transaction doit être strictement positif.");
        }

        this.debt = debt;
        this.cred = cred;
        this.amount = amount;
        this.status = Status.SUBMITTED; // par défaut
    }

    public Account getDebt() {
        return debt;
    }

    public Account getCred() {
        return cred;
    }

    public double getAmount() {
        return amount;
    }

    public Status getStatus() {
        return status;
    }

    public void execute() {
        // Étape 1 : Vérification du statut
        if (this.status != Status.SUBMITTED) {
            throw new IllegalStateException("La transaction ne peut être exécutée que si son statut est SUBMITTED.");
        }

        // Étape 2 : Vérifie si le compte débiteur peut être débité
        boolean peutDebiter = debt.isNegative() || debt.getAmount() >= amount;

        if (!peutDebiter) {
            this.status = Status.REJECTED;
            return; // Aucun changement de montant
        }

        // Étape 3 : Effectue le transfert d'argent
        debt.add(-amount); // débite
        cred.add(amount);  // crédite
        this.status = Status.COMPLETED;
    }

}
