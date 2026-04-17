import java.util.Scanner;

public class Q25_StrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int original = num, sum = 0;
        
        while (num > 0) {
            int digit = num % 10;
            long fact = 1;
            for (int i = 1; i <= digit; i++) fact *= i;
            sum += fact;
            num /= 10;
        }
        
        if (sum == original)
            System.out.println(original + " is Strong Number");
        else
            System.out.println(original + " is not Strong Number");
        sc.close();
    }
}