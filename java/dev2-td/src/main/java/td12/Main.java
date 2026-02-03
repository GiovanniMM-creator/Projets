package td12;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        /*
        Transport[] transports = Transport.values();
        System.out.println("Les different transports :");
        for (Transport transport : transports) {
            System.out.println(transport);
        }
        System.out.println();
        Transport transport = Transport.valueOf("BOAT");
        System.out.println("Le transport : " + transport);
         */

        /*
        Transport[] transports = Transport.values();
        System.out.println("Les different transports :");
        for (Transport transport : transports) {
            System.out.println(transport.ordinal());
        }
        System.out.println();
        Transport airplane = Transport.AIRPLANE;
        Transport boat = Transport.BOAT;
        Transport car = Transport.CAR;
        Transport train = Transport.TRAIN;
        Transport truck = Transport.TRUCK;

        System.out.println("d1.compareTo(d2): " + airplane.compareTo(boat)); // -1
        System.out.println("d1.compareTo(d3): " + car.compareTo(car)); //  0
        System.out.println("d4.compareTo(d2): " + truck.compareTo(airplane)); //  4
        System.out.println("d4.compareTo(d2): " + train.compareTo(boat)); //  2
         */

        /*
        List<Student> students = new ArrayList<>();
        Student eleve1 = new Student("Marinas Moreno", "Giovanni", 63589);
        Student eleve12 = new Student("Marinas Moreno", "Giovanni", 63589);
        Student eleve2 = new Student("Henry", "Luis", 62547);
        students.add(new Student("Marinas Moreno", "Giovanni", 63589));
        students.add(new Student("Henry", "Luis", 62547));

        for (Student student : students) {
            System.out.println("Nom de famille : " + student.lastName());
            System.out.println("Prénom : " + student.firstName());
            System.out.println("ID : " + student.firstName());
            System.out.println();
        }
        System.out.println(eleve1.toString());
        System.out.println(eleve1.equals(eleve12));
        System.out.println(eleve12.equals(eleve1));
        System.out.println(eleve1.hashCode());
        System.out.println(eleve2.hashCode());
         */
        /*
        On utilise la class Enum quand :

        * Lorsque vous avez un ensemble fixe et limité de constantes.
        * Pour modéliser des types de données bien définis : jours de la semaine, types de transport, couleurs, états, etc.
        * Lorsque chaque constante peut avoir des comportements ou propriétés spécifiques.

        On utilise la class Record quand :

         record (enregistrement)

        * Quand vous voulez un objet immuable pour stocker des données simplement.
        * Quand vous avez une classe avec principalement des attributs et peu de logique.
        * Pour éviter d’écrire le constructeur, getters, equals(), hashCode() et toString() à la main.
         */
    }
}