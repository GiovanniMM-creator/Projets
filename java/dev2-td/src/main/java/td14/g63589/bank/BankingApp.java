package td14.g63589.bank;

import td14.g63589.bank.controler.Controler;
import td14.g63589.bank.view.BankingView;
public class BankingApp {
    public static final String DB_FILE = "src/main/resources/bank.db";
    public static void main(String[] args) {
        Controler c = new Controler(new BankingView(), DB_FILE);
        c.startPayment();
    }
}

