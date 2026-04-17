import java.util.Scanner;

public class Q45_BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter sorted array elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        
        int left = 0, right = n - 1, index = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key) {
                index = mid;
                break;
            } else if (arr[mid] < key)
                left = mid + 1;
            else
                right = mid - 1;
        }
        
        if (index != -1)
            System.out.println("Found at index " + index);
        else
            System.out.println("Element not found");
        sc.close();
    }
}