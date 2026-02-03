package td8;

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
            System.out.println();
        }
    }
    public void update (int numContact, String adresse, int phone) {
        if (numContact >= 0 && numContact < contacts.size()) {
            getContacts().get(numContact).setAddress(adresse);
            getContacts().get(numContact).setPhone(phone);
        }
    }
    public void merge (Phonebook pb){
        for (Contact contact : pb.getContacts()) {
            getContacts().add(contact);
        }
    }
}
