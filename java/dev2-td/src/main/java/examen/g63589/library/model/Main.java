package examen.g63589.library.model;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Que voulez-vous faire ?");
        System.out.println("A) afficher la liste des objets disponibles");
        System.out.println("B) créer (ajouter) un jeu");
        System.out.println("C) créer (ajouter) un livre");
        Scanner in = new Scanner(System.in);
        System.out.println("Votre choix de menu: ");
        String choix = in.nextLine();
    }
}
