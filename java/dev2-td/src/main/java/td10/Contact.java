package td10;

public class Contact {
    private String name;
    private String firstName;
    private String address;
    private int phone;

    public Contact(String name, String firstName, String address, int phone) {
        setName(name);
        setFirstName(firstName);
        setAddress(address);
        setPhone(phone);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.length() < 2) {
            throw new IllegalArgumentException("Le nom doit contenir au moins 2 caractères.");
        }
        this.name = name;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() < 2) {
            throw new IllegalArgumentException("Le prénom doit contenir au moins 2 caractères.");
        }
        this.firstName = firstName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.length() < 2) {
            throw new IllegalArgumentException("L'adresse doit contenir au moins 2 caractères.");
        }
        this.address = address;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        if (phone < 1000) { // Nombre à 4 chiffres minimum
            throw new IllegalArgumentException("Le numéro de téléphone doit être un entier positif d'au moins 4 chiffres.");
        }
        this.phone = phone;
    }

    public String getFullName() {
        return this.name + " " + this.firstName;
    }
}
