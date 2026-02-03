package td14.g63589.bank.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TransactionTest {

    @Test
    void testExecuteValide() {
        Customer c1 = new Customer(1, "Alice", "Paris");
        Customer c2 = new Customer(2, "Bob", "Lyon");

        Account debiteur = new Account(c1, "IBAN1", 1000, false);
        Account crediteur = new Account(c2, "IBAN2", 500, false);

        Transaction t = new Transaction(debiteur, crediteur, 200);
        t.execute();

        assertEquals(Status.COMPLETED, t.getStatus());
        assertEquals(800, debiteur.getAmount());
        assertEquals(700, crediteur.getAmount());
    }

    @Test
    void testExecuteMontantTropGrandSansDecouvert() {
        Customer c1 = new Customer(1, "Alice", "Paris");
        Customer c2 = new Customer(2, "Bob", "Lyon");

        Account debiteur = new Account(c1, "IBAN1", 100, false);
        Account crediteur = new Account(c2, "IBAN2", 500, false);

        Transaction t = new Transaction(debiteur, crediteur, 200);
        t.execute();

        assertEquals(Status.REJECTED, t.getStatus());
        assertEquals(100, debiteur.getAmount()); // Pas modifié
        assertEquals(500, crediteur.getAmount()); // Pas modifié
    }

    @Test
    void testExecuteAvecDecouvertAutorise() {
        Customer c1 = new Customer(1, "Alice", "Paris");
        Customer c2 = new Customer(2, "Bob", "Lyon");

        Account debiteur = new Account(c1, "IBAN1", 100, true); // découvert autorisé
        Account crediteur = new Account(c2, "IBAN2", 300, false);

        Transaction t = new Transaction(debiteur, crediteur, 150);
        t.execute();

        assertEquals(Status.COMPLETED, t.getStatus());
        assertEquals(-50, debiteur.getAmount());
        assertEquals(450, crediteur.getAmount());
    }

    @Test
    void testExecuteDejaEffectuee() {
        Customer c1 = new Customer(1, "Alice", "Paris");
        Customer c2 = new Customer(2, "Bob", "Lyon");

        Account debiteur = new Account(c1, "IBAN1", 500, false);
        Account crediteur = new Account(c2, "IBAN2", 300, false);

        Transaction t = new Transaction(debiteur, crediteur, 100);
        t.execute();

        assertThrows(IllegalStateException.class, t::execute);
    }
}
