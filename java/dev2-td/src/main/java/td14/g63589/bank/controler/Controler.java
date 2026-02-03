    package td14.g63589.bank.controler;

    import td14.g63589.bank.view.BankingView;
    import td14.g63589.bank.model.DatabaseAccessor;
    import td14.g63589.bank.model.Account;
    import td14.g63589.bank.model.Transaction;
    import td14.g63589.bank.model.Status;

    public class Controler {
        private BankingView view;

        private DatabaseAccessor dbAccessor;

        public Controler(BankingView view, String dbFile) {
            this.view = view;
            this.dbAccessor = new DatabaseAccessor(dbFile);
            try {
                this.dbAccessor.startConnexion(); // ← ici tu initialises la connexion
            } catch (Exception e) {
                throw new RuntimeException("Erreur lors de la connexion à la base de données", e);
            }
        }

        public void startPayment() {
            try {
                // Étape 1 : Afficher le titre et demander les informations nécessaires à l'utilisateur
                view.displayTitle();
                String ibanDeb = view.askIBANDeb();
                String ibanCred = view.askIBANCred();
                double amount = view.askAmount();

                // Étape 2 : Lire les données des comptes débiteurs et créditeurs dans la base de données
                Account debitor = dbAccessor.readAccount(ibanDeb);
                Account creditor = dbAccessor.readAccount(ibanCred);

                // Étape 3 : Vérifier si les comptes existent
                if (debitor == null || creditor == null) {
                    view.displayError("Un ou plusieurs comptes sont introuvables.");
                    return;
                }

                // Étape 4 : Créer une transaction et tenter de l'exécuter
                Transaction transaction = new Transaction(debitor, creditor, amount);
                transaction.execute();

                // Étape 5 : Vérifier le statut de la transaction
                if (transaction.getStatus() == Status.COMPLETED) {
                    view.displayTransaction(transaction);
                    // Mise à jour de la base de données si la transaction a réussi
                    dbAccessor.updateAccount(debitor, creditor); // Met à jour les comptes dans la base de données
                } else {
                    view.displayTransaction(transaction); // Affiche le résultat de la transaction si elle échoue
                }
            } catch (Exception e) {
                // Capturer toute exception et afficher un message d'erreur
                view.displayError("Erreur lors de la transaction : " + e.getMessage());
            } finally {
                // Toujours fermer la connexion à la base de données dans le bloc finally
                try {
                    dbAccessor.closeConnexion();
                } catch (Exception ignore) {
                    // Ignorer toute exception liée à la fermeture de la connexion
                }
            }
        }
    }