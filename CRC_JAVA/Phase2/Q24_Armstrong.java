import java.util.Scanner;

public class Q24_Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int original = num, sum = 0, digits = 0;
        
        while (original > 0) {
            digits++;
            original /= 10;
        }
        
        original = num;
        while (original > 0) {
            int digit = original % 10;
            int power = 1;
            for (int i = 0; i < digits; i++) power *= digit;
            sum += power;
            original /= 10;
        }
        
        if (sum == num)
            System.out.println(num + " is Armstrong");
        else
            System.out.println(num + " is not Armstrong");
        sc.close();
    }
}