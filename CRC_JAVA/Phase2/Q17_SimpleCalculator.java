import java.util.Scanner;

public class Q17_SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        System.out.print("Enter operator (+,-,*,/): ");
        char op = sc.next().charAt(0);
        
        switch(op) {
            case '+': System.out.println("Result: " + (a+b)); break;
            case '-': System.out.println("Result: " + (a-b)); break;
            case '*': System.out.println("Result: " + (a*b)); break;
            case '/': 
                if (b != 0) System.out.println("Result: " + (a/b));
                else System.out.println("Division by zero error");
                break;
            default: System.out.println("Invalid operator");
        }
        sc.close();
    }
}