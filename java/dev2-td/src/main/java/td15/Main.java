package td15;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    final static Scanner IN = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Vous avez entré l'entier " + readInteger());
    // ci-dessus il y a un appel inline à la méthode.
    // on aurait aussi pu introduire une variable:
    //int n = readInteger();
    // et utiliser cela.
        System.out.println("Programme terminé");
    }
    public static int readInteger() {
        while (true) { // le booléen entierDonné n'a plus d'utilité à cause du "return"
            System.out.print("Veuillez entrer un entier : ");
            try {
                return IN.nextInt();
            } catch (InputMismatchException ex) {
                IN.nextLine(); // jette la ligne entrée à la poubelle : ce n'était pas un entier
                System.out.println("Vous n'avez pas entré d'entier");
            }
        }
    }
}
