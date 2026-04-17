import java.util.Scanner;

public class Q2_ReadAndPrintInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int i = sc.nextInt();
      System.out.print("Enter a float: ");
        float f = sc.nextFloat();
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        System.out.println("\nYou entered:");
        System.out.println("Integer: " + i);
        System.out.println("Float: " + f);
        System.out.println("Character: " + ch);

        sc.close();
    }
}