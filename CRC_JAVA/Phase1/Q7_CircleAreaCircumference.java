import java.util.Scanner;

public class Q7_CircleAreaCircumference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        double area = Math.PI * r * r;
        double circumference = 2 * Math.PI * r;

        System.out.println("Area: " + area);
        System.out.println("Circumference: " + circumference);

        sc.close();
    }
}