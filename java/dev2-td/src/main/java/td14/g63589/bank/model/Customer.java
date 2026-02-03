package td14.g63589.bank.model;

public class Customer {
    private int ID_client_bank;
    private String name;
    private String address;

    public Customer(int ID_client_bank, String name, String address) {
        this.ID_client_bank = ID_client_bank;
        this.name = name;
        this.address = address;
    }

    public int getID_client_bank() {
        return ID_client_bank;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setID_client_bank(int ID_client_bank) {
        this.ID_client_bank = ID_client_bank;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

}
