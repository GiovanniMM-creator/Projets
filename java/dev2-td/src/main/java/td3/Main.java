package td3;

public class Main {
    public static void main(String[] args) {
        /**
        Dog medor = new Dog("Medor",60);
        Dog milou = new Dog("Milou",7);
        medor.bark(7);
        medor.run();
        medor.eat();
        Contact moi = new Contact("Albert", "Einstein", "rue d'Ailleurs", 12345);
        Contact unAutre = new Contact("Mahatma", "Gandhi", "rue d'Autre Part", 54321);
        Phonebook carnet = new Phonebook();
        carnet.add(unAutre);
        carnet.display();
         */
        Contact moi = new Contact("Albert", "Einstein", "rue d'Ailleurs", 12345);
        Contact unAutre = new Contact("Mahatma", "Gandhi", "rue d'Autre Part", 54321);
        Phonebook annuaire = new Phonebook();
        annuaire.add(moi);
        annuaire.add(unAutre);
        annuaire.add(new Contact("Nelson", "Mendela", "Avenue l'eau de là", 123321));
        annuaire.display();

    }
}
