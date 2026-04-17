import java.util.Scanner;

public class Q41_RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
            
        int[] result = new int[n];
        int count = 0;
        
        for (int i = 0; i < n; i++) {
            boolean duplicate = false;
            for (int j = 0; j < count; j++) {
                if (arr[i] == result[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                result[count++] = arr[i];
            }
        }
        
        System.out.print("Unique elements: ");
        for (int i = 0; i < count; i++)
            System.out.print(result[i] + " ");
        sc.close();
    }
}