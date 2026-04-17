import java.util.Scanner;

class Q11_DaysConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of days: ");
        int days = sc.nextInt();
        
        int years = days / 365;
        int weeks = (days % 365) / 7;
        int remaining = (days % 365) % 7;
        
        System.out.println(years + " years " + weeks + " weeks " + remaining + " days");
        
        sc.close();
    }
}