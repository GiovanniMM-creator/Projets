package td14.g63589.bank.view;

import td14.g63589.bank.model.Transaction;

import java.util.Scanner;

public class BankingView {

    private final Scanner scanner;

    public BankingView() {
        this.scanner = new Scanner(System.in);
    }

    // 1. Affiche un titre de bienvenue
    public void displayTitle() {
        System.out.println("===================================");
        System.out.println(" Bienvenue dans la Banque G12345 !");
        System.out.println("===================================\n");
    }

    // 2. Demande l'IBAN du débiteur
    public String askIBANDeb() {
        System.out.print("Veuillez entrer l'IBAN du compte débiteur : ");
        return scanner.nextLine().trim();
    }

    // 3. Demande l'IBAN du créditeur
    public String askIBANCred() {
        System.out.print("Veuillez entrer l'IBAN du compte créditeur : ");
        return scanner.nextLine().trim();
    }

    // 4. Demande le montant de la transaction
    public int askAmount() {
        System.out.print("Veuillez entrer le montant à transférer : ");
        while (!scanner.hasNextInt()) {
            System.out.println("❌ Entrée invalide. Veuillez entrer un nombre entier.");
            scanner.next(); // Clear invalid input
        }
        return scanner.nextInt();
    }

    // 5. Affiche le statut d'une transaction
    public void displayTransaction(Transaction t) {
        System.out.println("\n=== Résultat de la Transaction ===");

        switch (t.getStatus()) {
            case COMPLETED -> System.out.println("✅ Transaction effectuée avec succès !");
            case REJECTED -> System.out.println("❌ Transaction rejetée (fonds insuffisants).");
            case SUBMITTED -> System.out.println("⌛ Transaction en attente d'exécution.");
            default -> System.out.println("⚠️ Statut inconnu.");
        }

        System.out.println("Montant : " + t.getAmount() + " €");
        System.out.println("Débiteur : " + t.getDebt().getIban());
        System.out.println("Créditeur : " + t.getCred().getIban());
        System.out.println("Statut : " + t.getStatus() + "\n");
    }

    public void displayError(String message) {
        System.out.println("Erreur : " + message);}
}
