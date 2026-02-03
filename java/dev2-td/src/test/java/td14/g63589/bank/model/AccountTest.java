package td14.g63589.bank.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {
    Customer target_customer = new Customer(1, "TestCustomer", "TestAddress");
    String target_IBAN = "BE7810019191";
    @Test
    public void can_create_account_with_positive_amount(){
        assertDoesNotThrow(() ->
                new Account(target_customer, target_IBAN,100,false));
    }
    @Test
    public void can_create_account_with_null_amount(){
        assertDoesNotThrow(() -> new Account(target_customer, target_IBAN,0,false));
    }
    @Test
    public void can_create_account_with_negative_amount(){
        assertDoesNotThrow(() ->
                new Account(target_customer, target_IBAN,-100,true));
    }
    @Test
    public void cannot_create_account_with_negative_amount_if_negative_is_false(){
        assertThrows(IllegalArgumentException.class,
                () -> new Account(target_customer, target_IBAN,-100,false));
    }
    @Test
    public void cannot_go_negative_when_forbidden(){
        Account acc = new Account(target_customer,target_IBAN, 100, false);
        assertThrows(IllegalArgumentException.class,
                () -> {acc.add(-150);} );
    }
    @Test
    public void can_go_negative_when_allowed(){
        Account acc = new Account(target_customer,target_IBAN,100, true);
        assertDoesNotThrow (() -> {acc.add(-150);});
    }
}