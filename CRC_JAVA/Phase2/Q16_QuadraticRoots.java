import java.util.Scanner;

public class Q16_QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a, b, c: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        double discriminant = b*b - 4*a*c;
        
        if (discriminant > 0) {
            double r1 = (-b + Math.sqrt(discriminant))/(2*a);
            double r2 = (-b - Math.sqrt(discriminant))/(2*a);
            System.out.println("Root 1: " + r1 + ", Root 2: " + r2);
        } else if (discriminant == 0) {
            double r1 = -b/(2*a);
            System.out.println("Root: " + r1);
        } else {
            System.out.println("No real roots");
        }
        sc.close();
    }
}