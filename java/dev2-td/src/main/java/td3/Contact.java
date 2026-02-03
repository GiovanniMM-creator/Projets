package td3;

public class Contact {
    String name, firstName, address;
    int phone;

    public Contact(String name, String firstName, String address, int phone) {
        this.name = name;
        this.firstName = firstName;
        this.address = address;
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }
    public String getFullName() {
        return this.name+" "+this.firstName;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }
}
