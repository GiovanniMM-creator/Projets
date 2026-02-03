package td7.g63589.scrabble;

public class MathUtil {
    // Déclaration des constantes
    public static final double PI = 3.141592653589793;
    public static final double E = 2.718281828459045;

    // Méthode pour calculer l'aire d'un cercle
    public static double circleArea(double radius) {
        return PI * radius * radius;
    }

    // Méthode pour calculer le périmètre d'un cercle
    public static double circlePerimeter(double radius) {
        return 2 * PI * radius;
    }

    // Méthode pour calculer l'aire d'une ellipse
    public static double ellipseArea(double a, double b) {
        return PI * a * b;
    }

    // Méthode main pour tester les calculs
    public static void main(String[] args) {
        double radius = 5.0;
        double a = 4.0;
        double b = 2.0;

        System.out.println("Aire du cercle : " + circleArea(radius));
        System.out.println("Périmètre du cercle : " + circlePerimeter(radius));
        System.out.println("Aire de l'ellipse : " + ellipseArea(a, b));
    }
}

