import java.util.Scanner;

public class Q3_SwapUsingTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("\nBefore swapping:");
        System.out.println("First number: " + a);
        System.out.println("Second number: " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("\nAfter swapping:");
        System.out.println("First number: " + a);
        System.out.println("Second number: " + b);

        sc.close();
    }
}