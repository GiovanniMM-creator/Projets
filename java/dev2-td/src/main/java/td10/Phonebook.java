package td10;

import java.util.ArrayList;
import java.util.List;

public class Phonebook {
    private List<Contact> contacts;

    public Phonebook() {
        this.contacts = new ArrayList<>();
    }

    public List<Contact> getContacts() {
        return this.contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    void add(Contact c){
        this.contacts.add(c);
    }
    void display(){
        for (Contact c : this.contacts) {
            System.out.println("Nom et  Prenom : " + c.getFullName());
            System.out.println("Numero de telephone : " + c.getPhone());
            System.out.println("Adresse : " + c.getAddress());
            if (c instanceof BusinessContact) {
                BusinessContact bc = (BusinessContact) c;
                System.out.println("Entreprise : " + bc.getCompanyName());
                System.out.println("Adresse entreprise : " + bc.getCompanyAddress());
                System.out.println("Téléphone entreprise : " + bc.getCompanyPhone());
            }

            System.out.println();
        }
    }
    public void update (int numContact, String adresse, int phone) {
        if (numContact >= 0 && numContact < contacts.size()) {
            Contact c = contacts.get(numContact);
            c.setAddress(adresse);
            c.setPhone(phone);
        }
    }

    public void update(int numContact, String address, int phone, String companyName, String companyAddress, int companyPhone) {
        if (numContact >= 0 && numContact < contacts.size()) {
            Contact c = contacts.get(numContact);
            c.setAddress(address);
            c.setPhone(phone);

            // Vérifie si le contact est un BusinessContact
            if (c instanceof BusinessContact) {
                BusinessContact bc = (BusinessContact) c;
                bc.companyName = companyName;
                bc.companyAddress = companyAddress;
                bc.companyPhone = companyPhone;
            }
        }
    }

    public void merge (Phonebook pb){
        for (Contact contact : pb.getContacts()) {
            getContacts().add(contact);
        }
    }

    public void becomeProfessional(Contact contact, String companyName, String companyAddress, int companyPhone) {
        int index = contacts.indexOf(contact);
        if (index == -1) {
            throw new IllegalArgumentException("Contact introuvable !");
        }

        Contact c = contacts.get(index);
        BusinessContact bc = new BusinessContact(
                c.getName(),
                c.getFirstName(),
                c.getAddress(),
                c.getPhone(),
                companyName,
                companyAddress,
                companyPhone
        );

        contacts.set(index, bc);
    }

    public int nPrivateContact() {
        int count = 0;
        for (Contact c : contacts) {
            if (!(c instanceof BusinessContact)) {
                count++;
            }
        }
        return count;
    }

    public int nCompanyContact() {
        int count = 0;
        for (Contact c : contacts) {
            if (c instanceof BusinessContact) {
                count++;
            }
        }
        return count;
    }

    public List<BusinessContact> inCompany(String companyName) {
        List<BusinessContact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c instanceof BusinessContact) {
                BusinessContact bc = (BusinessContact) c;
                if (bc.getCompanyName().equalsIgnoreCase(companyName)) {
                    result.add(bc);
                }
            }
        }
        return result;
    }


}
