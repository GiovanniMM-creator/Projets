package td14.g63589.bank.model;

import java.sql.*;

/**
 * Allow READ and UPDATE of the Account Table
 * of the SQLite Database
 */
public class DatabaseAccessor {
    private String dbFileName;
    private Connection databaseConnexion;


    private PreparedStatement stmtReadCustomer;
    private PreparedStatement stmtReadAccount;
    private PreparedStatement stmtUpdateAccount;

    // Column names of the table ACCOUNT
    private final String ACCOUNT_COL_CUSTOMER = "customer";
    private final String ACCOUNT_COL_AMOUNT = "amount";
    private final String ACCOUNT_COL_NEGATIVE = "negative";

    // Column names of the table CUSTOMER
    private final String CUSTOMER_COL_NAME = "name";
    private final String CUSTOMER_COL_ADDRESS = "address";

    /**
     *      Constructor
     * @param dbFileName the .db SQLite file
     */
    public DatabaseAccessor(String dbFileName){
        this.dbFileName = dbFileName;
    }

    /**
     *      Start a connexion to the SQLite database
     *
     * @throws ClassNotFoundException if the SQLite driver is not found
     * @throws SQLException in case of error when connecting to the DB
     */
    public void startConnexion() throws ClassNotFoundException, SQLException{
        // Load the driver
        Class.forName("org.sqlite.JDBC");

        // Connect to the DB.
        String url = "jdbc:sqlite:" + dbFileName;
        databaseConnexion = DriverManager.getConnection(url);


        /* SQL queries to be executed during the transaction (the values of the attributs
            will be filled in inside other methods). */
        String query = "SELECT * FROM customer WHERE num = ? ";

        stmtReadCustomer = databaseConnexion.prepareStatement(query);

        query = "SELECT * FROM account WHERE iban = ? ";
        stmtReadAccount = databaseConnexion.prepareStatement(query);

        query = "UPDATE account SET amount = ? WHERE iban= ?";
        stmtUpdateAccount = databaseConnexion.prepareStatement(query);

    }

    /**
     *      Close the connexion to the database
     *
     * @throws SQLException in case of a closure error
     */
    public void closeConnexion() throws SQLException {
        databaseConnexion.close();
    }

    /**
     *      Read and return an account of a given IBAN in the database
     *
     * @param iban the IBAN number of the account
     * @return the associated Account objet or NULL if the account is unknown.
     * @throws SQLException in case of error with the SQL queries.
     */
    public Account readAccount(String iban) throws SQLException {
        Account target = null;

        // Set the account number in the query and execute it
        stmtReadAccount.setString(1,iban);
        ResultSet rs = stmtReadAccount.executeQuery();

        // If no account found -> target is left to null
        if (rs.next()){
            target = new Account(
                    readCustomer(Integer.parseInt(rs.
                            getString(ACCOUNT_COL_CUSTOMER))), iban,
                    rs.getInt(ACCOUNT_COL_AMOUNT),true);

            if (rs.getString(ACCOUNT_COL_NEGATIVE).equals("N")) {
                target.setNegative(false);
            }
        }
        return target;
    }

    /**
     *   Update the debitor and creditor accounts in the DB.
     *
     * @param deb the debitor account
     * @param cred the creditor account
     * @throws SQLException in case of error with the SQL queries.
     */
    public void updateAccount(Account deb, Account cred) throws SQLException{
        databaseConnexion.setAutoCommit(false);

        updateOneAccount(deb);
        updateOneAccount(cred);

        databaseConnexion.commit();
    }

    /**
     *  Read and return a customer in the database. Used only by the readAccount
     *  method.
     *
     * @param num ID of the customer
     * @return the Customer object or  NULL if the customer is unknown.
     * @throws SQLException in case of error with the SQL queries.
     */
    private Customer readCustomer(int num) throws SQLException {
        Customer target = null;

        // Set the customer number in the query and execute it
        stmtReadCustomer.setInt(1, num);
        ResultSet rs = stmtReadCustomer.executeQuery();

        // If no customer found -> target is left to null
        if (rs.next()){
            target = new Customer(num,rs.getString(CUSTOMER_COL_NAME),
                    rs.getString(CUSTOMER_COL_ADDRESS));
        }

        return target;
    }

    /**
     *      Update a single account in the DB. Used only by the updateAccount method.
     *
     * @param target the Account to update
     * @throws SQLException in case of error with the SQL queries
     */
    private void updateOneAccount(Account target) throws SQLException{
            stmtUpdateAccount.setDouble(1, target.getAmount());
            stmtUpdateAccount.setString(2, target.getIban());
            stmtUpdateAccount.executeUpdate();
    }
}
