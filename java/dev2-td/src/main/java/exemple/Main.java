package exemple;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean condition = true;
        final Scanner IN = new Scanner(System.in);

        while (condition) {
            System.out.print("Entrez un nombre : ");
            String in = IN.nextLine();
            try {
                int nombre = Integer.parseInt(in);
                System.out.println("Vous avez entré : " + nombre);
                condition = false;
            } catch (NumberFormatException e) {
                System.out.println("Erreur : ce n'est pas un entier valide !");
            }
        }
        IN.close();
    }
}

