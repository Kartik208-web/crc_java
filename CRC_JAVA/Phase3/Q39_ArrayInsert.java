import java.util.Scanner;

public class Q39_ArrayInsert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter original array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n+1];
        
        System.out.println("Enter original elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
            
        System.out.print("Enter position (0-based): ");
        int pos = sc.nextInt();
        System.out.print("Enter value to insert: ");
        int val = sc.nextInt();
        
        for (int i = n; i > pos; i--)
            arr[i] = arr[i-1];
        arr[pos] = val;
        
        System.out.print("New array: ");
        for (int i = 0; i <= n; i++)
            System.out.print(arr[i] + " ");
        sc.close();
    }
}