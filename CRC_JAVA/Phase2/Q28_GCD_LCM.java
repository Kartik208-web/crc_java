import java.util.Scanner;

public class Q28_GCD_LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt(), b = sc.nextInt();
        
        int gcd = a, temp = b;
        while (temp != 0) {
            int remainder = gcd % temp;
            gcd = temp;
            temp = remainder;
        }
        
        int lcm = (a * b) / gcd;
        System.out.println("GCD: " + gcd + ", LCM: " + lcm);
        sc.close();
    }
}