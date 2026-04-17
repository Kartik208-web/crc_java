import java.util.Scanner;

public class Q38_ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
            
        System.out.print("Original: ");
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
        
        for (int i = 0; i < n/2; i++) {
            int temp = arr[i];
            arr[i] = arr[n-1-i];
            arr[n-1-i] = temp;
        }
        
        System.out.print("\nReversed: ");
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
        sc.close();
    }
}