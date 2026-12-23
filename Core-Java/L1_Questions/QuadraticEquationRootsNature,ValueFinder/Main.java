package QuadraticEquationRootsNatureValueFinder;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        double a = 1;
        double b = -5;
        double c = 6;

        double D = b * b - 4 * a * c;

        System.out.printf("Discriminant: %.2f", D);

        if (D > 0) {
            double root1 = (-b + Math.sqrt(D)) / (2 * a);
            double root2 = (-b - Math.sqrt(D)) / (2 * a);

            System.out.println(" | Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f", root1, root2);

        } else if (D == 0) {
            double root = -b / (2 * a);

            System.out.println(" | Nature: One Repeated Real Root");
            System.out.printf("Root: %.2f", root);

        } else {
            System.out.println(" | Nature: Complex (No Real Roots)");
        }
    }
}
