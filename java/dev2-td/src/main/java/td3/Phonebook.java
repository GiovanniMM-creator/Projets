package td3;
import java.util.ArrayList;
import java.util.List;

public class Phonebook {
    List<Contact> contacts;

    public Phonebook() {
        this.contacts = new ArrayList<>();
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
}
