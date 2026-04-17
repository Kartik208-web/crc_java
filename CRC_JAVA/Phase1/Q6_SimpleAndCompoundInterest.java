import java.util.Scanner;

public class Q6_SimpleAndCompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate (%): ");
        double r = sc.nextDouble();

        System.out.print("Enter Time (years): ");
        double t = sc.nextDouble();

        double si = (p * r * t) / 100;
        System.out.println("Simple Interest: " + si);

        double ci = p * Math.pow((1 + r/100), t) - p;
        System.out.println("Compound Interest: " + ci);

        sc.close();
    }
}